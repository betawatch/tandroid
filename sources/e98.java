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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e98(bea beaVar, TLObject tLObject, TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium, TLRPC.TL_error tL_error, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 21;
        this.c = beaVar;
        this.d = tLObject;
        this.e = tL_inputStorePaymentGiftPremium;
        this.b = tL_error;
        this.f = tL_payments_canPurchaseStore;
    }

    private final void a() {
        tga tgaVar = (tga) this.c;
        fga fgaVar = (fga) this.b;
        File file = (File) this.d;
        TLRPC.Document document = (TLRPC.Document) this.e;
        db7 db7Var = (db7) this.f;
        fgaVar.l = null;
        fgaVar.m.k.attachPath = file.toString();
        if (!document.thumbs.isEmpty()) {
            TLRPC.PhotoSize photoSize = document.thumbs.get(0);
            if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                fgaVar.g = photoSize;
                fgaVar.h = document;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(db7Var.k);
        tgaVar.getMessagesStorage().n1(arrayList, false, true, false, 0, false, db7Var.r1 ? 1 : 0, 0L);
        fgaVar.p = true;
        tgaVar.L(fgaVar, -1);
        tgaVar.getNotificationCenter().k(uv7.n0, fgaVar.m.k);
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
        xua xuaVar = (xua) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        HashSet hashSet = (HashSet) this.e;
        hq9 hq9Var = (hq9) this.f;
        ArrayList arrayList = xuaVar.b;
        xuaVar.d = false;
        int i = xuaVar.a;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (!(tLObject instanceof TLRPC.Updates)) {
            if (tL_error != null) {
                xuaVar.f("upload error " + tL_error.text);
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    xuaVar.f = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error.text)) {
                    xuaVar.e = currentTime + 60;
                }
            }
            z = false;
            if (z && !xuaVar.g) {
                xuaVar.h = false;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (hashSet.contains(((wua) arrayList.get(size)).b.event_id)) {
                        arrayList.remove(size);
                    } else {
                        String str2 = ((wua) arrayList.get(size)).b.trigger;
                        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
                            xuaVar.h = true;
                        }
                    }
                }
                xuaVar.h();
            }
            if (hq9Var == null) {
                hq9Var.run();
                return;
            } else {
                if (z) {
                    xuaVar.j();
                    return;
                }
                return;
            }
        }
        xuaVar.e = 0;
        oj7.s1(i).Z3((TLRPC.Updates) tLObject, false);
        z = true;
        if (z) {
            xuaVar.h = false;
            while (size >= 0) {
            }
            xuaVar.h();
        }
        if (hq9Var == null) {
        }
    }

    private final void c() {
        g7b g7bVar = (g7b) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        xg2 xg2Var = (xg2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            xg2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            oj7.s1(g7bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar == null) {
            xg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        pVar.a1 = new ppa(xg2Var, (byte) 10);
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (!bm.v1(Q)) {
            Q.presentFragment(pVar);
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        Q.showAsSheet(pVar, kh0Var);
    }

    private final void d() {
        g7b g7bVar = (g7b) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        b05 b05Var = (b05) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            b05Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            oj7.s1(g7bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar == null) {
            b05Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        pVar.a1 = new ppa(b05Var, (byte) 9);
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (!bm.v1(Q)) {
            Q.presentFragment(pVar);
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        Q.showAsSheet(pVar, kh0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0876  */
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
        hf8 hf8Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        rmb rmbVar;
        int i3;
        am8 am8Var;
        String str;
        cyb cybVar;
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
                f98 f98Var = (f98) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                j28 j28Var = (j28) this.d;
                yt4 yt4Var = (yt4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                u98 u98Var = f98Var.a;
                if (tL_error == null) {
                    u98Var.C1.c(u98Var.F, (String) u98Var.t1.get("email"), null, null, null, null, null, null, null, null, j28Var, yt4Var);
                    return;
                }
                i = ((e) u98Var).currentAccount;
                dk.c0(i, tL_error, u98Var, verifyemail, new Object[0]);
                yt4Var.S(null, null);
                return;
            case 1:
                q98 q98Var = (q98) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                q98Var.K = false;
                u98 u98Var2 = q98Var.R;
                if (tL_error2 == null) {
                    u98Var2.f1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) u98Var2).currentAccount;
                    de c0 = dk.c0(i2, tL_error2, u98Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new m98(q98Var, b2);
                    }
                }
                u98Var2.B1();
                return;
            case 2:
                ((p) this.c).o0((TLRPC.TL_error) this.b, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                return;
            case 3:
                hf8 hf8Var2 = (hf8) this.c;
                veb vebVar = (veb) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                bkb bkbVar = (bkb) this.f;
                ne8 ne8Var = hf8Var2.D0;
                s83 s83Var = hf8Var2.c0;
                if (vebVar != null) {
                    vebVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = bkbVar;
                    ArrayList arrayList2 = bkbVar.b;
                    int i6 = bkbVar.a;
                    ArrayList arrayList3 = bkbVar.c;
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
                                    i8 = gaf.c(i8, 1, tL_inputPrivacyValueDisallowUsers.users.get(i8).user_id, tL_privacyValueDisallowUsers.users);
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
                                    for (int i9 = 0; i9 < tL_inputPrivacyValueAllowUsers.users.size(); i9 = gaf.c(i9, 1, tL_inputPrivacyValueAllowUsers.users.get(i9).user_id, tL_privacyValueAllowUsers.users)) {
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
                    oj7.s1(hf8Var2.d2).O1().s0(storyItem.dialogId, storyItem, true);
                    hf8Var2.C3 = true;
                    if (i6 == 4) {
                        new m41(ne8Var, s83Var).Q(R.raw.contact_check, 36, ki6.N0("StorySharedToEveryone")).j();
                    } else if (i6 == 1) {
                        new m41(ne8Var, s83Var).Q(R.raw.contact_check, 36, ki6.N0("StorySharedToCloseFriends")).j();
                    } else if (i6 == 2) {
                        if (arrayList5.isEmpty()) {
                            new m41(ne8Var, s83Var).Q(R.raw.contact_check, 36, ki6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new m41(ne8Var, s83Var).Q(R.raw.contact_check, 36, ki6.G(arrayList5.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i6 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList5);
                        Iterator it = bkbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new m41(ne8Var, s83Var).Q(R.raw.contact_check, 36, ki6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                        hf8Var2.W0(z);
                        return;
                    }
                } else {
                    zu2.u(null, 2131743437, new m41(ne8Var, s83Var), R.raw.error, 36);
                }
                z = false;
                hf8Var2.W0(z);
                return;
            case 4:
                kj3 kj3Var = (kj3) this.c;
                lj3 lj3Var = (lj3) this.b;
                Long l = (Long) this.d;
                zlb zlbVar = (zlb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (kj3Var == null) {
                    kj3Var = lj3Var.e(l.longValue());
                }
                zlbVar.Y(ulb.c(kj3Var));
                runnable.run();
                return;
            case 5:
                cf8 cf8Var = (cf8) this.c;
                Activity activity = (Activity) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                smb smbVar = (smb) this.e;
                ff8 ff8Var = (ff8) this.f;
                zlb D = zlb.D(activity, cf8Var.x.d2);
                k40 k40Var = cf8Var.x.n2;
                long j4 = (k40Var == null || (rmbVar = (rmb) k40Var.c) == null) ? 0L : rmbVar.currentPosition;
                iib n = iib.n(cf8Var.x.p1.f(), cf8Var.x.p1.a);
                hf8 hf8Var3 = cf8Var.x;
                n.e = hf8Var3.c1;
                TL_stories.StoryItem storyItem3 = hf8Var3.p1.a;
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
                        iib g = n.g();
                        g.b0 = true;
                        hf8Var = cf8Var.x;
                        TL_stories.StoryItem storyItem4 = hf8Var.p1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new au7(cf8Var, storyItem4, storyItem2, b);
                        if (hf8Var.u0()) {
                            hf8 hf8Var4 = cf8Var.x;
                            g.J0 = hf8Var4.c1;
                            g.L0 = oj7.o5(hf8Var4.p1.a.media);
                            xfb xfbVar = smbVar.O0;
                            if (xfbVar instanceof rfb) {
                                g.K0 = ((rfb) xfbVar).E;
                            }
                        }
                        D.S(ulb.d(smbVar), g, j4);
                        D.R = new te8(cf8Var, b2);
                        D.S = new ue8(cf8Var, ff8Var, b3);
                        return;
                    }
                }
                j = 0;
                n.e0 = j;
                iib g2 = n.g();
                g2.b0 = true;
                hf8Var = cf8Var.x;
                TL_stories.StoryItem storyItem42 = hf8Var.p1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new au7(cf8Var, storyItem42, storyItem2, b);
                if (hf8Var.u0()) {
                }
                D.S(ulb.d(smbVar), g2, j4);
                D.R = new te8(cf8Var, b2);
                D.S = new ue8(cf8Var, ff8Var, b3);
                return;
            case 6:
                v vVar = (v) this.c;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.b;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                am8 am8Var2 = (am8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                wl8 wl8Var = photoViewer.f0;
                if (wl8Var == null || photoViewer.h0 == null) {
                    return;
                }
                wl8Var.setLayerType(0, null);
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
                bm8 bm8Var = photoViewer.p4;
                if (bm8Var != null) {
                    bm8Var.a.v0(true, true);
                }
                bm8 bm8Var2 = photoViewer.q4;
                if (bm8Var2 != null && !bm8Var2.s) {
                    bm8Var2.a.v0(false, true);
                }
                if (list != null && (i3 = photoViewer.d2) != 3 && i3 != 1 && ((am8Var = photoViewer.d) == null || !am8Var.P())) {
                    photoViewer.W0();
                }
                xpc xpcVar = photoViewer.G2;
                if (xpcVar != null && xpcVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                    photoViewer.B1(photoViewer.G2.S());
                    photoViewer.q1(true);
                }
                if (photoViewer.s4) {
                    photoViewer.G0(num.intValue());
                }
                if (am8Var2 != null) {
                    am8Var2.e();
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
                    privacyControlActivity.M0();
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
                    privacyControlActivity.C0();
                }
                privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                return;
            case 8:
                lw8 lw8Var = (lw8) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                PrivacyControlActivity privacyControlActivity2 = lw8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    e41 Q = m41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, ki6.M0(2131746500, null));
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
                    zu2.u(null, 2131743437, m41.b0(privacyControlActivity2), R.raw.error, 36);
                    return;
                }
                if (privacyControlActivity2.getParentActivity() != null) {
                    Activity parentActivity = privacyControlActivity2.getParentActivity();
                    cybVar = ((e) privacyControlActivity2).resourceProvider;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, parentActivity);
                    alertDialog$Builder.a.S = ki6.M0(2131746496, null);
                    alertDialog$Builder.a.U = ki6.M0(2131746497, null);
                    alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                    privacyControlActivity2.showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                ay8 ay8Var = (ay8) this.f;
                RectF rectF = ProfileActivity.s7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ay8Var.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder2.a.S = ki6.M0(R.string.AppName, null);
                alertDialog$Builder2.a.U = ki6.a0(null, null, 2131754343, by2.m(0, user.first_name, user.last_name));
                alertDialog$Builder2.j(ki6.M0(2131747473, null), new a88(ay8Var, (byte) 18));
                alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
                profileActivity.showDialog(alertDialog$Builder2.a);
                return;
            case 10:
                ProfileActivity profileActivity2 = (ProfileActivity) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str2 = (String) this.e;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                RectF rectF2 = ProfileActivity.s7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    cv4.a(profileActivity2.getParentActivity(), 1, str2, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity2.A0);
                    return;
                } else {
                    m41.e0(tL_error6);
                    return;
                }
            case 11:
                ProfileActivity profileActivity3 = (ProfileActivity) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                a09 a09Var = (a09) this.f;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                RectF rectF3 = ProfileActivity.s7;
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    m41.e0(tL_error7);
                    return;
                }
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject4;
                if (profileActivity3.e1 != 0) {
                    profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1));
                } else {
                    profileActivity3.getMessagesController().M0(Long.valueOf(profileActivity3.f1));
                }
                String str3 = "@" + tL_username.username;
                String format = ki6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                String e = mj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                String e2 = mj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                e41 w = new m41(a09Var.s1, profileActivity3.A0).w(R.drawable.filled_username, bm.a4(bm.V2(ki6.a0(null, null, 2131750474, str3, format, e, TextUtils.isEmpty(e2) ? "" : jo4.x("(", e2, ")"))), new hl8(profileActivity3, tL_collectibleInfo, (byte) 23)));
                ny8 ny8Var = new ny8(profileActivity3, tL_collectibleInfo, b3);
                i31 i31Var = w.e;
                if (i31Var != null) {
                    i31Var.setOnClickListener(ny8Var);
                }
                w.k(false);
                return;
            case 12:
                ProfileActivity profileActivity4 = (ProfileActivity) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.e;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                RectF rectF4 = ProfileActivity.s7;
                profileActivity4.O2(tLObject5, userFull2, tL_birthday2, tL_error8);
                return;
            case 13:
                m19 m19Var = (m19) this.c;
                String str4 = (String) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                e eVar = m19Var.e;
                if (str4.equals(m19Var.E)) {
                    if (!m19Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(ki6.M0(2131745110, null));
                        } catch (Exception e3) {
                            cg4.g(e3, true);
                        }
                    }
                    m19Var.x = true;
                    m19Var.r = arrayList6;
                    m19Var.s = arrayList7;
                    m19Var.n = arrayList8;
                    m19Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            return;
                        } catch (Exception e4) {
                            cg4.g(e4, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                ga9 ga9Var = (ga9) this.c;
                ArrayList arrayList9 = (ArrayList) this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                fa9 fa9Var = (fa9) this.e;
                db7 db7Var = (db7) this.f;
                int i13 = ga9Var.a;
                oj7.s1(i13).k4(arrayList9, true);
                oj7.s1(i13).d4(arrayList10, true);
                fa9Var.e = db7Var;
                if (db7Var != null) {
                    db7Var.l(fa9Var.a, fa9Var.b);
                }
                ga9Var.l();
                uv7.f(i13).k(uv7.H1, new Object[0]);
                return;
            case 15:
                ga9 ga9Var2 = (ga9) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                ArrayList<Integer> arrayList11 = (ArrayList) this.e;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.f;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.b;
                if (!(tLObject6 instanceof TLRPC.TL_messages_messages)) {
                    cg4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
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
                ConnectionsManager.getInstance(ga9Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                return;
            case 16:
                ga9 ga9Var3 = (ga9) this.c;
                ArrayList arrayList13 = (ArrayList) this.b;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                ga9Var3.e = false;
                int i15 = ga9Var3.a;
                oj7.s1(i15).k4(arrayList13, true);
                oj7.s1(i15).d4(arrayList14, true);
                ArrayList arrayList16 = ga9Var3.b;
                arrayList16.clear();
                arrayList16.addAll(arrayList15);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    ga9Var3.i(null, false);
                }
                uv7.f(i15).k(uv7.H1, new Object[0]);
                return;
            case 17:
                TLObject tLObject7 = (TLObject) this.c;
                HashMap hashMap = (HashMap) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                b15 b15Var = (b15) this.e;
                xa8 xa8Var = (xa8) this.f;
                if (tLObject7 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList17 = ((TL_stars.resaleStarGifts) tLObject7).gifts;
                    int size2 = arrayList17.size();
                    int i16 = 0;
                    while (i16 < size2) {
                        TL_stars.StarGift starGift = arrayList17.get(i16);
                        i16++;
                        TL_stars.StarGift starGift2 = starGift;
                        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (stargiftattributemodel = (TL_stars.starGiftAttributeModel) g7b.i(starGift2.attributes, TL_stars.starGiftAttributeModel.class)) != null && stargiftattributemodel.document != null) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.b);
                            double c = !resellAmount.l() ? resellAmount.c() : km9.y0(tL_starGiftUnique.getResellAmount(jk.a).a());
                            if (c >= 0.0d && ((d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id))) == null || c < d.doubleValue())) {
                                hashMap.put(Long.valueOf(stargiftattributemodel.document.id), Double.valueOf(c));
                            }
                        }
                    }
                }
                zArr2[0] = true;
                if (b15Var.isShowing()) {
                    xa8Var.run();
                    return;
                }
                return;
            case 18:
                ((paa) this.c).o((View) this.b, Long.valueOf(((bn) this.d).documentId), (TLRPC.Document) this.e, ((x9a) this.f).w, null);
                return;
            case 19:
                dba dbaVar = (dba) this.c;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject8;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.g0(password);
                    dbaVar.T0(user3, twoStepVerificationActivity.f0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 20:
                mca mcaVar = (mca) this.c;
                TLRPC.User user4 = (TLRPC.User) this.b;
                String str5 = (String) this.d;
                ic9 ic9Var = (ic9) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList18 = new ArrayList();
                arrayList18.add(user4);
                ada adaVar = mcaVar.b;
                by2.r(adaVar.w).i(arrayList18, false);
                new m41(adaVar, adaVar.s).Q(R.raw.ic_ban, 36, ki6.a0(null, null, 2131751425, str5)).j();
                ic9Var.a(true, adaVar.b(storyView) ? 1.0f : 0.5f);
                return;
            case 21:
                bea beaVar = (bea) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.e;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.b;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i17 = beaVar.P1;
                e eVar2 = beaVar.n1;
                if (!(tLObject9 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error11 != null) {
                        dk.c0(i17, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                        return;
                    }
                    return;
                } else {
                    mj0 h = mj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i17);
                    x37 x37Var = new x37((byte) 7, false);
                    x37Var.T(beaVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(x37Var.h()));
                    return;
                }
            case 22:
                tga tgaVar = (tga) this.c;
                oga ogaVar = (oga) this.b;
                HashMap hashMap2 = (HashMap) this.d;
                String str6 = (String) this.e;
                eeb eebVar = (eeb) this.f;
                if (((mga) ogaVar.d.get(0)).f != null) {
                    ogaVar.b();
                } else {
                    tgaVar.F.putAll(hashMap2);
                    tgaVar.G.put(str6, ogaVar);
                    tga tgaVar2 = ogaVar.o;
                    tgaVar2.getNotificationCenter().k(uv7.y1, ogaVar.e);
                    ogaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList19 = ogaVar.d;
                    int size3 = arrayList19.size();
                    for (int i18 = 0; i18 < size3; i18++) {
                        tgaVar2.getFileLoader().j0(false, 67108864, ((mga) arrayList19.get(i18)).a, true);
                    }
                    tgaVar.getNotificationCenter().k(uv7.x1, str6);
                    eebVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
            case 23:
                a();
                return;
            case 24:
                tga tgaVar3 = (tga) this.c;
                File file = (File) this.b;
                bm.f3(new s6a((Object) tgaVar3, (Object) tgaVar3.z(file.toString(), null, false), this.d, (Object) file, this.e, this.f, (byte) 3));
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
                g7b g7bVar = (g7b) this.c;
                boolean[] zArr3 = (boolean[]) this.b;
                String str7 = (String) this.d;
                TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) this.e;
                vmc vmcVar = (vmc) this.f;
                zArr3[0] = true;
                g7bVar.Z(str7, chatInvite, new h85(vmcVar, (byte) 1));
                return;
            default:
                cm7 cm7Var = (cm7) this.c;
                ArrayList arrayList20 = (ArrayList) this.b;
                ArrayList arrayList21 = (ArrayList) this.d;
                ArrayList arrayList22 = (ArrayList) this.e;
                ppa ppaVar = (ppa) this.f;
                try {
                    try {
                        sQLiteCursor = cm7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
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
                                cg4.g(e, true);
                                j3 = j2;
                                i4 = i5;
                                bm.f3(new bf(ppaVar, arrayList20, i4, j3, arrayList22, arrayList21));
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
                                long n2 = si3.n(peer);
                                if (n2 > 0) {
                                    arrayList23.add(Long.valueOf(n2));
                                } else if (n2 < 0) {
                                    arrayList24.add(Long.valueOf(-n2));
                                }
                            }
                        }
                        if (!arrayList24.isEmpty()) {
                            cm7Var.R(TextUtils.join(",", arrayList24), arrayList21);
                        }
                        if (!arrayList23.isEmpty()) {
                            cm7Var.m0(arrayList23, arrayList22, false);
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
                bm.f3(new bf(ppaVar, arrayList20, i4, j3, arrayList22, arrayList21));
                return;
        }
    }

    public /* synthetic */ e98(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = tL_error;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ e98(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ e98(Object obj, TLObject tLObject, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.b = tL_error;
    }
}
