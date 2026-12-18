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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ uf8(wla wlaVar, TLObject tLObject, TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium, TLRPC.TL_error tL_error, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 21;
        this.c = wlaVar;
        this.d = tLObject;
        this.e = tL_inputStorePaymentGiftPremium;
        this.b = tL_error;
        this.f = tL_payments_canPurchaseStore;
    }

    private final void a() {
        noa noaVar = (noa) this.c;
        zna znaVar = (zna) this.b;
        File file = (File) this.d;
        TLRPC.Document document = (TLRPC.Document) this.e;
        ug7 ug7Var = (ug7) this.f;
        znaVar.l = null;
        znaVar.m.k.attachPath = file.toString();
        if (!document.thumbs.isEmpty()) {
            TLRPC.PhotoSize photoSize = document.thumbs.get(0);
            if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                znaVar.g = photoSize;
                znaVar.h = document;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ug7Var.k);
        noaVar.getMessagesStorage().n1(arrayList, false, true, false, 0, false, ug7Var.r1 ? 1 : 0, 0L);
        znaVar.p = true;
        noaVar.L(znaVar, -1);
        noaVar.getNotificationCenter().k(v18.n0, znaVar.m.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        boolean z;
        int size;
        s2b s2bVar = (s2b) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        HashSet hashSet = (HashSet) this.e;
        eza ezaVar = (eza) this.f;
        ArrayList arrayList = s2bVar.b;
        s2bVar.d = false;
        int i = s2bVar.a;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (!(tLObject instanceof TLRPC.Updates)) {
            if (tL_error != null) {
                s2bVar.f("upload error " + tL_error.text);
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    s2bVar.f = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error.text)) {
                    s2bVar.e = currentTime + 60;
                }
            }
            z = false;
            if (z && !s2bVar.g) {
                s2bVar.h = false;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (hashSet.contains(((r2b) arrayList.get(size)).b.event_id)) {
                        arrayList.remove(size);
                    } else {
                        String str2 = ((r2b) arrayList.get(size)).b.trigger;
                        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
                            s2bVar.h = true;
                        }
                    }
                }
                s2bVar.h();
            }
            if (ezaVar == null) {
                ezaVar.run();
                return;
            } else {
                if (z) {
                    s2bVar.j();
                    return;
                }
                return;
            }
        }
        s2bVar.e = 0;
        ep7.s1(i).Z3((TLRPC.Updates) tLObject, false);
        z = true;
        if (z) {
            s2bVar.h = false;
            while (size >= 0) {
            }
            s2bVar.h();
        }
        if (ezaVar == null) {
        }
    }

    private final void c() {
        afb afbVar = (afb) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        ai2 ai2Var = (ai2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            ai2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            ep7.s1(afbVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar == null) {
            ai2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        pVar.d1 = new uva(ai2Var, (byte) 12);
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (!cm.v1(Q)) {
            Q.presentFragment(pVar);
            return;
        }
        vh0 vh0Var = new vh0();
        vh0Var.a = true;
        Q.showAsSheet(pVar, vh0Var);
    }

    private final void d() {
        afb afbVar = (afb) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        c45 c45Var = (c45) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            c45Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            ep7.s1(afbVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar == null) {
            c45Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        pVar.d1 = new uva(c45Var, (byte) 11);
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (!cm.v1(Q)) {
            Q.presentFragment(pVar);
            return;
        }
        vh0 vh0Var = new vh0();
        vh0Var.a = true;
        Q.showAsSheet(pVar, vh0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0874  */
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
        xl8 xl8Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        jub jubVar;
        int i3;
        ps8 ps8Var;
        String str;
        f6c f6cVar;
        TL_stars.starGiftAttributeModel stargiftattributemodel;
        Double d;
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
                vf8 vf8Var = (vf8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                p88 p88Var = (p88) this.d;
                lu4 lu4Var = (lu4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                lg8 lg8Var = vf8Var.a;
                if (tL_error == null) {
                    lg8Var.F1.c(lg8Var.I, (String) lg8Var.w1.get("email"), null, null, null, null, null, null, null, null, p88Var, lu4Var);
                    return;
                }
                i = ((e) lg8Var).currentAccount;
                ek.c0(i, tL_error, lg8Var, verifyemail, new Object[0]);
                lu4Var.S(null, null);
                return;
            case 1:
                hg8 hg8Var = (hg8) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                hg8Var.N = false;
                lg8 lg8Var2 = hg8Var.U;
                if (tL_error2 == null) {
                    lg8Var2.m1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) lg8Var2).currentAccount;
                    ee c0 = ek.c0(i2, tL_error2, lg8Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.q0 = new dg8(hg8Var, b2);
                    }
                }
                lg8Var2.I1();
                return;
            case 2:
                ((p) this.c).u0((TLRPC.TL_error) this.b, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                return;
            case 3:
                xl8 xl8Var2 = (xl8) this.c;
                hob hobVar = (hob) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                srb srbVar = (srb) this.f;
                el8 el8Var = xl8Var2.G0;
                y93 y93Var = xl8Var2.f0;
                if (hobVar != null) {
                    hobVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = srbVar;
                    ArrayList arrayList2 = srbVar.b;
                    int i6 = srbVar.a;
                    ArrayList arrayList3 = srbVar.c;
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
                                    i8 = mke.f(i8, 1, tL_inputPrivacyValueDisallowUsers.users.get(i8).user_id, tL_privacyValueDisallowUsers.users);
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
                                    for (int i9 = 0; i9 < tL_inputPrivacyValueAllowUsers.users.size(); i9 = mke.f(i9, 1, tL_inputPrivacyValueAllowUsers.users.get(i9).user_id, tL_privacyValueAllowUsers.users)) {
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
                    ep7.s1(xl8Var2.g2).O1().s0(storyItem.dialogId, storyItem, true);
                    xl8Var2.F3 = true;
                    if (i6 == 4) {
                        new d51(el8Var, y93Var).Q(R.raw.contact_check, 36, on6.N0("StorySharedToEveryone")).j();
                    } else if (i6 == 1) {
                        new d51(el8Var, y93Var).Q(R.raw.contact_check, 36, on6.N0("StorySharedToCloseFriends")).j();
                    } else if (i6 == 2) {
                        if (arrayList5.isEmpty()) {
                            new d51(el8Var, y93Var).Q(R.raw.contact_check, 36, on6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new d51(el8Var, y93Var).Q(R.raw.contact_check, 36, on6.G(arrayList5.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i6 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList5);
                        Iterator it = srbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new d51(el8Var, y93Var).Q(R.raw.contact_check, 36, on6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                        xl8Var2.W0(z);
                        return;
                    }
                } else {
                    xv2.v(null, 2131743401, new d51(el8Var, y93Var), R.raw.error, 36);
                }
                z = false;
                xl8Var2.W0(z);
                return;
            case 4:
                yl3 yl3Var = (yl3) this.c;
                zl3 zl3Var = (zl3) this.b;
                Long l = (Long) this.d;
                qtb qtbVar = (qtb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (yl3Var == null) {
                    yl3Var = zl3Var.e(l.longValue());
                }
                qtbVar.Y(mtb.c(yl3Var));
                runnable.run();
                return;
            case 5:
                sl8 sl8Var = (sl8) this.c;
                Activity activity = (Activity) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                kub kubVar = (kub) this.e;
                vl8 vl8Var = (vl8) this.f;
                qtb D = qtb.D(activity, sl8Var.x.g2);
                u40 u40Var = sl8Var.x.q2;
                long j4 = (u40Var == null || (jubVar = (jub) u40Var.c) == null) ? 0L : jubVar.currentPosition;
                aqb n = aqb.n(sl8Var.x.s1.f(), sl8Var.x.s1.a);
                xl8 xl8Var3 = sl8Var.x;
                n.e = xl8Var3.f1;
                TL_stories.StoryItem storyItem3 = xl8Var3.s1.a;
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
                        aqb g = n.g();
                        g.b0 = true;
                        xl8Var = sl8Var.x;
                        TL_stories.StoryItem storyItem4 = xl8Var.s1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new a08(sl8Var, storyItem4, storyItem2, b);
                        if (xl8Var.u0()) {
                            xl8 xl8Var4 = sl8Var.x;
                            g.J0 = xl8Var4.f1;
                            g.L0 = ep7.o5(xl8Var4.s1.a.media);
                            onb onbVar = kubVar.R0;
                            if (onbVar instanceof inb) {
                                g.K0 = ((inb) onbVar).E;
                            }
                        }
                        D.S(mtb.d(kubVar), g, j4);
                        D.U = new jl8(sl8Var, b2);
                        D.V = new kl8(sl8Var, vl8Var, b3);
                        return;
                    }
                }
                j = 0;
                n.e0 = j;
                aqb g2 = n.g();
                g2.b0 = true;
                xl8Var = sl8Var.x;
                TL_stories.StoryItem storyItem42 = xl8Var.s1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new a08(sl8Var, storyItem42, storyItem2, b);
                if (xl8Var.u0()) {
                }
                D.S(mtb.d(kubVar), g2, j4);
                D.U = new jl8(sl8Var, b2);
                D.V = new kl8(sl8Var, vl8Var, b3);
                return;
            case 6:
                v vVar = (v) this.c;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.b;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                ps8 ps8Var2 = (ps8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.r4 = null;
                ls8 ls8Var = photoViewer.i0;
                if (ls8Var == null || photoViewer.k0 == null) {
                    return;
                }
                ls8Var.setLayerType(0, null);
                photoViewer.p4 = (byte) 0;
                photoViewer.H0();
                photoViewer.q4 = 0L;
                photoViewer.K1 = null;
                photoViewer.I1.a = false;
                photoViewer.L1 = null;
                photoViewer.J1.a = false;
                photoViewer.M1();
                photoViewer.I1();
                photoViewer.i0.invalidate();
                for (ClippingImageView clippingImageView : clippingImageViewArr) {
                    clippingImageView.setVisibility(8);
                }
                qs8 qs8Var = photoViewer.s4;
                if (qs8Var != null) {
                    qs8Var.a.u0(true, true);
                }
                qs8 qs8Var2 = photoViewer.t4;
                if (qs8Var2 != null && !qs8Var2.s) {
                    qs8Var2.a.u0(false, true);
                }
                if (list != null && (i3 = photoViewer.g2) != 3 && i3 != 1 && ((ps8Var = photoViewer.d) == null || !ps8Var.P())) {
                    photoViewer.W0();
                }
                b0d b0dVar = photoViewer.J2;
                if (b0dVar != null && b0dVar.c0() && photoViewer.v1 && !photoViewer.j7.isEmpty()) {
                    photoViewer.B1(photoViewer.J2.S());
                    photoViewer.q1(true);
                }
                if (photoViewer.v4) {
                    photoViewer.G0(num.intValue());
                }
                if (ps8Var2 != null) {
                    ps8Var2.e();
                    return;
                }
                return;
            case 7:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                boolean[] zArr = (boolean[]) this.d;
                TLRPC.GlobalPrivacySettings globalPrivacySettings = (TLRPC.GlobalPrivacySettings) this.e;
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = (TL_account.setGlobalPrivacySettings) this.f;
                if (tL_error4 != null) {
                    privacyControlActivity.T0();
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
                    privacyControlActivity.J0();
                }
                privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                return;
            case 8:
                d39 d39Var = (d39) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                PrivacyControlActivity privacyControlActivity2 = d39Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    w41 Q = d51.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, on6.M0(2131746464, null));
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
                    privacyControlActivity2.getMessagesStorage().p2(userFull, false);
                }
                if (tL_error5 == null || (str = tL_error5.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    xv2.v(null, 2131743401, d51.b0(privacyControlActivity2), R.raw.error, 36);
                    return;
                }
                if (privacyControlActivity2.getParentActivity() != null) {
                    Activity parentActivity = privacyControlActivity2.getParentActivity();
                    f6cVar = ((e) privacyControlActivity2).resourceProvider;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, parentActivity);
                    alertDialog$Builder.a.V = on6.M0(2131746460, null);
                    alertDialog$Builder.a.X = on6.M0(2131746461, null);
                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                    privacyControlActivity2.showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                t49 t49Var = (t49) this.f;
                RectF rectF = ProfileActivity.v7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    t49Var.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder2.a.V = on6.M0(R.string.AppName, null);
                alertDialog$Builder2.a.X = on6.a0(null, null, 2131754343, gz2.m(0, user.first_name, user.last_name));
                alertDialog$Builder2.j(on6.M0(2131747437, null), new td8(t49Var, (byte) 20));
                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                profileActivity.showDialog(alertDialog$Builder2.a);
                return;
            case 10:
                ProfileActivity profileActivity2 = (ProfileActivity) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str2 = (String) this.e;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                RectF rectF2 = ProfileActivity.v7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    cz4.a(profileActivity2.getParentActivity(), 1, str2, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity2.D0);
                    return;
                } else {
                    d51.e0(tL_error6);
                    return;
                }
            case 11:
                ProfileActivity profileActivity3 = (ProfileActivity) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                s69 s69Var = (s69) this.f;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                RectF rectF3 = ProfileActivity.v7;
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    d51.e0(tL_error7);
                    return;
                }
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject4;
                if (profileActivity3.h1 != 0) {
                    profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.h1));
                } else {
                    profileActivity3.getMessagesController().M0(Long.valueOf(profileActivity3.i1));
                }
                String str3 = "@" + tL_username.username;
                String format = on6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                String e = yj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                String e2 = yj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                w41 w = new d51(s69Var.v1, profileActivity3.D0).w(R.drawable.filled_username, cm.a4(cm.V2(on6.a0(null, null, 2131750474, str3, format, e, TextUtils.isEmpty(e2) ? "" : ny6.m("(", e2, ")"))), new k39(profileActivity3, tL_collectibleInfo, (byte) 6)));
                g59 g59Var = new g59(profileActivity3, tL_collectibleInfo, b3);
                a41 a41Var = w.e;
                if (a41Var != null) {
                    a41Var.setOnClickListener(g59Var);
                }
                w.k(false);
                return;
            case 12:
                ProfileActivity profileActivity4 = (ProfileActivity) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.e;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                RectF rectF4 = ProfileActivity.v7;
                profileActivity4.V2(tLObject5, userFull2, tL_birthday2, tL_error8);
                return;
            case 13:
                e89 e89Var = (e89) this.c;
                String str4 = (String) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                e eVar = e89Var.e;
                if (str4.equals(e89Var.H)) {
                    if (!e89Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).S.b.getImageReceiver().v0(false);
                            ((ProfileActivity) eVar).S.d.setText(on6.M0(2131745074, null));
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                        }
                    }
                    e89Var.x = true;
                    e89Var.r = arrayList6;
                    e89Var.s = arrayList7;
                    e89Var.n = arrayList8;
                    e89Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).S.b.getImageReceiver().v0(false);
                            return;
                        } catch (Exception e4) {
                            pj4.g(e4, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                bh9 bh9Var = (bh9) this.c;
                ArrayList arrayList9 = (ArrayList) this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                ah9 ah9Var = (ah9) this.e;
                ug7 ug7Var = (ug7) this.f;
                int i13 = bh9Var.a;
                ep7.s1(i13).k4(arrayList9, true);
                ep7.s1(i13).d4(arrayList10, true);
                ah9Var.e = ug7Var;
                if (ug7Var != null) {
                    ug7Var.l(ah9Var.a, ah9Var.b);
                }
                bh9Var.l();
                v18.f(i13).k(v18.H1, new Object[0]);
                return;
            case 15:
                bh9 bh9Var2 = (bh9) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                ArrayList<Integer> arrayList11 = (ArrayList) this.e;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.f;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.b;
                if (!(tLObject6 instanceof TLRPC.TL_messages_messages)) {
                    pj4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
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
                ConnectionsManager.getInstance(bh9Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                return;
            case 16:
                bh9 bh9Var3 = (bh9) this.c;
                ArrayList arrayList13 = (ArrayList) this.b;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                bh9Var3.e = false;
                int i15 = bh9Var3.a;
                ep7.s1(i15).k4(arrayList13, true);
                ep7.s1(i15).d4(arrayList14, true);
                ArrayList arrayList16 = bh9Var3.b;
                arrayList16.clear();
                arrayList16.addAll(arrayList15);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    bh9Var3.i(null, false);
                }
                v18.f(i15).k(v18.H1, new Object[0]);
                return;
            case 17:
                TLObject tLObject7 = (TLObject) this.c;
                HashMap hashMap = (HashMap) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                c55 c55Var = (c55) this.e;
                es9 es9Var = (es9) this.f;
                if (tLObject7 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList17 = ((TL_stars.resaleStarGifts) tLObject7).gifts;
                    int size2 = arrayList17.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        TL_stars.StarGift starGift = arrayList17.get(i16);
                        i16++;
                        TL_stars.StarGift starGift2 = starGift;
                        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (stargiftattributemodel = (TL_stars.starGiftAttributeModel) afb.i(starGift2.attributes, TL_stars.starGiftAttributeModel.class)) != null && stargiftattributemodel.document != null) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                            jk resellAmount = tL_starGiftUnique.getResellAmount(kk.b);
                            double c = !resellAmount.l() ? resellAmount.c() : it9.H0(tL_starGiftUnique.getResellAmount(kk.a).a());
                            if (c >= 0.0d && ((d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id))) == null || c < d.doubleValue())) {
                                hashMap.put(Long.valueOf(stargiftattributemodel.document.id), Double.valueOf(c));
                            }
                        }
                    }
                }
                zArr2[0] = true;
                if (c55Var.isShowing()) {
                    es9Var.run();
                    return;
                }
                return;
            case 18:
                ((iia) this.c).n((View) this.b, Long.valueOf(((cn) this.d).documentId), (TLRPC.Document) this.e, ((rha) this.f).s, null);
                return;
            case 19:
                wia wiaVar = (wia) this.c;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject8;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    wiaVar.T0(user3, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 20:
                fka fkaVar = (fka) this.c;
                TLRPC.User user4 = (TLRPC.User) this.b;
                String str5 = (String) this.d;
                ej9 ej9Var = (ej9) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList18 = new ArrayList();
                arrayList18.add(user4);
                uka ukaVar = fkaVar.b;
                gz2.r(ukaVar.w).i(arrayList18, false);
                new d51(ukaVar, ukaVar.s).Q(R.raw.ic_ban, 36, on6.a0(null, null, 2131751425, str5)).j();
                ej9Var.a(true, ukaVar.b(storyView) ? 1.0f : 0.5f);
                return;
            case 21:
                wla wlaVar = (wla) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.e;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.b;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i17 = wlaVar.S1;
                e eVar2 = wlaVar.q1;
                if (!(tLObject9 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error11 != null) {
                        ek.c0(i17, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    yj0 h = yj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i17);
                    o97 o97Var = new o97();
                    o97Var.W(wlaVar.Y1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(o97Var.o()));
                    return;
                }
            case 22:
                noa noaVar = (noa) this.c;
                ioa ioaVar = (ioa) this.b;
                HashMap hashMap2 = (HashMap) this.d;
                String str6 = (String) this.e;
                wlb wlbVar = (wlb) this.f;
                if (((goa) ioaVar.d.get(0)).f != null) {
                    ioaVar.b();
                } else {
                    noaVar.I.putAll(hashMap2);
                    noaVar.J.put(str6, ioaVar);
                    noa noaVar2 = ioaVar.o;
                    noaVar2.getNotificationCenter().k(v18.y1, ioaVar.e);
                    ioaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList19 = ioaVar.d;
                    int size3 = arrayList19.size();
                    for (int i18 = 0; i18 < size3; i18++) {
                        noaVar2.getFileLoader().j0(false, 67108864, ((goa) arrayList19.get(i18)).a, true);
                    }
                    noaVar.getNotificationCenter().k(v18.x1, str6);
                    wlbVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th) {
                    pj4.g(th, true);
                    return;
                }
            case 23:
                a();
                return;
            case 24:
                noa noaVar3 = (noa) this.c;
                File file = (File) this.b;
                cm.f3(new aaa(noaVar3, noaVar3.z(file.toString(), null, false), (ug7) this.d, file, (zna) this.e, (String) this.f, (byte) 4));
                return;
            case 25:
                b();
                return;
            case 26:
                c();
                return;
            case 27:
                d();
                return;
            case 28:
                afb afbVar = (afb) this.c;
                boolean[] zArr3 = (boolean[]) this.b;
                String str7 = (String) this.d;
                TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) this.e;
                rvc rvcVar = (rvc) this.f;
                zArr3[0] = true;
                afbVar.Z(str7, chatInvite, new vc5(rvcVar, (byte) 1));
                return;
            default:
                sr7 sr7Var = (sr7) this.c;
                ArrayList arrayList20 = (ArrayList) this.b;
                ArrayList arrayList21 = (ArrayList) this.d;
                ArrayList arrayList22 = (ArrayList) this.e;
                uva uvaVar = (uva) this.f;
                try {
                    try {
                        sQLiteCursor = sr7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
                        int i19 = 0;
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
                                    i19 = (int) sQLiteCursor.longValue(1);
                                    j6 = sQLiteCursor.longValue(2);
                                }
                            } catch (Exception e5) {
                                e = e5;
                                i5 = i19;
                                j2 = j6;
                                pj4.g(e, true);
                                j3 = j2;
                                i4 = i5;
                                cm.f3(new cf(uvaVar, arrayList20, i4, j3, arrayList22, arrayList21));
                                return;
                            }
                        }
                        ArrayList arrayList23 = new ArrayList();
                        ArrayList arrayList24 = new ArrayList();
                        int size4 = arrayList20.size();
                        int i20 = 0;
                        while (i20 < size4) {
                            Object obj = arrayList20.get(i20);
                            i20++;
                            TLRPC.Peer peer = ((TL_stars.StarGift) obj).released_by;
                            if (peer != null) {
                                long n2 = gl3.n(peer);
                                if (n2 > 0) {
                                    arrayList23.add(Long.valueOf(n2));
                                } else if (n2 < 0) {
                                    arrayList24.add(Long.valueOf(-n2));
                                }
                            }
                        }
                        if (!arrayList24.isEmpty()) {
                            sr7Var.R(TextUtils.join(",", arrayList24), arrayList21);
                        }
                        if (!arrayList23.isEmpty()) {
                            sr7Var.m0(arrayList23, arrayList22, false);
                        }
                        sQLiteCursor.dispose();
                        i4 = i19;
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
                cm.f3(new cf(uvaVar, arrayList20, i4, j3, arrayList22, arrayList21));
                return;
        }
    }

    public /* synthetic */ uf8(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = tL_error;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ uf8(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ uf8(Object obj, TLObject tLObject, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.b = tL_error;
    }
}
