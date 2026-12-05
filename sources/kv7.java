// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.ImportingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.telegram.ui.v;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kv7(xy8 xy8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = xy8Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        boolean z;
        int size;
        gsa gsaVar = (gsa) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        HashSet hashSet = (HashSet) this.e;
        ts9 ts9Var = (ts9) this.f;
        ArrayList arrayList = gsaVar.b;
        gsaVar.d = false;
        int i = gsaVar.a;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (!(tLObject instanceof TLRPC.Updates)) {
            if (tL_error != null) {
                gsaVar.f("upload error " + tL_error.text);
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    gsaVar.f = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error.text)) {
                    gsaVar.e = currentTime + 60;
                }
            }
            z = false;
            if (z && !gsaVar.g) {
                gsaVar.h = false;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (hashSet.contains(((fsa) arrayList.get(size)).b.event_id)) {
                        arrayList.remove(size);
                    } else {
                        String str2 = ((fsa) arrayList.get(size)).b.trigger;
                        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
                            gsaVar.h = true;
                        }
                    }
                }
                gsaVar.h();
            }
            if (ts9Var == null) {
                ts9Var.run();
                return;
            } else {
                if (z) {
                    gsaVar.j();
                    return;
                }
                return;
            }
        }
        gsaVar.e = 0;
        kh7.s1(i).Z3((TLRPC.Updates) tLObject, false);
        z = true;
        if (z) {
            gsaVar.h = false;
            while (size >= 0) {
            }
            gsaVar.h();
        }
        if (ts9Var == null) {
        }
    }

    private final void b() {
        o4b o4bVar = (o4b) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        gg2 gg2Var = (gg2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            gg2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            kh7.s1(o4bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar == null) {
            gg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        pVar.a1 = new eqa(gg2Var, (byte) 9);
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (!pl.u1(Q)) {
            Q.presentFragment(pVar);
            return;
        }
        zg0 zg0Var = new zg0();
        zg0Var.a = true;
        Q.showAsSheet(pVar, zg0Var);
    }

    private final void c() {
        o4b o4bVar = (o4b) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        az4 az4Var = (az4) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            az4Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            kh7.s1(o4bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar == null) {
            az4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        pVar.a1 = new eqa(az4Var, (byte) 8);
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (!pl.u1(Q)) {
            Q.presentFragment(pVar);
            return;
        }
        zg0 zg0Var = new zg0();
        zg0Var.a = true;
        Q.showAsSheet(pVar, zg0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:304:0x084d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        boolean z;
        ArrayList arrayList;
        long j;
        wc8 wc8Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        tjb tjbVar;
        int i3;
        oj8 oj8Var;
        String str;
        hvb hvbVar;
        long j2;
        long j3;
        int i4;
        byte b = 3;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        r13 = null;
        SQLiteCursor sQLiteCursor = null;
        byte b2 = 1;
        byte b3 = 0;
        int i5 = 0;
        switch (this.a) {
            case 0:
                ((qv7) this.b).C((ArrayList) this.c, (lm6) this.e, (ArrayList) this.d, (Collection) this.f);
                return;
            case 1:
                v68 v68Var = (v68) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                s58 s58Var = (s58) this.d;
                cq4 cq4Var = (cq4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                k78 k78Var = v68Var.a;
                if (tL_error == null) {
                    k78Var.C1.c(k78Var.F, (String) k78Var.t1.get("email"), null, null, null, null, null, null, null, null, s58Var, cq4Var);
                    return;
                }
                i = ((e) k78Var).currentAccount;
                rj.c0(i, tL_error, k78Var, verifyemail, new Object[0]);
                cq4Var.b0(null, null);
                return;
            case 2:
                g78 g78Var = (g78) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                g78Var.K = false;
                k78 k78Var2 = g78Var.R;
                if (tL_error2 == null) {
                    k78Var2.e1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) k78Var2).currentAccount;
                    qd c0 = rj.c0(i2, tL_error2, k78Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new c78(g78Var, b2);
                    }
                }
                k78Var2.A1();
                return;
            case 3:
                ((p) this.b).n0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                return;
            case 4:
                wc8 wc8Var2 = (wc8) this.b;
                xdb xdbVar = (xdb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                dhb dhbVar = (dhb) this.f;
                dc8 dc8Var = wc8Var2.W0;
                w73 w73Var = wc8Var2.v0;
                if (xdbVar != null) {
                    xdbVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = dhbVar;
                    ArrayList arrayList2 = dhbVar.b;
                    int i6 = dhbVar.a;
                    ArrayList arrayList3 = dhbVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList4 = new ArrayList<>();
                    int i7 = 0;
                    while (i7 < arrayList2.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList2.get(i7);
                        if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowAll) {
                            arrayList4.add(new TLRPC.TL_privacyValueAllowAll());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowCloseFriends) {
                            arrayList4.add(new TLRPC.TL_privacyValueAllowCloseFriends());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowContacts) {
                            arrayList4.add(new TLRPC.TL_privacyValueAllowContacts());
                        } else {
                            if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueDisallowUsers) {
                                TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = (TLRPC.TL_inputPrivacyValueDisallowUsers) inputPrivacyRule;
                                TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = new TLRPC.TL_privacyValueDisallowUsers();
                                int i8 = 0;
                                while (i8 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i8 = iwe.c(i8, 1, tL_inputPrivacyValueDisallowUsers.users.get(i8).user_id, tL_privacyValueDisallowUsers.users);
                                    tL_inputPrivacyValueDisallowUsers = tL_inputPrivacyValueDisallowUsers;
                                    arrayList3 = arrayList3;
                                }
                                arrayList = arrayList3;
                                arrayList4.add(tL_privacyValueDisallowUsers);
                            } else {
                                arrayList = arrayList3;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule;
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    for (int i9 = 0; i9 < tL_inputPrivacyValueAllowUsers.users.size(); i9 = iwe.c(i9, 1, tL_inputPrivacyValueAllowUsers.users.get(i9).user_id, tL_privacyValueAllowUsers.users)) {
                                    }
                                    arrayList4.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i7++;
                            arrayList3 = arrayList;
                        }
                        arrayList = arrayList3;
                        i7++;
                        arrayList3 = arrayList;
                    }
                    ArrayList arrayList5 = arrayList3;
                    storyItem.privacy = arrayList4;
                    storyItem.close_friends = i6 == 1;
                    storyItem.contacts = i6 == 2;
                    storyItem.selected_contacts = i6 == 3;
                    kh7.s1(wc8Var2.w2).O1().s0(storyItem.dialogId, storyItem, true);
                    wc8Var2.V3 = true;
                    if (i6 == 4) {
                        new c41(dc8Var, w73Var).Q(R.raw.contact_check, 36, ag6.N0("StorySharedToEveryone")).j();
                    } else if (i6 == 1) {
                        new c41(dc8Var, w73Var).Q(R.raw.contact_check, 36, ag6.N0("StorySharedToCloseFriends")).j();
                    } else if (i6 == 2) {
                        if (arrayList5.isEmpty()) {
                            new c41(dc8Var, w73Var).Q(R.raw.contact_check, 36, ag6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new c41(dc8Var, w73Var).Q(R.raw.contact_check, 36, ag6.G(arrayList5.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i6 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList5);
                        Iterator it = dhbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new c41(dc8Var, w73Var).Q(R.raw.contact_check, 36, ag6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                        wc8Var2.e1(z);
                        return;
                    }
                } else {
                    zt2.u(null, 2131743475, new c41(dc8Var, w73Var), R.raw.error, 36);
                }
                z = false;
                wc8Var2.e1(z);
                return;
            case 5:
                mi3 mi3Var = (mi3) this.b;
                ni3 ni3Var = (ni3) this.c;
                Long l = (Long) this.d;
                bjb bjbVar = (bjb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (mi3Var == null) {
                    mi3Var = ni3Var.e(l.longValue());
                }
                bjbVar.Y(wib.c(mi3Var));
                runnable.run();
                return;
            case 6:
                rc8 rc8Var = (rc8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ujb ujbVar = (ujb) this.e;
                uc8 uc8Var = (uc8) this.f;
                bjb D = bjb.D(activity, rc8Var.x.w2);
                a40 a40Var = rc8Var.x.G2;
                long j4 = (a40Var == null || (tjbVar = (tjb) a40Var.c) == null) ? 0L : tjbVar.currentPosition;
                lfb n = lfb.n(rc8Var.x.I1.f(), rc8Var.x.I1.a);
                wc8 wc8Var3 = rc8Var.x;
                n.e = wc8Var3.v1;
                TL_stories.StoryItem storyItem3 = wc8Var3.I1.a;
                if (storyItem3 != null && (messageMedia = storyItem3.media) != null && (document = messageMedia.document) != null) {
                    int i10 = 0;
                    while (true) {
                        if (i10 < document.attributes.size()) {
                            if (document.attributes.get(i10) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i10);
                            } else {
                                i10++;
                            }
                        }
                    }
                    if (tL_documentAttributeVideo != null) {
                        j = (long) (tL_documentAttributeVideo.video_start_ts * 1000.0d);
                        n.e0 = j;
                        lfb g = n.g();
                        g.b0 = true;
                        wc8Var = rc8Var.x;
                        TL_stories.StoryItem storyItem4 = wc8Var.I1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new xr7(rc8Var, storyItem4, storyItem2, b);
                        if (wc8Var.C0()) {
                            wc8 wc8Var4 = rc8Var.x;
                            g.J0 = wc8Var4.v1;
                            g.L0 = kh7.o5(wc8Var4.I1.a.media);
                            fdb fdbVar = ujbVar.O0;
                            if (fdbVar instanceof zcb) {
                                g.K0 = ((zcb) fdbVar).E;
                            }
                        }
                        D.S(wib.d(ujbVar), g, j4);
                        D.R = new ic8(rc8Var, b2);
                        D.S = new jc8(rc8Var, uc8Var, b3);
                        return;
                    }
                }
                j = 0;
                n.e0 = j;
                lfb g2 = n.g();
                g2.b0 = true;
                wc8Var = rc8Var.x;
                TL_stories.StoryItem storyItem42 = wc8Var.I1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new xr7(rc8Var, storyItem42, storyItem2, b);
                if (wc8Var.C0()) {
                }
                D.S(wib.d(ujbVar), g2, j4);
                D.R = new ic8(rc8Var, b2);
                D.S = new jc8(rc8Var, uc8Var, b3);
                return;
            case 7:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                oj8 oj8Var2 = (oj8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                kj8 kj8Var = photoViewer.f0;
                if (kj8Var == null || photoViewer.h0 == null) {
                    return;
                }
                kj8Var.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.n4 = 0L;
                photoViewer.H1 = null;
                photoViewer.F1.a = false;
                photoViewer.I1 = null;
                photoViewer.G1.a = false;
                photoViewer.M1();
                photoViewer.I1();
                photoViewer.f0.invalidate();
                for (ClippingImageView clippingImageView : clippingImageViewArr) {
                    clippingImageView.setVisibility(8);
                }
                pj8 pj8Var = photoViewer.p4;
                if (pj8Var != null) {
                    pj8Var.a.v0(true, true);
                }
                pj8 pj8Var2 = photoViewer.q4;
                if (pj8Var2 != null && !pj8Var2.s) {
                    pj8Var2.a.v0(false, true);
                }
                if (list != null && (i3 = photoViewer.d2) != 3 && i3 != 1 && ((oj8Var = photoViewer.d) == null || !oj8Var.P())) {
                    photoViewer.W0();
                }
                bnc bncVar = photoViewer.G2;
                if (bncVar != null && bncVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                    photoViewer.B1(photoViewer.G2.S());
                    photoViewer.q1(true);
                }
                if (photoViewer.s4) {
                    photoViewer.G0(num.intValue());
                }
                if (oj8Var2 != null) {
                    oj8Var2.e();
                    return;
                }
                return;
            case 8:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean[] zArr = (boolean[]) this.d;
                TLRPC.GlobalPrivacySettings globalPrivacySettings = (TLRPC.GlobalPrivacySettings) this.e;
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = (TL_account.setGlobalPrivacySettings) this.f;
                if (tL_error4 != null) {
                    privacyControlActivity.L0();
                    return;
                }
                zArr[1] = true;
                if (globalPrivacySettings != null) {
                    TLRPC.GlobalPrivacySettings globalPrivacySettings2 = setglobalprivacysettings.settings;
                    globalPrivacySettings.new_noncontact_peers_require_premium = globalPrivacySettings2.new_noncontact_peers_require_premium;
                    int i11 = globalPrivacySettings2.flags;
                    globalPrivacySettings.flags = i11;
                    globalPrivacySettings.disallowed_stargifts = globalPrivacySettings2.disallowed_stargifts;
                    long j5 = globalPrivacySettings2.noncontact_peers_paid_stars;
                    if (j5 > 0) {
                        globalPrivacySettings.flags = i11 | 32;
                        globalPrivacySettings.noncontact_peers_paid_stars = j5;
                    } else {
                        globalPrivacySettings.flags = i11 & (-33);
                        globalPrivacySettings.noncontact_peers_paid_stars = 0L;
                    }
                }
                if (zArr[0]) {
                    privacyControlActivity.B0();
                }
                privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                return;
            case 9:
                eu8 eu8Var = (eu8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = eu8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    u31 Q = c41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, ag6.M0(2131746532, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                }
                if (userFull != null) {
                    int i12 = userFull.flags2;
                    if (tL_birthday == null) {
                        userFull.flags2 = i12 & (-33);
                    } else {
                        userFull.flags2 = i12 | 32;
                    }
                    userFull.birthday = tL_birthday;
                    privacyControlActivity2.getMessagesStorage().m2(userFull, false);
                }
                if (tL_error5 == null || (str = tL_error5.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    zt2.u(null, 2131743475, c41.b0(privacyControlActivity2), R.raw.error, 36);
                    return;
                }
                if (privacyControlActivity2.getParentActivity() != null) {
                    Activity parentActivity = privacyControlActivity2.getParentActivity();
                    hvbVar = ((e) privacyControlActivity2).resourceProvider;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, parentActivity);
                    alertDialog$Builder.a.S = ag6.M0(2131746528, null);
                    alertDialog$Builder.a.U = ag6.M0(2131746529, null);
                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                    privacyControlActivity2.showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                tv8 tv8Var = (tv8) this.f;
                RectF rectF = ProfileActivity.a7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    tv8Var.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder2.a.S = ag6.M0(R.string.AppName, null);
                alertDialog$Builder2.a.U = ag6.a0(null, null, 2131754343, ix2.m(0, user.first_name, user.last_name));
                alertDialog$Builder2.j(ag6.M0(2131747505, null), new r58(tv8Var, (byte) 18));
                alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                profileActivity.showDialog(alertDialog$Builder2.a);
                return;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                kx8 kx8Var = (kx8) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.a7;
                if (!(tLObject3 instanceof TL_fragment.TL_collectibleInfo)) {
                    c41.e0(tL_error6);
                    return;
                }
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject3;
                if (profileActivity2.e1 != 0) {
                    profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.e1));
                } else {
                    profileActivity2.getMessagesController().M0(Long.valueOf(profileActivity2.f1));
                }
                String str2 = "@" + tL_username.username;
                String format = ag6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                String e = bj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                String e2 = bj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                u31 w = new c41(kx8Var.s1, profileActivity2.A0).w(R.drawable.filled_username, pl.Z3(pl.U2(ag6.a0(null, null, 2131750472, str2, format, e, TextUtils.isEmpty(e2) ? "" : wx6.o("(", e2, ")"))), new ro8(profileActivity2, tL_collectibleInfo, (byte) 19)));
                cy5 cy5Var = new cy5(profileActivity2, tL_collectibleInfo, (byte) 28);
                y21 y21Var = w.e;
                if (y21Var != null) {
                    y21Var.setOnClickListener(cy5Var);
                }
                w.k(false);
                return;
            case 12:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                String str3 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.a7;
                if (tLObject4 instanceof TL_fragment.TL_collectibleInfo) {
                    cu4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity3.A0);
                    return;
                } else {
                    c41.e0(tL_error7);
                    return;
                }
            case 13:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF4 = ProfileActivity.a7;
                profileActivity4.D2(tLObject5, userFull2, tL_birthday2, tL_error8);
                return;
            case 14:
                xy8 xy8Var = (xy8) this.b;
                String str4 = (String) this.e;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.f;
                e eVar = xy8Var.e;
                if (str4.equals(xy8Var.E)) {
                    if (!xy8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(ag6.M0(2131745148, null));
                        } catch (Exception e3) {
                            ef4.g(e3, true);
                        }
                    }
                    xy8Var.x = true;
                    xy8Var.r = arrayList6;
                    xy8Var.s = arrayList7;
                    xy8Var.n = arrayList8;
                    xy8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            return;
                        } catch (Exception e4) {
                            ef4.g(e4, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                u79 u79Var = (u79) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                t79 t79Var = (t79) this.e;
                e97 e97Var = (e97) this.f;
                int i13 = u79Var.a;
                kh7.s1(i13).k4(arrayList9, true);
                kh7.s1(i13).d4(arrayList10, true);
                t79Var.e = e97Var;
                if (e97Var != null) {
                    e97Var.l(t79Var.a, t79Var.b);
                }
                u79Var.l();
                rt7.f(i13).k(rt7.H1, new Object[0]);
                return;
            case 16:
                u79 u79Var2 = (u79) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                ArrayList<Integer> arrayList11 = (ArrayList) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                if (!(tLObject6 instanceof TLRPC.TL_messages_messages)) {
                    ef4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
                    return;
                }
                ArrayList<TLRPC.Message> arrayList12 = ((TLRPC.TL_messages_messages) tLObject6).messages;
                arrayList11.clear();
                int size = arrayList12.size();
                int i14 = 0;
                while (i14 < size) {
                    TLRPC.Message message = arrayList12.get(i14);
                    i14++;
                    arrayList11.add(Integer.valueOf(message.id));
                }
                tL_messages_sendQuickReplyMessages.id = arrayList11;
                while (b3 < arrayList11.size()) {
                    tL_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    b3++;
                }
                ConnectionsManager.getInstance(u79Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                return;
            case 17:
                u79 u79Var3 = (u79) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                u79Var3.e = false;
                int i15 = u79Var3.a;
                kh7.s1(i15).k4(arrayList13, true);
                kh7.s1(i15).d4(arrayList14, true);
                ArrayList arrayList16 = u79Var3.b;
                arrayList16.clear();
                arrayList16.addAll(arrayList15);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    u79Var3.i(null, false);
                }
                rt7.f(i15).k(rt7.H1, new Object[0]);
                return;
            case 18:
                ((g8a) this.b).o((View) this.c, Long.valueOf(((pm) this.d).documentId), (TLRPC.Document) this.e, ((p7a) this.f).w, null);
                return;
            case 19:
                u8a u8aVar = (u8a) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject7;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    u8aVar.T0(user3, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 20:
                daa daaVar = (daa) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                w99 w99Var = (w99) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(user4);
                raa raaVar = daaVar.b;
                ix2.r(raaVar.w).i(arrayList17, false);
                new c41(raaVar, raaVar.s).Q(R.raw.ic_ban, 36, ag6.a0(null, null, 2131751423, str5)).j();
                w99Var.a(true, raaVar.b(storyView) ? 1.0f : 0.5f);
                return;
            case 21:
                tba tbaVar = (tba) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = tbaVar.P1;
                e eVar2 = tbaVar.n1;
                if (!(tLObject8 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error11 != null) {
                        rj.c0(i16, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    bj0 h = bj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    y17 y17Var = new y17((byte) 7, false);
                    y17Var.V(tbaVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(y17Var.v()));
                    return;
                }
            case 22:
                kea keaVar = (kea) this.b;
                fea feaVar = (fea) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                lbb lbbVar = (lbb) this.f;
                if (((dea) feaVar.d.get(0)).f != null) {
                    feaVar.b();
                } else {
                    keaVar.F.putAll(hashMap);
                    keaVar.G.put(str6, feaVar);
                    kea keaVar2 = feaVar.o;
                    keaVar2.getNotificationCenter().k(rt7.y1, feaVar.e);
                    feaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList18 = feaVar.d;
                    int size2 = arrayList18.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        keaVar2.getFileLoader().j0(false, 67108864, ((dea) arrayList18.get(i17)).a, true);
                    }
                    keaVar.getNotificationCenter().k(rt7.x1, str6);
                    lbbVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th) {
                    ef4.g(th, true);
                    return;
                }
            case 23:
                kea keaVar3 = (kea) this.b;
                wda wdaVar = (wda) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                e97 e97Var2 = (e97) this.f;
                wdaVar.l = null;
                wdaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        wdaVar.g = photoSize;
                        wdaVar.h = document2;
                    }
                }
                ArrayList arrayList19 = new ArrayList();
                arrayList19.add(e97Var2.k);
                keaVar3.getMessagesStorage().l1(arrayList19, false, true, false, 0, false, e97Var2.r1 ? 1 : 0, 0L);
                wdaVar.p = true;
                keaVar3.L(wdaVar, -1);
                keaVar3.getNotificationCenter().k(51, wdaVar.m.k);
                return;
            case 24:
                kea keaVar4 = (kea) this.b;
                File file2 = (File) this.c;
                pl.e3(new m4a((Object) keaVar4, (Object) keaVar4.z(file2.toString(), null, false), this.d, (Object) file2, this.e, this.f, (byte) 3));
                return;
            case 25:
                a();
                return;
            case 26:
                b();
                return;
            case 27:
                c();
                return;
            case 28:
                o4b o4bVar = (o4b) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                String str7 = (String) this.d;
                TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) this.e;
                yjc yjcVar = (yjc) this.f;
                zArr2[0] = true;
                o4bVar.Z(str7, chatInvite, new c65(yjcVar, (byte) 1));
                return;
            default:
                ak7 ak7Var = (ak7) this.b;
                ArrayList arrayList20 = (ArrayList) this.c;
                ArrayList arrayList21 = (ArrayList) this.d;
                ArrayList arrayList22 = (ArrayList) this.e;
                eqa eqaVar = (eqa) this.f;
                try {
                    try {
                        sQLiteCursor = ak7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
                        int i18 = 0;
                        long j6 = 0;
                        while (sQLiteCursor.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    TL_stars.StarGift TLdeserialize = TL_stars.StarGift.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    if (TLdeserialize != null) {
                                        arrayList20.add(TLdeserialize);
                                    }
                                    byteBufferValue.reuse();
                                    i18 = (int) sQLiteCursor.longValue(1);
                                    j6 = sQLiteCursor.longValue(2);
                                }
                            } catch (Exception e5) {
                                e = e5;
                                i5 = i18;
                                j2 = j6;
                                ef4.g(e, true);
                                j3 = j2;
                                i4 = i5;
                                pl.e3(new pe(eqaVar, arrayList20, i4, j3, arrayList22, arrayList21));
                                return;
                            }
                        }
                        ArrayList arrayList23 = new ArrayList();
                        ArrayList arrayList24 = new ArrayList();
                        int size3 = arrayList20.size();
                        int i19 = 0;
                        while (i19 < size3) {
                            Object obj = arrayList20.get(i19);
                            i19++;
                            TLRPC.Peer peer = ((TL_stars.StarGift) obj).released_by;
                            if (peer != null) {
                                long n2 = uh3.n(peer);
                                if (n2 > 0) {
                                    arrayList23.add(Long.valueOf(n2));
                                } else if (n2 < 0) {
                                    arrayList24.add(Long.valueOf(-n2));
                                }
                            }
                        }
                        if (!arrayList24.isEmpty()) {
                            ak7Var.R(TextUtils.join(",", arrayList24), arrayList21);
                        }
                        if (!arrayList23.isEmpty()) {
                            ak7Var.m0(arrayList23, arrayList22, false);
                        }
                        sQLiteCursor.dispose();
                        i4 = i18;
                        j3 = j6;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    j2 = 0;
                }
                pl.e3(new pe(eqaVar, arrayList20, i4, j3, arrayList22, arrayList21));
                return;
        }
    }

    public /* synthetic */ kv7(qv7 qv7Var, ArrayList arrayList, lm6 lm6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = qv7Var;
        this.c = arrayList;
        this.e = lm6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public /* synthetic */ kv7(u79 u79Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = u79Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public /* synthetic */ kv7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
