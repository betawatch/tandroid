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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rv7(gz8 gz8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = gz8Var;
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
        tsa tsaVar = (tsa) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        HashSet hashSet = (HashSet) this.e;
        et9 et9Var = (et9) this.f;
        ArrayList arrayList = tsaVar.b;
        tsaVar.d = false;
        int i = tsaVar.a;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (!(tLObject instanceof TLRPC.Updates)) {
            if (tL_error != null) {
                tsaVar.f("upload error " + tL_error.text);
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    tsaVar.f = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error.text)) {
                    tsaVar.e = currentTime + 60;
                }
            }
            z = false;
            if (z && !tsaVar.g) {
                tsaVar.h = false;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (hashSet.contains(((ssa) arrayList.get(size)).b.event_id)) {
                        arrayList.remove(size);
                    } else {
                        String str2 = ((ssa) arrayList.get(size)).b.trigger;
                        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
                            tsaVar.h = true;
                        }
                    }
                }
                tsaVar.h();
            }
            if (et9Var == null) {
                et9Var.run();
                return;
            } else {
                if (z) {
                    tsaVar.j();
                    return;
                }
                return;
            }
        }
        tsaVar.e = 0;
        qh7.s1(i).Z3((TLRPC.Updates) tLObject, false);
        z = true;
        if (z) {
            tsaVar.h = false;
            while (size >= 0) {
            }
            tsaVar.h();
        }
        if (et9Var == null) {
        }
    }

    private final void b() {
        x4b x4bVar = (x4b) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        lg2 lg2Var = (lg2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            lg2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            qh7.s1(x4bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar == null) {
            lg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        pVar.a1 = new rqa(lg2Var, (byte) 9);
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (!ul.u1(Q)) {
            Q.presentFragment(pVar);
            return;
        }
        eh0 eh0Var = new eh0();
        eh0Var.a = true;
        Q.showAsSheet(pVar, eh0Var);
    }

    private final void c() {
        x4b x4bVar = (x4b) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        gz4 gz4Var = (gz4) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            gz4Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            qh7.s1(x4bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar == null) {
            gz4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        pVar.a1 = new rqa(gz4Var, (byte) 8);
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (!ul.u1(Q)) {
            Q.presentFragment(pVar);
            return;
        }
        eh0 eh0Var = new eh0();
        eh0Var.a = true;
        Q.showAsSheet(pVar, eh0Var);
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
        dd8 dd8Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        ckb ckbVar;
        int i3;
        wj8 wj8Var;
        String str;
        nvb nvbVar;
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
                ((xv7) this.b).C((ArrayList) this.c, (qm6) this.e, (ArrayList) this.d, (Collection) this.f);
                return;
            case 1:
                c78 c78Var = (c78) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                k58 k58Var = (k58) this.d;
                et4 et4Var = (et4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                r78 r78Var = c78Var.a;
                if (tL_error == null) {
                    r78Var.C1.c(r78Var.F, (String) r78Var.t1.get("email"), null, null, null, null, null, null, null, null, k58Var, et4Var);
                    return;
                }
                i = ((e) r78Var).currentAccount;
                xj.c0(i, tL_error, r78Var, verifyemail, new Object[0]);
                et4Var.H(null, null);
                return;
            case 2:
                n78 n78Var = (n78) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                n78Var.K = false;
                r78 r78Var2 = n78Var.R;
                if (tL_error2 == null) {
                    r78Var2.e1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) r78Var2).currentAccount;
                    wd c0 = xj.c0(i2, tL_error2, r78Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new j78(n78Var, b2);
                    }
                }
                r78Var2.A1();
                return;
            case 3:
                ((p) this.b).n0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                return;
            case 4:
                dd8 dd8Var2 = (dd8) this.b;
                geb gebVar = (geb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                mhb mhbVar = (mhb) this.f;
                kc8 kc8Var = dd8Var2.C0;
                b83 b83Var = dd8Var2.b0;
                if (gebVar != null) {
                    gebVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = mhbVar;
                    ArrayList arrayList2 = mhbVar.b;
                    int i6 = mhbVar.a;
                    ArrayList arrayList3 = mhbVar.c;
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
                                    i8 = o7f.c(i8, 1, tL_inputPrivacyValueDisallowUsers.users.get(i8).user_id, tL_privacyValueDisallowUsers.users);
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
                                    for (int i9 = 0; i9 < tL_inputPrivacyValueAllowUsers.users.size(); i9 = o7f.c(i9, 1, tL_inputPrivacyValueAllowUsers.users.get(i9).user_id, tL_privacyValueAllowUsers.users)) {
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
                    qh7.s1(dd8Var2.c2).O1().s0(storyItem.dialogId, storyItem, true);
                    dd8Var2.B3 = true;
                    if (i6 == 4) {
                        new h41(kc8Var, b83Var).Q(R.raw.contact_check, 36, fg6.N0("StorySharedToEveryone")).j();
                    } else if (i6 == 1) {
                        new h41(kc8Var, b83Var).Q(R.raw.contact_check, 36, fg6.N0("StorySharedToCloseFriends")).j();
                    } else if (i6 == 2) {
                        if (arrayList5.isEmpty()) {
                            new h41(kc8Var, b83Var).Q(R.raw.contact_check, 36, fg6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new h41(kc8Var, b83Var).Q(R.raw.contact_check, 36, fg6.G(arrayList5.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i6 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList5);
                        Iterator it = mhbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new h41(kc8Var, b83Var).Q(R.raw.contact_check, 36, fg6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                        dd8Var2.W0(z);
                        return;
                    }
                } else {
                    gu2.u(null, 2131743476, new h41(kc8Var, b83Var), R.raw.error, 36);
                }
                z = false;
                dd8Var2.W0(z);
                return;
            case 5:
                si3 si3Var = (si3) this.b;
                ti3 ti3Var = (ti3) this.c;
                Long l = (Long) this.d;
                kjb kjbVar = (kjb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (si3Var == null) {
                    si3Var = ti3Var.e(l.longValue());
                }
                kjbVar.Y(fjb.c(si3Var));
                runnable.run();
                return;
            case 6:
                yc8 yc8Var = (yc8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                dkb dkbVar = (dkb) this.e;
                bd8 bd8Var = (bd8) this.f;
                kjb D = kjb.D(activity, yc8Var.x.c2);
                f40 f40Var = yc8Var.x.m2;
                long j4 = (f40Var == null || (ckbVar = (ckb) f40Var.c) == null) ? 0L : ckbVar.currentPosition;
                ufb n = ufb.n(yc8Var.x.o1.f(), yc8Var.x.o1.a);
                dd8 dd8Var3 = yc8Var.x;
                n.e = dd8Var3.b1;
                TL_stories.StoryItem storyItem3 = dd8Var3.o1.a;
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
                        ufb g = n.g();
                        g.b0 = true;
                        dd8Var = yc8Var.x;
                        TL_stories.StoryItem storyItem4 = dd8Var.o1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new ds7(yc8Var, storyItem4, storyItem2, b);
                        if (dd8Var.u0()) {
                            dd8 dd8Var4 = yc8Var.x;
                            g.J0 = dd8Var4.b1;
                            g.L0 = qh7.o5(dd8Var4.o1.a.media);
                            odb odbVar = dkbVar.O0;
                            if (odbVar instanceof idb) {
                                g.K0 = ((idb) odbVar).E;
                            }
                        }
                        D.S(fjb.d(dkbVar), g, j4);
                        D.R = new pc8(yc8Var, b2);
                        D.S = new qc8(yc8Var, bd8Var, b3);
                        return;
                    }
                }
                j = 0;
                n.e0 = j;
                ufb g2 = n.g();
                g2.b0 = true;
                dd8Var = yc8Var.x;
                TL_stories.StoryItem storyItem42 = dd8Var.o1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new ds7(yc8Var, storyItem42, storyItem2, b);
                if (dd8Var.u0()) {
                }
                D.S(fjb.d(dkbVar), g2, j4);
                D.R = new pc8(yc8Var, b2);
                D.S = new qc8(yc8Var, bd8Var, b3);
                return;
            case 7:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                wj8 wj8Var2 = (wj8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                sj8 sj8Var = photoViewer.f0;
                if (sj8Var == null || photoViewer.h0 == null) {
                    return;
                }
                sj8Var.setLayerType(0, null);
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
                xj8 xj8Var = photoViewer.p4;
                if (xj8Var != null) {
                    xj8Var.a.v0(true, true);
                }
                xj8 xj8Var2 = photoViewer.q4;
                if (xj8Var2 != null && !xj8Var2.s) {
                    xj8Var2.a.v0(false, true);
                }
                if (list != null && (i3 = photoViewer.d2) != 3 && i3 != 1 && ((wj8Var = photoViewer.d) == null || !wj8Var.P())) {
                    photoViewer.W0();
                }
                inc incVar = photoViewer.G2;
                if (incVar != null && incVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                    photoViewer.B1(photoViewer.G2.S());
                    photoViewer.q1(true);
                }
                if (photoViewer.s4) {
                    photoViewer.G0(num.intValue());
                }
                if (wj8Var2 != null) {
                    wj8Var2.e();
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
                ku8 ku8Var = (ku8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = ku8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    z31 Q = h41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, fg6.M0(2131746533, null));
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
                    gu2.u(null, 2131743476, h41.b0(privacyControlActivity2), R.raw.error, 36);
                    return;
                }
                if (privacyControlActivity2.getParentActivity() != null) {
                    Activity parentActivity = privacyControlActivity2.getParentActivity();
                    nvbVar = ((e) privacyControlActivity2).resourceProvider;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, parentActivity);
                    alertDialog$Builder.a.S = fg6.M0(2131746529, null);
                    alertDialog$Builder.a.U = fg6.M0(2131746530, null);
                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                    privacyControlActivity2.showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                yv8 yv8Var = (yv8) this.f;
                RectF rectF = ProfileActivity.s7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    yv8Var.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder2.a.S = fg6.M0(R.string.AppName, null);
                alertDialog$Builder2.a.U = fg6.a0(null, null, 2131754343, nx2.m(0, user.first_name, user.last_name));
                alertDialog$Builder2.j(fg6.M0(2131747506, null), new z58(yv8Var, (byte) 18));
                alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                profileActivity.showDialog(alertDialog$Builder2.a);
                return;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.s7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    gu4.a(profileActivity2.getParentActivity(), 1, str2, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity2.A0);
                    return;
                } else {
                    h41.e0(tL_error6);
                    return;
                }
            case 12:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                vx8 vx8Var = (vx8) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.s7;
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    h41.e0(tL_error7);
                    return;
                }
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject4;
                if (profileActivity3.e1 != 0) {
                    profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1));
                } else {
                    profileActivity3.getMessagesController().M0(Long.valueOf(profileActivity3.f1));
                }
                String str3 = "@" + tL_username.username;
                String format = fg6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                String e = gj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                String e2 = gj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                z31 w = new h41(vx8Var.s1, profileActivity3.A0).w(R.drawable.filled_username, ul.Z3(ul.U2(fg6.a0(null, null, 2131750473, str3, format, e, TextUtils.isEmpty(e2) ? "" : xg4.y("(", e2, ")"))), new yo8(profileActivity3, tL_collectibleInfo, (byte) 19)));
                hy5 hy5Var = new hy5(profileActivity3, tL_collectibleInfo, (byte) 28);
                d31 d31Var = w.e;
                if (d31Var != null) {
                    d31Var.setOnClickListener(hy5Var);
                }
                w.k(false);
                return;
            case 13:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF4 = ProfileActivity.s7;
                profileActivity4.N2(tLObject5, userFull2, tL_birthday2, tL_error8);
                return;
            case 14:
                gz8 gz8Var = (gz8) this.b;
                String str4 = (String) this.e;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.f;
                e eVar = gz8Var.e;
                if (str4.equals(gz8Var.E)) {
                    if (!gz8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(fg6.M0(2131745149, null));
                        } catch (Exception e3) {
                            if4.g(e3, true);
                        }
                    }
                    gz8Var.x = true;
                    gz8Var.r = arrayList6;
                    gz8Var.s = arrayList7;
                    gz8Var.n = arrayList8;
                    gz8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            return;
                        } catch (Exception e4) {
                            if4.g(e4, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                d89 d89Var = (d89) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                c89 c89Var = (c89) this.e;
                k97 k97Var = (k97) this.f;
                int i13 = d89Var.a;
                qh7.s1(i13).k4(arrayList9, true);
                qh7.s1(i13).d4(arrayList10, true);
                c89Var.e = k97Var;
                if (k97Var != null) {
                    k97Var.l(c89Var.a, c89Var.b);
                }
                d89Var.l();
                yt7.f(i13).k(yt7.H1, new Object[0]);
                return;
            case 16:
                d89 d89Var2 = (d89) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                ArrayList<Integer> arrayList11 = (ArrayList) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                if (!(tLObject6 instanceof TLRPC.TL_messages_messages)) {
                    if4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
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
                ConnectionsManager.getInstance(d89Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                return;
            case 17:
                d89 d89Var3 = (d89) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                d89Var3.e = false;
                int i15 = d89Var3.a;
                qh7.s1(i15).k4(arrayList13, true);
                qh7.s1(i15).d4(arrayList14, true);
                ArrayList arrayList16 = d89Var3.b;
                arrayList16.clear();
                arrayList16.addAll(arrayList15);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    d89Var3.i(null, false);
                }
                yt7.f(i15).k(yt7.H1, new Object[0]);
                return;
            case 18:
                ((r8a) this.b).o((View) this.c, Long.valueOf(((um) this.d).documentId), (TLRPC.Document) this.e, ((a8a) this.f).w, null);
                return;
            case 19:
                f9a f9aVar = (f9a) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject7;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    f9aVar.T0(user3, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 20:
                oaa oaaVar = (oaa) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                fa9 fa9Var = (fa9) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(user4);
                cba cbaVar = oaaVar.b;
                nx2.r(cbaVar.w).i(arrayList17, false);
                new h41(cbaVar, cbaVar.s).Q(R.raw.ic_ban, 36, fg6.a0(null, null, 2131751424, str5)).j();
                fa9Var.a(true, cbaVar.b(storyView) ? 1.0f : 0.5f);
                return;
            case 21:
                eca ecaVar = (eca) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = ecaVar.P1;
                e eVar2 = ecaVar.n1;
                if (!(tLObject8 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error11 != null) {
                        xj.c0(i16, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    gj0 h = gj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    e27 e27Var = new e27((byte) 7, false);
                    e27Var.T(ecaVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(e27Var.q()));
                    return;
                }
            case 22:
                vea veaVar = (vea) this.b;
                qea qeaVar = (qea) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                ubb ubbVar = (ubb) this.f;
                if (((oea) qeaVar.d.get(0)).f != null) {
                    qeaVar.b();
                } else {
                    veaVar.F.putAll(hashMap);
                    veaVar.G.put(str6, qeaVar);
                    vea veaVar2 = qeaVar.o;
                    veaVar2.getNotificationCenter().k(yt7.y1, qeaVar.e);
                    qeaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList18 = qeaVar.d;
                    int size2 = arrayList18.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        veaVar2.getFileLoader().j0(false, 67108864, ((oea) arrayList18.get(i17)).a, true);
                    }
                    veaVar.getNotificationCenter().k(yt7.x1, str6);
                    ubbVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th) {
                    if4.g(th, true);
                    return;
                }
            case 23:
                vea veaVar3 = (vea) this.b;
                hea heaVar = (hea) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                k97 k97Var2 = (k97) this.f;
                heaVar.l = null;
                heaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        heaVar.g = photoSize;
                        heaVar.h = document2;
                    }
                }
                ArrayList arrayList19 = new ArrayList();
                arrayList19.add(k97Var2.k);
                veaVar3.getMessagesStorage().l1(arrayList19, false, true, false, 0, false, k97Var2.r1 ? 1 : 0, 0L);
                heaVar.p = true;
                veaVar3.L(heaVar, -1);
                veaVar3.getNotificationCenter().k(51, heaVar.m.k);
                return;
            case 24:
                vea veaVar4 = (vea) this.b;
                File file2 = (File) this.c;
                ul.e3(new w4a((Object) veaVar4, (Object) veaVar4.z(file2.toString(), null, false), this.d, (Object) file2, this.e, this.f, (byte) 3));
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
                x4b x4bVar = (x4b) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                String str7 = (String) this.d;
                TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) this.e;
                fkc fkcVar = (fkc) this.f;
                zArr2[0] = true;
                x4bVar.Z(str7, chatInvite, new i65(fkcVar, (byte) 1));
                return;
            default:
                gk7 gk7Var = (gk7) this.b;
                ArrayList arrayList20 = (ArrayList) this.c;
                ArrayList arrayList21 = (ArrayList) this.d;
                ArrayList arrayList22 = (ArrayList) this.e;
                rqa rqaVar = (rqa) this.f;
                try {
                    try {
                        sQLiteCursor = gk7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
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
                                if4.g(e, true);
                                j3 = j2;
                                i4 = i5;
                                ul.e3(new ve(rqaVar, arrayList20, i4, j3, arrayList22, arrayList21));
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
                                long n2 = ai3.n(peer);
                                if (n2 > 0) {
                                    arrayList23.add(Long.valueOf(n2));
                                } else if (n2 < 0) {
                                    arrayList24.add(Long.valueOf(-n2));
                                }
                            }
                        }
                        if (!arrayList24.isEmpty()) {
                            gk7Var.R(TextUtils.join(",", arrayList24), arrayList21);
                        }
                        if (!arrayList23.isEmpty()) {
                            gk7Var.m0(arrayList23, arrayList22, false);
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
                ul.e3(new ve(rqaVar, arrayList20, i4, j3, arrayList22, arrayList21));
                return;
        }
    }

    public /* synthetic */ rv7(xv7 xv7Var, ArrayList arrayList, qm6 qm6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = xv7Var;
        this.c = arrayList;
        this.e = qm6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public /* synthetic */ rv7(d89 d89Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = d89Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public /* synthetic */ rv7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
