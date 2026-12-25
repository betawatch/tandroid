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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_contacts_importContacts;
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fz7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = tL_error;
        this.d = obj3;
        this.f = obj4;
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
        m3b m3bVar = (m3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        HashSet hashSet = (HashSet) this.d;
        pxa pxaVar = (pxa) this.f;
        ArrayList arrayList = m3bVar.b;
        m3bVar.d = false;
        int i = m3bVar.a;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (!(tLObject instanceof TLRPC.Updates)) {
            if (tL_error != null) {
                m3bVar.g("upload error " + tL_error.text);
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    m3bVar.f = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error.text)) {
                    m3bVar.e = currentTime + 60;
                }
            }
            z = false;
            if (z && !m3bVar.g) {
                m3bVar.h = false;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (hashSet.contains(((l3b) arrayList.get(size)).b.event_id)) {
                        arrayList.remove(size);
                    } else {
                        String str2 = ((l3b) arrayList.get(size)).b.trigger;
                        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
                            m3bVar.h = true;
                        }
                    }
                }
                m3bVar.j();
            }
            if (pxaVar == null) {
                pxaVar.run();
                return;
            } else {
                if (z) {
                    m3bVar.l();
                    return;
                }
                return;
            }
        }
        m3bVar.e = 0;
        cq7.w1(i).e4((TLRPC.Updates) tLObject, false);
        z = true;
        if (z) {
            m3bVar.h = false;
            while (size >= 0) {
            }
            m3bVar.j();
        }
        if (pxaVar == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        boolean z;
        ab3 ab3Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        mvb mvbVar;
        int i3;
        ct8 ct8Var;
        String str;
        z6c z6cVar;
        TL_stars.starGiftAttributeModel stargiftattributemodel;
        Double d;
        long j = 0;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        byte b = 1;
        switch (this.a) {
            case 0:
                hz7 hz7Var = (hz7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLMethod_contacts_importContacts tLMethod_contacts_importContacts = (TLMethod_contacts_importContacts) this.f;
                e eVar = hz7Var.E1;
                hz7Var.z1 = false;
                if (tL_contacts_importedContacts != null) {
                    if (tL_contacts_importedContacts.users.isEmpty()) {
                        if (eVar.getParentActivity() != null) {
                            cn.X3(hz7Var.P1, true, 0.5f, true, true);
                            cn.X3(hz7Var.Q1, false, 0.5f, true, true);
                            el.u(eVar, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                            break;
                        }
                    } else {
                        cq7.w1(hz7Var.a).p4(tL_contacts_importedContacts.users, false);
                        cq7.w1(hz7Var.a).O3(tL_contacts_importedContacts.users.get(0), null, eVar, 1);
                        hz7Var.dismiss();
                        break;
                    }
                } else {
                    cn.X3(hz7Var.P1, true, 0.5f, true, true);
                    cn.X3(hz7Var.Q1, false, 0.5f, true, true);
                    el.c0(hz7Var.a, tL_error, eVar, tLMethod_contacts_importContacts, new Object[0]);
                    break;
                }
                break;
            case 1:
                ((t48) this.b).C((ArrayList) this.c, (jv6) this.d, (ArrayList) this.e, (Collection) this.f);
                break;
            case 2:
                hg8 hg8Var = (hg8) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                p18 p18Var = (p18) this.c;
                at4 at4Var = (at4) this.d;
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = (TLMethod_account_verifyEmail) this.f;
                wg8 wg8Var = hg8Var.a;
                if (tL_error2 == null) {
                    wg8Var.F1.c(wg8Var.I, (String) wg8Var.w1.get("email"), null, null, null, null, null, null, null, null, p18Var, at4Var);
                    break;
                } else {
                    i = ((e) wg8Var).currentAccount;
                    el.c0(i, tL_error2, wg8Var, tLMethod_account_verifyEmail, new Object[0]);
                    at4Var.h0(null, null);
                    break;
                }
            case 3:
                sg8 sg8Var = (sg8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                Bundle bundle = (Bundle) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLMethod_auth_resendCode tLMethod_auth_resendCode = (TLMethod_auth_resendCode) this.f;
                sg8Var.N = false;
                wg8 wg8Var2 = sg8Var.U;
                if (tL_error3 == null) {
                    wg8Var2.m1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) wg8Var2).currentAccount;
                    ef efVar = (ef) el.c0(i2, tL_error3, wg8Var2, tLMethod_auth_resendCode, new Object[0]);
                    if (efVar != null && tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                        efVar.q0 = new og8(sg8Var, b);
                    }
                }
                wg8Var2.I1();
                break;
            case 4:
                ((p) this.b).v0((TLRPC.TL_error) this.e, (TLObject) this.c, (String) this.d, (TLMethod_account_getPassword) this.f);
                break;
            case 5:
                jm8 jm8Var = (jm8) this.b;
                epb epbVar = (epb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                wsb wsbVar = (wsb) this.f;
                ql8 ql8Var = jm8Var.G0;
                ab3 ab3Var2 = jm8Var.f0;
                if (epbVar != null) {
                    epbVar.run();
                }
                if (tL_error4 == null || "STORY_NOT_MODIFIED".equals(tL_error4.text)) {
                    storyItem.parsedPrivacy = wsbVar;
                    ArrayList arrayList = wsbVar.b;
                    int i4 = wsbVar.a;
                    ArrayList arrayList2 = wsbVar.c;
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
                                    i6 = u9e.f(i6, 1, tL_inputPrivacyValueDisallowUsers.users.get(i6).user_id, tL_privacyValueDisallowUsers.users);
                                    tL_inputPrivacyValueDisallowUsers = tL_inputPrivacyValueDisallowUsers;
                                    ab3Var2 = ab3Var2;
                                }
                                ab3Var = ab3Var2;
                                arrayList3.add(tL_privacyValueDisallowUsers);
                            } else {
                                ab3Var = ab3Var2;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule;
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    for (int i7 = 0; i7 < tL_inputPrivacyValueAllowUsers.users.size(); i7 = u9e.f(i7, 1, tL_inputPrivacyValueAllowUsers.users.get(i7).user_id, tL_privacyValueAllowUsers.users)) {
                                    }
                                    arrayList3.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i5++;
                            ab3Var2 = ab3Var;
                        }
                        ab3Var = ab3Var2;
                        i5++;
                        ab3Var2 = ab3Var;
                    }
                    ab3 ab3Var3 = ab3Var2;
                    storyItem.privacy = arrayList3;
                    storyItem.close_friends = i4 == 1;
                    storyItem.contacts = i4 == 2;
                    storyItem.selected_contacts = i4 == 3;
                    cq7.w1(jm8Var.g2).S1().s0(storyItem.dialogId, storyItem, true);
                    jm8Var.F3 = true;
                    if (i4 == 4) {
                        new b61(ql8Var, ab3Var3).Q(R.raw.contact_check, 36, uo6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new b61(ql8Var, ab3Var3).Q(R.raw.contact_check, 36, uo6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList2.isEmpty()) {
                            new b61(ql8Var, ab3Var3).Q(R.raw.contact_check, 36, uo6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new b61(ql8Var, ab3Var3).Q(R.raw.contact_check, 36, uo6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        Iterator it = wsbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        b61 b61Var = new b61(ql8Var, ab3Var3);
                        int size = hashSet.size();
                        z = false;
                        b61Var.Q(R.raw.contact_check, 36, uo6.G(size, "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    yw2.v(null, 2131743328, new b61(ql8Var, ab3Var2), R.raw.error, 36);
                    z = false;
                }
                jm8Var.W0(z);
                break;
            case 6:
                bn3 bn3Var = (bn3) this.b;
                to3 to3Var = (to3) this.c;
                Long l = (Long) this.d;
                uub uubVar = (uub) this.e;
                Runnable runnable = (Runnable) this.f;
                if (bn3Var == null) {
                    bn3Var = to3Var.e(l.longValue());
                }
                uubVar.Y(pub.c(bn3Var));
                runnable.run();
                break;
            case 7:
                em8 em8Var = (em8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                nvb nvbVar = (nvb) this.e;
                hm8 hm8Var = (hm8) this.f;
                uub D = uub.D(activity, em8Var.x.g2);
                u50 u50Var = em8Var.x.q2;
                long j2 = (u50Var == null || (mvbVar = (mvb) u50Var.c) == null) ? 0L : mvbVar.currentPosition;
                crb n = crb.n(em8Var.x.s1.f(), em8Var.x.s1.a);
                jm8 jm8Var2 = em8Var.x;
                n.e = jm8Var2.f1;
                TL_stories.StoryItem storyItem3 = jm8Var2.s1.a;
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
                    }
                }
                n.e0 = j;
                crb g = n.g();
                g.b0 = true;
                jm8 jm8Var3 = em8Var.x;
                TL_stories.StoryItem storyItem4 = jm8Var3.s1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new z08((Object) em8Var, (Object) storyItem4, (Object) storyItem2, (byte) 3);
                if (jm8Var3.u0()) {
                    jm8 jm8Var4 = em8Var.x;
                    g.J0 = jm8Var4.f1;
                    g.L0 = cq7.t5(jm8Var4.s1.a.media);
                    nob nobVar = nvbVar.R0;
                    if (nobVar instanceof hob) {
                        g.K0 = ((hob) nobVar).E;
                    }
                }
                D.S(pub.d(nvbVar), g, j2);
                D.U = new vl8(em8Var, b);
                D.V = new wl8(em8Var, hm8Var, null == true ? 1 : 0);
                break;
            case 8:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                ct8 ct8Var2 = (ct8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.r4 = null;
                ys8 ys8Var = photoViewer.i0;
                if (ys8Var != null && photoViewer.k0 != null) {
                    ys8Var.setLayerType(0, null);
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
                    dt8 dt8Var = photoViewer.s4;
                    if (dt8Var != null) {
                        dt8Var.a.u0(true, true);
                    }
                    dt8 dt8Var2 = photoViewer.t4;
                    if (dt8Var2 != null && !dt8Var2.s) {
                        dt8Var2.a.u0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.g2) != 3 && i3 != 1 && ((ct8Var = photoViewer.d) == null || !ct8Var.P())) {
                        photoViewer.X0();
                    }
                    a1d a1dVar = photoViewer.J2;
                    if (a1dVar != null && a1dVar.c0() && photoViewer.v1 && !photoViewer.j7.isEmpty()) {
                        photoViewer.C1(photoViewer.J2.S());
                        photoViewer.r1(true);
                    }
                    if (photoViewer.v4) {
                        photoViewer.H0(num.intValue());
                    }
                    if (ct8Var2 != null) {
                        ct8Var2.e();
                        break;
                    }
                }
                break;
            case 9:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                boolean[] zArr = (boolean[]) this.c;
                TLRPC.GlobalPrivacySettings globalPrivacySettings = (TLRPC.GlobalPrivacySettings) this.d;
                TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = (TLMethod_account_setGlobalPrivacySettings) this.f;
                if (tL_error5 != null) {
                    privacyControlActivity.T0();
                    break;
                } else {
                    zArr[1] = true;
                    if (globalPrivacySettings != null) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = tLMethod_account_setGlobalPrivacySettings.settings;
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
            case 10:
                r39 r39Var = (r39) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                PrivacyControlActivity privacyControlActivity2 = r39Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    u51 Q = b61.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, uo6.M0(2131746422, null));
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
                        privacyControlActivity2.getMessagesStorage().p2(userFull, false);
                    }
                    if (tL_error6 != null && (str = tL_error6.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        if (privacyControlActivity2.getParentActivity() != null) {
                            Activity parentActivity = privacyControlActivity2.getParentActivity();
                            z6cVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, parentActivity);
                            alertDialog$Builder.a.V = uo6.M0(2131746418, null);
                            alertDialog$Builder.a.X = uo6.M0(2131746419, null);
                            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        yw2.v(null, 2131743328, b61.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                f69 f69Var = (f69) this.f;
                RectF rectF = ProfileActivity.o7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    f69Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.V = uo6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.X = uo6.a0(null, null, 2131754343, h03.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(uo6.M0(2131747396, null), new dc8(f69Var, (byte) 22));
                    alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 12:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.e;
                RectF rectF2 = ProfileActivity.o7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    f05.a(profileActivity2.getParentActivity(), 1, str2, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity2.D0);
                    break;
                } else {
                    b61.e0(tL_error7);
                    break;
                }
            case 13:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                f79 f79Var = (f79) this.f;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.e;
                RectF rectF3 = ProfileActivity.o7;
                if (tLObject4 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject4;
                    if (profileActivity3.h1 != 0) {
                        profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1));
                    } else {
                        profileActivity3.getMessagesController().O0(Long.valueOf(profileActivity3.i1));
                    }
                    String str3 = "@" + tL_username.username;
                    String format = uo6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = yk0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = yk0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    u51 w = new b61(f79Var.v1, profileActivity3.D0).w(R.drawable.filled_username, cn.c4(cn.W2(uo6.a0(null, null, 2131750438, str3, format, e, TextUtils.isEmpty(e2) ? "" : jz6.n("(", e2, ")"))), new x39(profileActivity3, tL_collectibleInfo, (byte) 7)));
                    t59 t59Var = new t59(profileActivity3, tL_collectibleInfo, null == true ? 1 : 0);
                    y41 y41Var = w.e;
                    if (y41Var != null) {
                        y41Var.setOnClickListener(t59Var);
                    }
                    w.k(false);
                    break;
                } else {
                    b61.e0(tL_error8);
                    break;
                }
            case 14:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity4.Z2(tLObject5, userFull2, tL_birthday2, tL_error9);
                break;
            case 15:
                r89 r89Var = (r89) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                e eVar2 = r89Var.e;
                if (str4.equals(r89Var.H)) {
                    if (!r89Var.x && (eVar2 instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().v0(false);
                            ((ProfileActivity) eVar2).S.d.setText(uo6.M0(2131745032, null));
                        } catch (Exception e3) {
                            rk4.g(e3, true);
                        }
                    }
                    r89Var.x = true;
                    r89Var.r = arrayList4;
                    r89Var.s = arrayList5;
                    r89Var.n = arrayList6;
                    r89Var.f();
                    if (eVar2 instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().v0(false);
                            break;
                        } catch (Exception e4) {
                            rk4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 16:
                vh9 vh9Var = (vh9) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                uh9 uh9Var = (uh9) this.e;
                qh7 qh7Var = (qh7) this.f;
                int i11 = vh9Var.a;
                cq7.w1(i11).p4(arrayList7, true);
                cq7.w1(i11).i4(arrayList8, true);
                uh9Var.e = qh7Var;
                if (qh7Var != null) {
                    qh7Var.l(uh9Var.a, uh9Var.b);
                }
                vh9Var.l();
                v28.f(i11).k(v28.H1, new Object[0]);
                break;
            case 17:
                vh9 vh9Var2 = (vh9) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList<Integer> arrayList9 = (ArrayList) this.d;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = (TLMethod_messages_sendQuickReplyMessages) this.f;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                if (tLObject6 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList10 = ((TLRPC.TL_messages_messages) tLObject6).messages;
                    arrayList9.clear();
                    int size2 = arrayList10.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        TLRPC.Message message = arrayList10.get(i12);
                        i12++;
                        arrayList9.add(Integer.valueOf(message.id));
                    }
                    tLMethod_messages_sendQuickReplyMessages.id = arrayList9;
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        tLMethod_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(vh9Var2.a).sendRequest(tLMethod_messages_sendQuickReplyMessages, null);
                    break;
                } else {
                    rk4.d("received " + tLObject6 + " " + tL_error10 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 18:
                vh9 vh9Var3 = (vh9) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                vh9Var3.e = false;
                int i14 = vh9Var3.a;
                cq7.w1(i14).p4(arrayList11, true);
                cq7.w1(i14).i4(arrayList12, true);
                ArrayList arrayList14 = vh9Var3.b;
                arrayList14.clear();
                arrayList14.addAll(arrayList13);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    vh9Var3.i(null, false);
                }
                v28.f(i14).k(v28.H1, new Object[0]);
                break;
            case 19:
                TLObject tLObject7 = (TLObject) this.b;
                HashMap hashMap = (HashMap) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                g65 g65Var = (g65) this.e;
                ig9 ig9Var = (ig9) this.f;
                if (tLObject7 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList15 = ((TL_stars.resaleStarGifts) tLObject7).gifts;
                    int size3 = arrayList15.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        TL_stars.StarGift starGift = arrayList15.get(i15);
                        i15++;
                        TL_stars.StarGift starGift2 = starGift;
                        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (stargiftattributemodel = (TL_stars.starGiftAttributeModel) zfb.i(starGift2.attributes, TL_stars.starGiftAttributeModel.class)) != null && stargiftattributemodel.document != null) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                            jl resellAmount = tL_starGiftUnique.getResellAmount(kl.b);
                            double c = !resellAmount.l() ? resellAmount.c() : zt9.F0(tL_starGiftUnique.getResellAmount(kl.a).a());
                            if (c >= 0.0d && ((d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id))) == null || c < d.doubleValue())) {
                                hashMap.put(Long.valueOf(stargiftattributemodel.document.id), Double.valueOf(c));
                            }
                        }
                    }
                }
                zArr2[0] = true;
                if (g65Var.isShowing()) {
                    ig9Var.run();
                    break;
                }
                break;
            case 20:
                ((xia) this.b).n((View) this.c, Long.valueOf(((co) this.d).documentId), (TLRPC.Document) this.e, ((gia) this.f).s, null);
                break;
            case 21:
                mja mjaVar = (mja) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject8;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    mjaVar.U0(user3, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 22:
                xka xkaVar = (xka) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                yj9 yj9Var = (yj9) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList16 = new ArrayList();
                arrayList16.add(user4);
                mla mlaVar = xkaVar.b;
                h03.r(mlaVar.w).i(arrayList16, false);
                new b61(mlaVar, mlaVar.s).Q(R.raw.ic_ban, 36, uo6.a0(null, null, 2131751389, str5)).j();
                yj9Var.a(true, mlaVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 23:
                nma nmaVar = (nma) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.e;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) this.f;
                int i16 = nmaVar.S1;
                e eVar3 = nmaVar.q1;
                if (tLObject9 instanceof TLRPC.TL_boolTrue) {
                    yk0 h = yk0.h();
                    Activity parentActivity2 = eVar3.getParentActivity();
                    k5 a = k5.a(i16);
                    zl2 zl2Var = new zl2((byte) 8, false);
                    zl2Var.c0(nmaVar.Y1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(zl2Var.C()));
                    break;
                } else if (tL_error12 != null) {
                    el.c0(i16, tL_error12, eVar3, tLMethod_payments_canPurchaseStore, new Object[0]);
                    break;
                }
                break;
            case 24:
                epa epaVar = (epa) this.b;
                zoa zoaVar = (zoa) this.c;
                HashMap hashMap2 = (HashMap) this.d;
                String str6 = (String) this.e;
                vmb vmbVar = (vmb) this.f;
                if (((xoa) zoaVar.d.get(0)).f != null) {
                    zoaVar.b();
                } else {
                    epaVar.I.putAll(hashMap2);
                    epaVar.J.put(str6, zoaVar);
                    epa epaVar2 = zoaVar.o;
                    epaVar2.getNotificationCenter().k(v28.y1, zoaVar.e);
                    zoaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList17 = zoaVar.d;
                    int size4 = arrayList17.size();
                    for (int i17 = 0; i17 < size4; i17++) {
                        epaVar2.getFileLoader().k0(false, 67108864, ((xoa) arrayList17.get(i17)).a, true);
                    }
                    epaVar.getNotificationCenter().k(v28.x1, str6);
                    vmbVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    rk4.g(th, true);
                    return;
                }
            case 25:
                epa epaVar3 = (epa) this.b;
                qoa qoaVar = (qoa) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                qh7 qh7Var2 = (qh7) this.f;
                qoaVar.l = null;
                qoaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        qoaVar.g = photoSize;
                        qoaVar.h = document2;
                    }
                }
                ArrayList arrayList18 = new ArrayList();
                arrayList18.add(qh7Var2.k);
                epaVar3.getMessagesStorage().n1(arrayList18, false, true, false, 0, false, qh7Var2.r1 ? 1 : 0, 0L);
                qoaVar.p = true;
                epaVar3.L(qoaVar, -1);
                epaVar3.getNotificationCenter().k(51, qoaVar.m.k);
                break;
            case 26:
                epa epaVar4 = (epa) this.b;
                File file2 = (File) this.c;
                cn.g3(new naa(epaVar4, epaVar4.z(file2.toString(), null, false), (qh7) this.d, file2, (qoa) this.e, (String) this.f, (byte) 5));
                break;
            case 27:
                a();
                break;
            case 28:
                zfb zfbVar = (zfb) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.e;
                cj2 cj2Var = (cj2) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    cj2Var.a(Boolean.FALSE, tL_error13.text);
                    break;
                } else {
                    if (tLObject10 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject10;
                        paymentForm.invoice.recurring = true;
                        cq7.w1(zfbVar.a).p4(paymentForm.users, false);
                        pVar2 = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject10 instanceof TLRPC.PaymentReceipt) {
                        pVar2 = new p((TLRPC.PaymentReceipt) tLObject10);
                    }
                    if (pVar2 != null) {
                        pVar2.d1 = new cka(cj2Var, (byte) 15);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (cn.w1(R)) {
                                wi0 wi0Var = new wi0();
                                wi0Var.a = true;
                                R.showAsSheet(pVar2, wi0Var);
                                break;
                            } else {
                                R.presentFragment(pVar2);
                                break;
                            }
                        }
                    } else {
                        cj2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            default:
                zfb zfbVar2 = (zfb) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.e;
                e55 e55Var = (e55) this.c;
                TLObject tLObject11 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error14 != null) {
                    e55Var.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject11 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject11;
                        paymentForm2.invoice.recurring = true;
                        cq7.w1(zfbVar2.a).p4(paymentForm2.users, false);
                        pVar = new p(paymentForm2, tL_inputInvoiceStars2, null);
                    } else if (tLObject11 instanceof TLRPC.PaymentReceipt) {
                        pVar = new p((TLRPC.PaymentReceipt) tLObject11);
                    }
                    if (pVar != null) {
                        pVar.d1 = new cka(e55Var, (byte) 14);
                        e R2 = LaunchActivity.R();
                        if (R2 != null) {
                            if (cn.w1(R2)) {
                                wi0 wi0Var2 = new wi0();
                                wi0Var2.a = true;
                                R2.showAsSheet(pVar, wi0Var2);
                                break;
                            } else {
                                R2.presentFragment(pVar);
                                break;
                            }
                        }
                    } else {
                        e55Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fz7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ fz7(Object obj, TLObject tLObject, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.d = obj2;
        this.f = obj3;
        this.e = tL_error;
    }

    public /* synthetic */ fz7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.e = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.f = tLObject;
    }
}
