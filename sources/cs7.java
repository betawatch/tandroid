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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cs7(ms7 ms7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, dv6 dv6Var, LongSparseIntArray longSparseIntArray3) {
        this.a = (byte) 0;
        this.b = ms7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.f = dv6Var;
        this.e = longSparseIntArray3;
    }

    private final void a() {
        tfb tfbVar = (tfb) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        ui2 ui2Var = (ui2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            ui2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            wp7.w1(tfbVar.a).q4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof vmc) {
            pVar = new p((vmc) tLObject);
        }
        if (pVar == null) {
            ui2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        pVar.d1 = new vja(ui2Var, (byte) 15);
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
    /* JADX WARN: Removed duplicated region for block: B:303:0x0890  */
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
        ta3 ta3Var;
        long j;
        fm8 fm8Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        fvb fvbVar;
        int i3;
        ys8 ys8Var;
        String str;
        bqd bqdVar;
        Object[] objArr;
        int size;
        byte b = 4;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((ms7) this.b).a2(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (dv6) this.f, (LongSparseIntArray) this.e);
                break;
            case 1:
                dz7 dz7Var = (dz7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                a0d a0dVar = (a0d) this.f;
                e eVar = dz7Var.E1;
                dz7Var.z1 = false;
                if (tL_contacts_importedContacts != null) {
                    if (tL_contacts_importedContacts.users.isEmpty()) {
                        if (eVar.getParentActivity() != null) {
                            an.Y3(dz7Var.P1, true, 0.5f, true, true);
                            an.Y3(dz7Var.Q1, false, 0.5f, true, true);
                            dl.u(eVar, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                            break;
                        }
                    } else {
                        wp7.w1(dz7Var.a).q4(tL_contacts_importedContacts.users, false);
                        wp7.w1(dz7Var.a).P3(tL_contacts_importedContacts.users.get(0), null, eVar, 1);
                        dz7Var.dismiss();
                        break;
                    }
                } else {
                    an.Y3(dz7Var.P1, true, 0.5f, true, true);
                    an.Y3(dz7Var.Q1, false, 0.5f, true, true);
                    dl.c0(dz7Var.a, tL_error, eVar, a0dVar, new Object[0]);
                    break;
                }
                break;
            case 2:
                ((o48) this.b).C((ArrayList) this.c, (dv6) this.f, (ArrayList) this.d, (Collection) this.e);
                break;
            case 3:
                cg8 cg8Var = (cg8) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                e28 e28Var = (e28) this.d;
                ts4 ts4Var = (ts4) this.e;
                fuc fucVar = (fuc) this.f;
                rg8 rg8Var = cg8Var.a;
                if (tL_error2 == null) {
                    rg8Var.F1.c(rg8Var.I, (String) rg8Var.w1.get("email"), null, null, null, null, null, null, null, null, e28Var, ts4Var);
                    break;
                } else {
                    i = ((e) rg8Var).currentAccount;
                    dl.c0(i, tL_error2, rg8Var, fucVar, new Object[0]);
                    ts4Var.Y(null, null);
                    break;
                }
            case 4:
                ng8 ng8Var = (ng8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                lvc lvcVar = (lvc) this.f;
                ng8Var.N = false;
                rg8 rg8Var2 = ng8Var.U;
                if (tL_error3 == null) {
                    rg8Var2.m1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) rg8Var2).currentAccount;
                    df dfVar = (df) dl.c0(i2, tL_error3, rg8Var2, lvcVar, new Object[0]);
                    if (dfVar != null && tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                        dfVar.q0 = new jg8(ng8Var, b2);
                    }
                }
                rg8Var2.I1();
                break;
            case 5:
                ((p) this.b).v0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (hrc) this.f);
                break;
            case 6:
                fm8 fm8Var2 = (fm8) this.b;
                yob yobVar = (yob) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                osb osbVar = (osb) this.f;
                ml8 ml8Var = fm8Var2.G0;
                ta3 ta3Var2 = fm8Var2.f0;
                if (yobVar != null) {
                    yobVar.run();
                }
                if (tL_error4 == null || "STORY_NOT_MODIFIED".equals(tL_error4.text)) {
                    storyItem.parsedPrivacy = osbVar;
                    ArrayList arrayList = osbVar.b;
                    int i4 = osbVar.a;
                    ArrayList arrayList2 = osbVar.c;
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
                                    i6 = vsf.f(i6, 1, tL_inputPrivacyValueDisallowUsers.users.get(i6).user_id, tL_privacyValueDisallowUsers.users);
                                    tL_inputPrivacyValueDisallowUsers = tL_inputPrivacyValueDisallowUsers;
                                    ta3Var2 = ta3Var2;
                                }
                                ta3Var = ta3Var2;
                                arrayList3.add(tL_privacyValueDisallowUsers);
                            } else {
                                ta3Var = ta3Var2;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule;
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    for (int i7 = 0; i7 < tL_inputPrivacyValueAllowUsers.users.size(); i7 = vsf.f(i7, 1, tL_inputPrivacyValueAllowUsers.users.get(i7).user_id, tL_privacyValueAllowUsers.users)) {
                                    }
                                    arrayList3.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i5++;
                            ta3Var2 = ta3Var;
                        }
                        ta3Var = ta3Var2;
                        i5++;
                        ta3Var2 = ta3Var;
                    }
                    ta3 ta3Var3 = ta3Var2;
                    storyItem.privacy = arrayList3;
                    storyItem.close_friends = i4 == 1;
                    storyItem.contacts = i4 == 2;
                    storyItem.selected_contacts = i4 == 3;
                    wp7.w1(fm8Var2.g2).S1().s0(storyItem.dialogId, storyItem, true);
                    fm8Var2.F3 = true;
                    if (i4 == 4) {
                        new w51(ml8Var, ta3Var3).Q(R.raw.contact_check, 36, oo6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new w51(ml8Var, ta3Var3).Q(R.raw.contact_check, 36, oo6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList2.isEmpty()) {
                            new w51(ml8Var, ta3Var3).Q(R.raw.contact_check, 36, oo6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new w51(ml8Var, ta3Var3).Q(R.raw.contact_check, 36, oo6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        Iterator it = osbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        w51 w51Var = new w51(ml8Var, ta3Var3);
                        int size2 = hashSet.size();
                        z = false;
                        w51Var.Q(R.raw.contact_check, 36, oo6.G(size2, "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    rw2.v(null, 2131743328, new w51(ml8Var, ta3Var2), R.raw.error, 36);
                    z = false;
                }
                fm8Var2.W0(z);
                break;
            case 7:
                vm3 vm3Var = (vm3) this.b;
                wm3 wm3Var = (wm3) this.c;
                Long l = (Long) this.d;
                nub nubVar = (nub) this.e;
                Runnable runnable = (Runnable) this.f;
                if (vm3Var == null) {
                    vm3Var = wm3Var.e(l.longValue());
                }
                nubVar.Y(iub.c(vm3Var));
                runnable.run();
                break;
            case 8:
                am8 am8Var = (am8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                gvb gvbVar = (gvb) this.e;
                dm8 dm8Var = (dm8) this.f;
                nub D = nub.D(activity, am8Var.x.g2);
                s50 s50Var = am8Var.x.q2;
                long j2 = (s50Var == null || (fvbVar = (fvb) s50Var.c) == null) ? 0L : fvbVar.currentPosition;
                vqb n = vqb.n(am8Var.x.s1.f(), am8Var.x.s1.a);
                fm8 fm8Var3 = am8Var.x;
                n.e = fm8Var3.f1;
                TL_stories.StoryItem storyItem3 = fm8Var3.s1.a;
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
                        vqb g = n.g();
                        g.b0 = true;
                        fm8Var = am8Var.x;
                        TL_stories.StoryItem storyItem4 = fm8Var.s1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new xm7(am8Var, storyItem4, storyItem2, b);
                        if (fm8Var.u0()) {
                            fm8 fm8Var4 = am8Var.x;
                            g.J0 = fm8Var4.f1;
                            g.L0 = wp7.u5(fm8Var4.s1.a.media);
                            gob gobVar = gvbVar.R0;
                            if (gobVar instanceof aob) {
                                g.K0 = ((aob) gobVar).E;
                            }
                        }
                        D.S(iub.d(gvbVar), g, j2);
                        D.U = new rl8(am8Var, b2);
                        D.V = new sl8(am8Var, dm8Var, null == true ? 1 : 0);
                        break;
                    }
                }
                j = 0;
                n.e0 = j;
                vqb g2 = n.g();
                g2.b0 = true;
                fm8Var = am8Var.x;
                TL_stories.StoryItem storyItem42 = fm8Var.s1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new xm7(am8Var, storyItem42, storyItem2, b);
                if (fm8Var.u0()) {
                }
                D.S(iub.d(gvbVar), g2, j2);
                D.U = new rl8(am8Var, b2);
                D.V = new sl8(am8Var, dm8Var, null == true ? 1 : 0);
                break;
            case 9:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                ys8 ys8Var2 = (ys8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.r4 = null;
                us8 us8Var = photoViewer.i0;
                if (us8Var != null && photoViewer.k0 != null) {
                    us8Var.setLayerType(0, null);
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
                    zs8 zs8Var = photoViewer.s4;
                    if (zs8Var != null) {
                        zs8Var.a.u0(true, true);
                    }
                    zs8 zs8Var2 = photoViewer.t4;
                    if (zs8Var2 != null && !zs8Var2.s) {
                        zs8Var2.a.u0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.g2) != 3 && i3 != 1 && ((ys8Var = photoViewer.d) == null || !ys8Var.P())) {
                        photoViewer.X0();
                    }
                    cke ckeVar = photoViewer.J2;
                    if (ckeVar != null && ckeVar.c0() && photoViewer.v1 && !photoViewer.j7.isEmpty()) {
                        photoViewer.C1(photoViewer.J2.S());
                        photoViewer.r1(true);
                    }
                    if (photoViewer.v4) {
                        photoViewer.H0(num.intValue());
                    }
                    if (ys8Var2 != null) {
                        ys8Var2.e();
                        break;
                    }
                }
                break;
            case 10:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                boolean[] zArr = (boolean[]) this.d;
                TLRPC.GlobalPrivacySettings globalPrivacySettings = (TLRPC.GlobalPrivacySettings) this.e;
                btc btcVar = (btc) this.f;
                if (tL_error5 != null) {
                    privacyControlActivity.T0();
                    break;
                } else {
                    zArr[1] = true;
                    if (globalPrivacySettings != null) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = btcVar.settings;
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
                m39 m39Var = (m39) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = m39Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    p51 Q = w51.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, oo6.M0(2131746422, null));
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
                            bqdVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, parentActivity);
                            alertDialog$Builder.a.V = oo6.M0(2131746418, null);
                            alertDialog$Builder.a.X = oo6.M0(2131746419, null);
                            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        rw2.v(null, 2131743328, w51.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                a69 a69Var = (a69) this.f;
                RectF rectF = ProfileActivity.o7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    a69Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.V = oo6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.X = oo6.a0(null, null, 2131754343, a03.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(oo6.M0(2131747396, null), new yb8(a69Var, (byte) 22));
                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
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
                    a05.a(profileActivity2.getParentActivity(), 1, str2, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity2.D0);
                    break;
                } else {
                    w51.e0(tL_error7);
                    break;
                }
            case 14:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                uec uecVar = (uec) this.d;
                a79 a79Var = (a79) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.o7;
                if (tLObject4 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject4;
                    if (profileActivity3.h1 != 0) {
                        profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1));
                    } else {
                        profileActivity3.getMessagesController().O0(Long.valueOf(profileActivity3.i1));
                    }
                    String str3 = "@" + uecVar.username;
                    String format = oo6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = vk0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = vk0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    p51 w = new w51(a79Var.v1, profileActivity3.D0).w(R.drawable.filled_username, an.d4(an.X2(oo6.a0(null, null, 2131750438, str3, format, e, TextUtils.isEmpty(e2) ? "" : cz6.n("(", e2, ")"))), new s39(profileActivity3, tL_collectibleInfo, (byte) 7)));
                    o59 o59Var = new o59(profileActivity3, tL_collectibleInfo, null == true ? 1 : 0);
                    t41 t41Var = w.e;
                    if (t41Var != null) {
                        t41Var.setOnClickListener(o59Var);
                    }
                    w.k(false);
                    break;
                } else {
                    w51.e0(tL_error8);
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
                n89 n89Var = (n89) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                e eVar2 = n89Var.e;
                if (str4.equals(n89Var.H)) {
                    if (!n89Var.x && (eVar2 instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().v0(false);
                            ((ProfileActivity) eVar2).S.d.setText(oo6.M0(2131745032, null));
                        } catch (Exception e3) {
                            lk4.g(e3, true);
                        }
                    }
                    n89Var.x = true;
                    n89Var.r = arrayList4;
                    n89Var.s = arrayList5;
                    n89Var.n = arrayList6;
                    n89Var.f();
                    if (eVar2 instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().v0(false);
                            break;
                        } catch (Exception e4) {
                            lk4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 17:
                qh9 qh9Var = (qh9) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ph9 ph9Var = (ph9) this.e;
                hh7 hh7Var = (hh7) this.f;
                int i11 = qh9Var.a;
                wp7.w1(i11).q4(arrayList7, true);
                wp7.w1(i11).j4(arrayList8, true);
                ph9Var.e = hh7Var;
                if (hh7Var != null) {
                    hh7Var.l(ph9Var.a, ph9Var.b);
                }
                qh9Var.l();
                q28.f(i11).k(q28.H1, new Object[0]);
                break;
            case 18:
                qh9 qh9Var2 = (qh9) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList<Integer> arrayList9 = (ArrayList) this.d;
                s9d s9dVar = (s9d) this.e;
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
                    s9dVar.id = arrayList9;
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        s9dVar.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(qh9Var2.a).sendRequest(s9dVar, null);
                    break;
                } else {
                    lk4.d("received " + tLObject6 + " " + tL_error10 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 19:
                qh9 qh9Var3 = (qh9) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                qh9Var3.e = false;
                int i14 = qh9Var3.a;
                wp7.w1(i14).q4(arrayList11, true);
                wp7.w1(i14).j4(arrayList12, true);
                ArrayList arrayList14 = qh9Var3.b;
                arrayList14.clear();
                arrayList14.addAll(arrayList13);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    qh9Var3.i(null, false);
                }
                q28.f(i14).k(q28.H1, new Object[0]);
                break;
            case 20:
                ((pia) this.b).n((View) this.c, Long.valueOf(((ao) this.d).documentId), (TLRPC.Document) this.e, ((zha) this.f).s, null);
                break;
            case 21:
                fja fjaVar = (fja) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject7;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.n0(password);
                    fjaVar.U0(user3, twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 22:
                qka qkaVar = (qka) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                tj9 tj9Var = (tj9) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(user4);
                ela elaVar = qkaVar.b;
                a03.r(elaVar.w).i(arrayList15, false);
                new w51(elaVar, elaVar.s).Q(R.raw.ic_ban, 36, oo6.a0(null, null, 2131751389, str5)).j();
                tj9Var.a(true, elaVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 23:
                fma fmaVar = (fma) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.e;
                jbd jbdVar = (jbd) this.f;
                int i15 = fmaVar.S1;
                e eVar3 = fmaVar.q1;
                if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                    vk0 h = vk0.h();
                    Activity parentActivity2 = eVar3.getParentActivity();
                    k5 a = k5.a(i15);
                    rl2 rl2Var = new rl2((byte) 8, false);
                    rl2Var.c0(fmaVar.Y1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(rl2Var.k()));
                    break;
                } else if (tL_error12 != null) {
                    dl.c0(i15, tL_error12, eVar3, jbdVar, new Object[0]);
                    break;
                }
                break;
            case 24:
                xoa xoaVar = (xoa) this.b;
                soa soaVar = (soa) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                omb ombVar = (omb) this.f;
                if (((qoa) soaVar.d.get(0)).f != null) {
                    soaVar.b();
                } else {
                    xoaVar.I.putAll(hashMap);
                    xoaVar.J.put(str6, soaVar);
                    xoa xoaVar2 = soaVar.o;
                    xoaVar2.getNotificationCenter().k(q28.y1, soaVar.e);
                    soaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList16 = soaVar.d;
                    int size4 = arrayList16.size();
                    for (int i16 = 0; i16 < size4; i16++) {
                        xoaVar2.getFileLoader().k0(false, 67108864, ((qoa) arrayList16.get(i16)).a, true);
                    }
                    xoaVar.getNotificationCenter().k(q28.x1, str6);
                    ombVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    lk4.g(th, true);
                    return;
                }
            case 25:
                xoa xoaVar3 = (xoa) this.b;
                joa joaVar = (joa) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                hh7 hh7Var2 = (hh7) this.f;
                joaVar.l = null;
                joaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        joaVar.g = photoSize;
                        joaVar.h = document2;
                    }
                }
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(hh7Var2.k);
                xoaVar3.getMessagesStorage().o1(arrayList17, false, true, false, 0, false, hh7Var2.r1 ? 1 : 0, 0L);
                joaVar.p = true;
                xoaVar3.L(joaVar, -1);
                xoaVar3.getNotificationCenter().k(51, joaVar.m.k);
                break;
            case 26:
                xoa xoaVar4 = (xoa) this.b;
                File file2 = (File) this.c;
                an.h3(new gaa(xoaVar4, xoaVar4.z(file2.toString(), null, false), (hh7) this.d, file2, (joa) this.e, (String) this.f, (byte) 5));
                break;
            case 27:
                f3b f3bVar = (f3b) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                hxa hxaVar = (hxa) this.f;
                ArrayList arrayList18 = f3bVar.b;
                f3bVar.d = false;
                int i17 = f3bVar.a;
                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                if (!(tLObject9 instanceof TLRPC.Updates)) {
                    if (tL_error13 != null) {
                        f3bVar.g("upload error " + tL_error13.text);
                        String str7 = tL_error13.text;
                        if (str7 != null && str7.startsWith("FLOOD_WAIT_")) {
                            f3bVar.f = Math.max(60, Utilities.z(tL_error13.text).intValue()) + currentTime;
                        } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error13.text)) {
                            f3bVar.e = currentTime + 60;
                        }
                    }
                    objArr = false;
                    if (objArr != false && !f3bVar.g) {
                        f3bVar.h = false;
                        for (size = arrayList18.size() - 1; size >= 0; size--) {
                            if (hashSet2.contains(((e3b) arrayList18.get(size)).b.event_id)) {
                                arrayList18.remove(size);
                            } else {
                                String str8 = ((e3b) arrayList18.get(size)).b.trigger;
                                if (!"foreground".equals(str8) && !"resume".equals(str8) && !"background".equals(str8)) {
                                    f3bVar.h = true;
                                }
                            }
                        }
                        f3bVar.j();
                    }
                    if (hxaVar == null) {
                        hxaVar.run();
                        break;
                    } else if (objArr != false) {
                        f3bVar.l();
                        break;
                    }
                } else {
                    f3bVar.e = 0;
                    wp7.w1(i17).f4((TLRPC.Updates) tLObject9, false);
                }
                objArr = true;
                if (objArr != false) {
                    f3bVar.h = false;
                    while (size >= 0) {
                    }
                    f3bVar.j();
                }
                if (hxaVar == null) {
                }
                break;
            case 28:
                a();
                break;
            default:
                tfb tfbVar = (tfb) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.c;
                a55 a55Var = (a55) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error14 != null) {
                    a55Var.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject10 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject10;
                        paymentForm.invoice.recurring = true;
                        wp7.w1(tfbVar.a).q4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject10 instanceof vmc) {
                        pVar = new p((vmc) tLObject10);
                    }
                    if (pVar != null) {
                        pVar.d1 = new vja(a55Var, (byte) 14);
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
                        a55Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cs7(o48 o48Var, ArrayList arrayList, dv6 dv6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 2;
        this.b = o48Var;
        this.c = arrayList;
        this.f = dv6Var;
        this.d = arrayList2;
        this.e = collection;
    }

    public /* synthetic */ cs7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
