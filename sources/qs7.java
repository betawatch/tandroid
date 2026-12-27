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
import org.telegram.messenger.ImportingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qs7(at7 at7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, fv6 fv6Var, LongSparseIntArray longSparseIntArray3) {
        this.a = (byte) 0;
        this.b = at7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.f = fv6Var;
        this.e = longSparseIntArray3;
    }

    private final void a() {
        sgb sgbVar = (sgb) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        vi2 vi2Var = (vi2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            vi2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            kq7.w1(sgbVar.a).q4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof doc) {
            pVar = new p((doc) tLObject);
        }
        if (pVar == null) {
            vi2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        pVar.d1 = new qha(vi2Var, (byte) 17);
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (!an.w1(R)) {
            R.presentFragment(pVar);
            return;
        }
        ti0 ti0Var = new ti0();
        ti0Var.a = true;
        R.showAsSheet(pVar, ti0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0163  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        boolean z;
        ua3 ua3Var;
        long j;
        fn8 fn8Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        dwb dwbVar;
        int i3;
        yt8 yt8Var;
        String str;
        krd krdVar;
        Object[] objArr;
        int size;
        byte b = 4;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((at7) this.b).a2(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (fv6) this.f, (LongSparseIntArray) this.e);
                break;
            case 1:
                rz7 rz7Var = (rz7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                i1d i1dVar = (i1d) this.f;
                e eVar = rz7Var.E1;
                rz7Var.z1 = false;
                if (tL_contacts_importedContacts != null) {
                    if (tL_contacts_importedContacts.users.isEmpty()) {
                        if (eVar.getParentActivity() != null) {
                            an.Y3(rz7Var.P1, true, 0.5f, true, true);
                            an.Y3(rz7Var.Q1, false, 0.5f, true, true);
                            dl.u(eVar, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                            break;
                        }
                    } else {
                        kq7.w1(rz7Var.a).q4(tL_contacts_importedContacts.users, false);
                        kq7.w1(rz7Var.a).P3(tL_contacts_importedContacts.users.get(0), null, eVar, 1);
                        rz7Var.dismiss();
                        break;
                    }
                } else {
                    an.Y3(rz7Var.P1, true, 0.5f, true, true);
                    an.Y3(rz7Var.Q1, false, 0.5f, true, true);
                    dl.c0(rz7Var.a, tL_error, eVar, i1dVar, new Object[0]);
                    break;
                }
                break;
            case 2:
                ((c58) this.b).C((ArrayList) this.c, (fv6) this.f, (ArrayList) this.d, (Collection) this.e);
                break;
            case 3:
                ch8 ch8Var = (ch8) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                s28 s28Var = (s28) this.d;
                us4 us4Var = (us4) this.e;
                nvc nvcVar = (nvc) this.f;
                rh8 rh8Var = ch8Var.a;
                if (tL_error2 == null) {
                    rh8Var.F1.c(rh8Var.I, (String) rh8Var.w1.get("email"), null, null, null, null, null, null, null, null, s28Var, us4Var);
                    break;
                } else {
                    i = ((e) rh8Var).currentAccount;
                    dl.c0(i, tL_error2, rh8Var, nvcVar, new Object[0]);
                    us4Var.X(null, null);
                    break;
                }
            case 4:
                nh8 nh8Var = (nh8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                twc twcVar = (twc) this.f;
                nh8Var.N = false;
                rh8 rh8Var2 = nh8Var.U;
                if (tL_error3 == null) {
                    rh8Var2.m1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) rh8Var2).currentAccount;
                    df dfVar = (df) dl.c0(i2, tL_error3, rh8Var2, twcVar, new Object[0]);
                    if (dfVar != null && tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                        dfVar.q0 = new jh8(nh8Var, b2);
                    }
                }
                rh8Var2.I1();
                break;
            case 5:
                ((p) this.b).v0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (psc) this.f);
                break;
            case 6:
                fn8 fn8Var2 = (fn8) this.b;
                lpb lpbVar = (lpb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                ntb ntbVar = (ntb) this.f;
                mm8 mm8Var = fn8Var2.G0;
                ua3 ua3Var2 = fn8Var2.f0;
                if (lpbVar != null) {
                    lpbVar.run();
                }
                if (tL_error4 == null || "STORY_NOT_MODIFIED".equals(tL_error4.text)) {
                    storyItem.parsedPrivacy = ntbVar;
                    ArrayList arrayList = ntbVar.b;
                    int i4 = ntbVar.a;
                    ArrayList arrayList2 = ntbVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList3 = new ArrayList<>();
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList.get(i5);
                        if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowAll) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowAll());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowCloseFriends) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowCloseFriends());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowContacts) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowContacts());
                        } else {
                            if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueDisallowUsers) {
                                TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = (TLRPC.TL_inputPrivacyValueDisallowUsers) inputPrivacyRule;
                                TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = new TLRPC.TL_privacyValueDisallowUsers();
                                int i6 = 0;
                                while (i6 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i6 = kuf.f(i6, 1, tL_inputPrivacyValueDisallowUsers.users.get(i6).user_id, tL_privacyValueDisallowUsers.users);
                                    tL_inputPrivacyValueDisallowUsers = tL_inputPrivacyValueDisallowUsers;
                                    ua3Var2 = ua3Var2;
                                }
                                ua3Var = ua3Var2;
                                arrayList3.add(tL_privacyValueDisallowUsers);
                            } else {
                                ua3Var = ua3Var2;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule;
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    for (int i7 = 0; i7 < tL_inputPrivacyValueAllowUsers.users.size(); i7 = kuf.f(i7, 1, tL_inputPrivacyValueAllowUsers.users.get(i7).user_id, tL_privacyValueAllowUsers.users)) {
                                    }
                                    arrayList3.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i5++;
                            ua3Var2 = ua3Var;
                        }
                        ua3Var = ua3Var2;
                        i5++;
                        ua3Var2 = ua3Var;
                    }
                    ua3 ua3Var3 = ua3Var2;
                    storyItem.privacy = arrayList3;
                    storyItem.close_friends = i4 == 1;
                    storyItem.contacts = i4 == 2;
                    storyItem.selected_contacts = i4 == 3;
                    kq7.w1(fn8Var2.g2).S1().s0(storyItem.dialogId, storyItem, true);
                    fn8Var2.F3 = true;
                    if (i4 == 4) {
                        new x51(mm8Var, ua3Var3).Q(R.raw.contact_check, 36, qo6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new x51(mm8Var, ua3Var3).Q(R.raw.contact_check, 36, qo6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList2.isEmpty()) {
                            new x51(mm8Var, ua3Var3).Q(R.raw.contact_check, 36, qo6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new x51(mm8Var, ua3Var3).Q(R.raw.contact_check, 36, qo6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        Iterator it = ntbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        x51 x51Var = new x51(mm8Var, ua3Var3);
                        int size2 = hashSet.size();
                        z = false;
                        x51Var.Q(R.raw.contact_check, 36, qo6.G(size2, "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    sw2.v(null, 2131743328, new x51(mm8Var, ua3Var2), R.raw.error, 36);
                    z = false;
                }
                fn8Var2.W0(z);
                break;
            case 7:
                wm3 wm3Var = (wm3) this.b;
                xm3 xm3Var = (xm3) this.c;
                Long l = (Long) this.d;
                lvb lvbVar = (lvb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (wm3Var == null) {
                    wm3Var = xm3Var.e(l.longValue());
                }
                lvbVar.Y(hvb.c(wm3Var));
                runnable.run();
                break;
            case 8:
                an8 an8Var = (an8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ewb ewbVar = (ewb) this.e;
                dn8 dn8Var = (dn8) this.f;
                lvb D = lvb.D(activity, an8Var.x.g2);
                s50 s50Var = an8Var.x.q2;
                long j2 = (s50Var == null || (dwbVar = (dwb) s50Var.c) == null) ? 0L : dwbVar.currentPosition;
                urb n = urb.n(an8Var.x.s1.f(), an8Var.x.s1.a);
                fn8 fn8Var3 = an8Var.x;
                n.e = fn8Var3.f1;
                TL_stories.StoryItem storyItem3 = fn8Var3.s1.a;
                if (storyItem3 != null && (messageMedia = storyItem3.media) != null && (document = messageMedia.document) != null) {
                    int i8 = 0;
                    while (true) {
                        if (i8 < document.attributes.size()) {
                            if (document.attributes.get(i8) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    if (tL_documentAttributeVideo != null) {
                        j = (long) (tL_documentAttributeVideo.video_start_ts * 1000.0d);
                        n.e0 = j;
                        urb g = n.g();
                        g.b0 = true;
                        fn8Var = an8Var.x;
                        TL_stories.StoryItem storyItem4 = fn8Var.s1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new mn7(an8Var, storyItem4, storyItem2, b);
                        if (fn8Var.u0()) {
                            fn8 fn8Var4 = an8Var.x;
                            g.J0 = fn8Var4.f1;
                            g.L0 = kq7.u5(fn8Var4.s1.a.media);
                            fpb fpbVar = ewbVar.R0;
                            if (fpbVar instanceof zob) {
                                g.K0 = ((zob) fpbVar).E;
                            }
                        }
                        D.S(hvb.d(ewbVar), g, j2);
                        D.U = new rm8(an8Var, b2);
                        D.V = new sm8(an8Var, dn8Var, null == true ? 1 : 0);
                        break;
                    }
                }
                j = 0;
                n.e0 = j;
                urb g2 = n.g();
                g2.b0 = true;
                fn8Var = an8Var.x;
                TL_stories.StoryItem storyItem42 = fn8Var.s1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new mn7(an8Var, storyItem42, storyItem2, b);
                if (fn8Var.u0()) {
                }
                D.S(hvb.d(ewbVar), g2, j2);
                D.U = new rm8(an8Var, b2);
                D.V = new sm8(an8Var, dn8Var, null == true ? 1 : 0);
                break;
            case 9:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                yt8 yt8Var2 = (yt8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.r4 = null;
                ut8 ut8Var = photoViewer.i0;
                if (ut8Var != null && photoViewer.k0 != null) {
                    ut8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.I0();
                    photoViewer.q4 = 0L;
                    photoViewer.K1 = null;
                    photoViewer.I1.a = false;
                    photoViewer.L1 = null;
                    photoViewer.J1.a = false;
                    photoViewer.N1();
                    photoViewer.J1();
                    photoViewer.i0.invalidate();
                    for (ClippingImageView clippingImageView : clippingImageViewArr) {
                        clippingImageView.setVisibility(8);
                    }
                    zt8 zt8Var = photoViewer.s4;
                    if (zt8Var != null) {
                        zt8Var.a.u0(true, true);
                    }
                    zt8 zt8Var2 = photoViewer.t4;
                    if (zt8Var2 != null && !zt8Var2.s) {
                        zt8Var2.a.u0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.g2) != 3 && i3 != 1 && ((yt8Var = photoViewer.d) == null || !yt8Var.P())) {
                        photoViewer.X0();
                    }
                    rle rleVar = photoViewer.J2;
                    if (rleVar != null && rleVar.c0() && photoViewer.v1 && !photoViewer.j7.isEmpty()) {
                        photoViewer.C1(photoViewer.J2.S());
                        photoViewer.r1(true);
                    }
                    if (photoViewer.v4) {
                        photoViewer.H0(num.intValue());
                    }
                    if (yt8Var2 != null) {
                        yt8Var2.e();
                        break;
                    }
                }
                break;
            case 10:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                boolean[] zArr = (boolean[]) this.d;
                TLRPC.GlobalPrivacySettings globalPrivacySettings = (TLRPC.GlobalPrivacySettings) this.e;
                juc jucVar = (juc) this.f;
                if (tL_error5 != null) {
                    privacyControlActivity.T0();
                    break;
                } else {
                    zArr[1] = true;
                    if (globalPrivacySettings != null) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = jucVar.settings;
                        globalPrivacySettings.new_noncontact_peers_require_premium = globalPrivacySettings2.new_noncontact_peers_require_premium;
                        int i9 = globalPrivacySettings2.flags;
                        globalPrivacySettings.flags = i9;
                        globalPrivacySettings.disallowed_stargifts = globalPrivacySettings2.disallowed_stargifts;
                        long j3 = globalPrivacySettings2.noncontact_peers_paid_stars;
                        if (j3 > 0) {
                            globalPrivacySettings.flags = i9 | 32;
                            globalPrivacySettings.noncontact_peers_paid_stars = j3;
                        } else {
                            globalPrivacySettings.flags = i9 & (-33);
                            globalPrivacySettings.noncontact_peers_paid_stars = 0L;
                        }
                    }
                    if (zArr[0]) {
                        privacyControlActivity.J0();
                    }
                    privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                    break;
                }
            case 11:
                m49 m49Var = (m49) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = m49Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    q51 Q = x51.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, qo6.M0(2131746422, null));
                    Q.j = 5000;
                    Q.j();
                    break;
                } else {
                    if (userFull != null) {
                        int i10 = userFull.flags2;
                        if (tL_birthday == null) {
                            userFull.flags2 = i10 & (-33);
                        } else {
                            userFull.flags2 = i10 | 32;
                        }
                        userFull.birthday = tL_birthday;
                        privacyControlActivity2.getMessagesStorage().q2(userFull, false);
                    }
                    if (tL_error6 != null && (str = tL_error6.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        if (privacyControlActivity2.getParentActivity() != null) {
                            Activity parentActivity = privacyControlActivity2.getParentActivity();
                            krdVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, parentActivity);
                            alertDialog$Builder.a.V = qo6.M0(2131746418, null);
                            alertDialog$Builder.a.X = qo6.M0(2131746419, null);
                            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        sw2.v(null, 2131743328, x51.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                z69 z69Var = (z69) this.f;
                RectF rectF = ProfileActivity.o7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    z69Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.V = qo6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.X = qo6.a0(null, null, 2131754343, b03.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(qo6.M0(2131747396, null), new ha8(z69Var, (byte) 24));
                    alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 13:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.o7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    b05.a(profileActivity2.getParentActivity(), 1, str2, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity2.D0);
                    break;
                } else {
                    x51.e0(tL_error7);
                    break;
                }
            case 14:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                cgc cgcVar = (cgc) this.d;
                z79 z79Var = (z79) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.o7;
                if (tLObject4 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject4;
                    if (profileActivity3.h1 != 0) {
                        profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1));
                    } else {
                        profileActivity3.getMessagesController().O0(Long.valueOf(profileActivity3.i1));
                    }
                    String str3 = "@" + cgcVar.username;
                    String format = qo6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = vk0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = vk0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    q51 w = new x51(z79Var.v1, profileActivity3.D0).w(R.drawable.filled_username, an.d4(an.X2(qo6.a0(null, null, 2131750438, str3, format, e, TextUtils.isEmpty(e2) ? "" : qz6.n("(", e2, ")"))), new g49(profileActivity3, tL_collectibleInfo, (byte) 10)));
                    n69 n69Var = new n69(profileActivity3, tL_collectibleInfo, null == true ? 1 : 0);
                    u41 u41Var = w.e;
                    if (u41Var != null) {
                        u41Var.setOnClickListener(n69Var);
                    }
                    w.k(false);
                    break;
                } else {
                    x51.e0(tL_error8);
                    break;
                }
            case 15:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity4.Z2(tLObject5, userFull2, tL_birthday2, tL_error9);
                break;
            case 16:
                m99 m99Var = (m99) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                e eVar2 = m99Var.e;
                if (str4.equals(m99Var.H)) {
                    if (!m99Var.x && (eVar2 instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().v0(false);
                            ((ProfileActivity) eVar2).S.d.setText(qo6.M0(2131745032, null));
                        } catch (Exception e3) {
                            mk4.g(e3, true);
                        }
                    }
                    m99Var.x = true;
                    m99Var.r = arrayList4;
                    m99Var.s = arrayList5;
                    m99Var.n = arrayList6;
                    m99Var.f();
                    if (eVar2 instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().v0(false);
                            break;
                        } catch (Exception e4) {
                            mk4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 17:
                pi9 pi9Var = (pi9) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                oi9 oi9Var = (oi9) this.e;
                vh7 vh7Var = (vh7) this.f;
                int i11 = pi9Var.a;
                kq7.w1(i11).q4(arrayList7, true);
                kq7.w1(i11).j4(arrayList8, true);
                oi9Var.e = vh7Var;
                if (vh7Var != null) {
                    vh7Var.l(oi9Var.a, oi9Var.b);
                }
                pi9Var.l();
                e38.f(i11).k(e38.H1, new Object[0]);
                break;
            case 18:
                pi9 pi9Var2 = (pi9) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList<Integer> arrayList9 = (ArrayList) this.d;
                cbd cbdVar = (cbd) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList10 = ((TLRPC.TL_messages_messages) tLObject6).messages;
                    arrayList9.clear();
                    int size3 = arrayList10.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        TLRPC.Message message = arrayList10.get(i12);
                        i12++;
                        arrayList9.add(Integer.valueOf(message.id));
                    }
                    cbdVar.id = arrayList9;
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        cbdVar.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(pi9Var2.a).sendRequest(cbdVar, null);
                    break;
                } else {
                    mk4.d("received " + tLObject6 + " " + tL_error10 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 19:
                pi9 pi9Var3 = (pi9) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                pi9Var3.e = false;
                int i14 = pi9Var3.a;
                kq7.w1(i14).q4(arrayList11, true);
                kq7.w1(i14).j4(arrayList12, true);
                ArrayList arrayList14 = pi9Var3.b;
                arrayList14.clear();
                arrayList14.addAll(arrayList13);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    pi9Var3.i(null, false);
                }
                e38.f(i14).k(e38.H1, new Object[0]);
                break;
            case 20:
                ((pja) this.b).n((View) this.c, Long.valueOf(((ao) this.d).documentId), (TLRPC.Document) this.e, ((zia) this.f).s, null);
                break;
            case 21:
                gka gkaVar = (gka) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject7;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.n0(password);
                    gkaVar.U0(user3, twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 22:
                qla qlaVar = (qla) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                tk9 tk9Var = (tk9) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(user4);
                ema emaVar = qlaVar.b;
                b03.r(emaVar.w).i(arrayList15, false);
                new x51(emaVar, emaVar.s).Q(R.raw.ic_ban, 36, qo6.a0(null, null, 2131751389, str5)).j();
                tk9Var.a(true, emaVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 23:
                fna fnaVar = (fna) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.e;
                tcd tcdVar = (tcd) this.f;
                int i15 = fnaVar.S1;
                e eVar3 = fnaVar.q1;
                if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                    vk0 h = vk0.h();
                    Activity parentActivity2 = eVar3.getParentActivity();
                    k5 a = k5.a(i15);
                    sl2 sl2Var = new sl2((byte) 8, false);
                    sl2Var.c0(fnaVar.Y1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(sl2Var.k()));
                    break;
                } else if (tL_error12 != null) {
                    dl.c0(i15, tL_error12, eVar3, tcdVar, new Object[0]);
                    break;
                }
                break;
            case 24:
                wpa wpaVar = (wpa) this.b;
                rpa rpaVar = (rpa) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                nnb nnbVar = (nnb) this.f;
                if (((ppa) rpaVar.d.get(0)).f != null) {
                    rpaVar.b();
                } else {
                    wpaVar.I.putAll(hashMap);
                    wpaVar.J.put(str6, rpaVar);
                    wpa wpaVar2 = rpaVar.o;
                    wpaVar2.getNotificationCenter().k(e38.y1, rpaVar.e);
                    rpaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList16 = rpaVar.d;
                    int size4 = arrayList16.size();
                    for (int i16 = 0; i16 < size4; i16++) {
                        wpaVar2.getFileLoader().k0(false, 67108864, ((ppa) arrayList16.get(i16)).a, true);
                    }
                    wpaVar.getNotificationCenter().k(e38.x1, str6);
                    nnbVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    mk4.g(th, true);
                    return;
                }
            case 25:
                wpa wpaVar3 = (wpa) this.b;
                ipa ipaVar = (ipa) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                vh7 vh7Var2 = (vh7) this.f;
                ipaVar.l = null;
                ipaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        ipaVar.g = photoSize;
                        ipaVar.h = document2;
                    }
                }
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(vh7Var2.k);
                wpaVar3.getMessagesStorage().o1(arrayList17, false, true, false, 0, false, vh7Var2.r1 ? 1 : 0, 0L);
                ipaVar.p = true;
                wpaVar3.L(ipaVar, -1);
                wpaVar3.getNotificationCenter().k(51, ipaVar.m.k);
                break;
            case 26:
                wpa wpaVar4 = (wpa) this.b;
                File file2 = (File) this.c;
                an.h3(new fba(wpaVar4, wpaVar4.z(file2.toString(), null, false), (vh7) this.d, file2, (ipa) this.e, (String) this.f, (byte) 5));
                break;
            case 27:
                e4b e4bVar = (e4b) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                kta ktaVar = (kta) this.f;
                ArrayList arrayList18 = e4bVar.b;
                e4bVar.d = false;
                int i17 = e4bVar.a;
                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                if (!(tLObject9 instanceof TLRPC.Updates)) {
                    if (tL_error13 != null) {
                        e4bVar.g("upload error " + tL_error13.text);
                        String str7 = tL_error13.text;
                        if (str7 != null && str7.startsWith("FLOOD_WAIT_")) {
                            e4bVar.f = Math.max(60, Utilities.z(tL_error13.text).intValue()) + currentTime;
                        } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error13.text)) {
                            e4bVar.e = currentTime + 60;
                        }
                    }
                    objArr = false;
                    if (objArr != false && !e4bVar.g) {
                        e4bVar.h = false;
                        for (size = arrayList18.size() - 1; size >= 0; size--) {
                            if (hashSet2.contains(((d4b) arrayList18.get(size)).b.event_id)) {
                                arrayList18.remove(size);
                            } else {
                                String str8 = ((d4b) arrayList18.get(size)).b.trigger;
                                if (!"foreground".equals(str8) && !"resume".equals(str8) && !"background".equals(str8)) {
                                    e4bVar.h = true;
                                }
                            }
                        }
                        e4bVar.j();
                    }
                    if (ktaVar == null) {
                        ktaVar.run();
                        break;
                    } else if (objArr != false) {
                        e4bVar.l();
                        break;
                    }
                } else {
                    e4bVar.e = 0;
                    kq7.w1(i17).f4((TLRPC.Updates) tLObject9, false);
                }
                objArr = true;
                if (objArr != false) {
                    e4bVar.h = false;
                    while (size >= 0) {
                    }
                    e4bVar.j();
                }
                if (ktaVar == null) {
                }
                break;
            case 28:
                a();
                break;
            default:
                sgb sgbVar = (sgb) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.c;
                b55 b55Var = (b55) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error14 != null) {
                    b55Var.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject10 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject10;
                        paymentForm.invoice.recurring = true;
                        kq7.w1(sgbVar.a).q4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject10 instanceof doc) {
                        pVar = new p((doc) tLObject10);
                    }
                    if (pVar != null) {
                        pVar.d1 = new qha(b55Var, (byte) 16);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (an.w1(R)) {
                                ti0 ti0Var = new ti0();
                                ti0Var.a = true;
                                R.showAsSheet(pVar, ti0Var);
                                break;
                            } else {
                                R.presentFragment(pVar);
                                break;
                            }
                        }
                    } else {
                        b55Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qs7(c58 c58Var, ArrayList arrayList, fv6 fv6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 2;
        this.b = c58Var;
        this.c = arrayList;
        this.f = fv6Var;
        this.d = arrayList2;
        this.e = collection;
    }

    public /* synthetic */ qs7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
