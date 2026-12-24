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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ht7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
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
        uwa uwaVar = (uwa) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        HashSet hashSet = (HashSet) this.d;
        dra draVar = (dra) this.f;
        ArrayList arrayList = uwaVar.b;
        uwaVar.d = false;
        int i = uwaVar.a;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (!(tLObject instanceof TLRPC.Updates)) {
            if (tL_error != null) {
                uwaVar.g("upload error " + tL_error.text);
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    uwaVar.f = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error.text)) {
                    uwaVar.e = currentTime + 60;
                }
            }
            z = false;
            if (z && !uwaVar.g) {
                uwaVar.h = false;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (hashSet.contains(((twa) arrayList.get(size)).b.event_id)) {
                        arrayList.remove(size);
                    } else {
                        String str2 = ((twa) arrayList.get(size)).b.trigger;
                        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
                            uwaVar.h = true;
                        }
                    }
                }
                uwaVar.j();
            }
            if (draVar == null) {
                draVar.run();
                return;
            } else {
                if (z) {
                    uwaVar.l();
                    return;
                }
                return;
            }
        }
        uwaVar.e = 0;
        pk7.u1(i).b4((TLRPC.Updates) tLObject, false);
        z = true;
        if (z) {
            uwaVar.h = false;
            while (size >= 0) {
            }
            uwaVar.j();
        }
        if (draVar == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:321:0x08c7  */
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
        vg8 vg8Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        pob pobVar;
        int i3;
        qn8 qn8Var;
        String str;
        k0c k0cVar;
        TL_stars.starGiftAttributeModel stargiftattributemodel;
        Double d;
        byte b = 3;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                jt7 jt7Var = (jt7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLMethod_contacts_importContacts tLMethod_contacts_importContacts = (TLMethod_contacts_importContacts) this.f;
                e eVar = jt7Var.B1;
                jt7Var.w1 = false;
                if (tL_contacts_importedContacts != null) {
                    if (tL_contacts_importedContacts.users.isEmpty()) {
                        if (eVar.getParentActivity() != null) {
                            bm.X3(jt7Var.M1, true, 0.5f, true, true);
                            bm.X3(jt7Var.N1, false, 0.5f, true, true);
                            dk.u(eVar, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                            break;
                        }
                    } else {
                        pk7.u1(jt7Var.a).m4(tL_contacts_importedContacts.users, false);
                        pk7.u1(jt7Var.a).L3(tL_contacts_importedContacts.users.get(0), null, eVar, 1);
                        jt7Var.dismiss();
                        break;
                    }
                } else {
                    bm.X3(jt7Var.M1, true, 0.5f, true, true);
                    bm.X3(jt7Var.N1, false, 0.5f, true, true);
                    dk.c0(jt7Var.a, tL_error, eVar, tLMethod_contacts_importContacts, new Object[0]);
                    break;
                }
                break;
            case 1:
                ((vy7) this.b).C((ArrayList) this.c, (kp6) this.d, (ArrayList) this.e, (Collection) this.f);
                break;
            case 2:
                ua8 ua8Var = (ua8) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                a58 a58Var = (a58) this.c;
                xq4 xq4Var = (xq4) this.d;
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = (TLMethod_account_verifyEmail) this.f;
                jb8 jb8Var = ua8Var.a;
                if (tL_error2 == null) {
                    jb8Var.C1.c(jb8Var.F, (String) jb8Var.t1.get("email"), null, null, null, null, null, null, null, null, a58Var, xq4Var);
                    break;
                } else {
                    i = ((e) jb8Var).currentAccount;
                    dk.c0(i, tL_error2, jb8Var, tLMethod_account_verifyEmail, new Object[0]);
                    xq4Var.j0(null, null);
                    break;
                }
            case 3:
                fb8 fb8Var = (fb8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                Bundle bundle = (Bundle) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLMethod_auth_resendCode tLMethod_auth_resendCode = (TLMethod_auth_resendCode) this.f;
                fb8Var.K = false;
                jb8 jb8Var2 = fb8Var.R;
                if (tL_error3 == null) {
                    jb8Var2.f1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) jb8Var2).currentAccount;
                    de deVar = (de) dk.c0(i2, tL_error3, jb8Var2, tLMethod_auth_resendCode, new Object[0]);
                    if (deVar != null && tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                        deVar.n0 = new bb8(fb8Var, b2);
                    }
                }
                jb8Var2.B1();
                break;
            case 4:
                ((p) this.b).n0((TLRPC.TL_error) this.e, (TLObject) this.c, (String) this.d, (TLMethod_account_getPassword) this.f);
                break;
            case 5:
                vg8 vg8Var2 = (vg8) this.b;
                ijb ijbVar = (ijb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                zlb zlbVar = (zlb) this.f;
                cg8 cg8Var = vg8Var2.D0;
                n83 n83Var = vg8Var2.c0;
                if (ijbVar != null) {
                    ijbVar.run();
                }
                if (tL_error4 == null || "STORY_NOT_MODIFIED".equals(tL_error4.text)) {
                    storyItem.parsedPrivacy = zlbVar;
                    ArrayList arrayList2 = zlbVar.b;
                    int i4 = zlbVar.a;
                    ArrayList arrayList3 = zlbVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList4 = new ArrayList<>();
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList2.get(i5);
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
                                int i6 = 0;
                                while (i6 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i6 = odf.c(i6, 1, tL_inputPrivacyValueDisallowUsers.users.get(i6).user_id, tL_privacyValueDisallowUsers.users);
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
                                    for (int i7 = 0; i7 < tL_inputPrivacyValueAllowUsers.users.size(); i7 = odf.c(i7, 1, tL_inputPrivacyValueAllowUsers.users.get(i7).user_id, tL_privacyValueAllowUsers.users)) {
                                    }
                                    arrayList4.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i5++;
                            arrayList3 = arrayList;
                        }
                        arrayList = arrayList3;
                        i5++;
                        arrayList3 = arrayList;
                    }
                    ArrayList arrayList5 = arrayList3;
                    storyItem.privacy = arrayList4;
                    storyItem.close_friends = i4 == 1;
                    storyItem.contacts = i4 == 2;
                    storyItem.selected_contacts = i4 == 3;
                    pk7.u1(vg8Var2.d2).Q1().s0(storyItem.dialogId, storyItem, true);
                    vg8Var2.C3 = true;
                    if (i4 == 4) {
                        new j41(cg8Var, n83Var).Q(R.raw.contact_check, 36, wi6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new j41(cg8Var, n83Var).Q(R.raw.contact_check, 36, wi6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList5.isEmpty()) {
                            new j41(cg8Var, n83Var).Q(R.raw.contact_check, 36, wi6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new j41(cg8Var, n83Var).Q(R.raw.contact_check, 36, wi6.G(arrayList5.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList5);
                        Iterator it = zlbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new j41(cg8Var, n83Var).Q(R.raw.contact_check, 36, wi6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    xu2.u(null, 2131743356, new j41(cg8Var, n83Var), R.raw.error, 36);
                    z = false;
                }
                vg8Var2.W0(z);
                break;
            case 6:
                jj3 jj3Var = (jj3) this.b;
                kj3 kj3Var = (kj3) this.c;
                Long l = (Long) this.d;
                xnb xnbVar = (xnb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (jj3Var == null) {
                    jj3Var = kj3Var.e(l.longValue());
                }
                xnbVar.Y(tnb.c(jj3Var));
                runnable.run();
                break;
            case 7:
                qg8 qg8Var = (qg8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                qob qobVar = (qob) this.e;
                tg8 tg8Var = (tg8) this.f;
                xnb D = xnb.D(activity, qg8Var.x.d2);
                k40 k40Var = qg8Var.x.n2;
                long j2 = (k40Var == null || (pobVar = (pob) k40Var.c) == null) ? 0L : pobVar.currentPosition;
                hkb n = hkb.n(qg8Var.x.p1.f(), qg8Var.x.p1.a);
                vg8 vg8Var3 = qg8Var.x;
                n.e = vg8Var3.c1;
                TL_stories.StoryItem storyItem3 = vg8Var3.p1.a;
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
                        hkb g = n.g();
                        g.b0 = true;
                        vg8Var = qg8Var.x;
                        TL_stories.StoryItem storyItem4 = vg8Var.p1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new dv7(qg8Var, storyItem4, storyItem2, b);
                        if (vg8Var.u0()) {
                            vg8 vg8Var4 = qg8Var.x;
                            g.J0 = vg8Var4.c1;
                            g.L0 = pk7.q5(vg8Var4.p1.a.media);
                            rhb rhbVar = qobVar.O0;
                            if (rhbVar instanceof lhb) {
                                g.K0 = ((lhb) rhbVar).E;
                            }
                        }
                        D.S(tnb.d(qobVar), g, j2);
                        D.R = new hg8(qg8Var, b2);
                        D.S = new ig8(qg8Var, tg8Var, null == true ? 1 : 0);
                        break;
                    }
                }
                j = 0;
                n.e0 = j;
                hkb g2 = n.g();
                g2.b0 = true;
                vg8Var = qg8Var.x;
                TL_stories.StoryItem storyItem42 = vg8Var.p1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new dv7(qg8Var, storyItem42, storyItem2, b);
                if (vg8Var.u0()) {
                }
                D.S(tnb.d(qobVar), g2, j2);
                D.R = new hg8(qg8Var, b2);
                D.S = new ig8(qg8Var, tg8Var, null == true ? 1 : 0);
                break;
            case 8:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                qn8 qn8Var2 = (qn8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                mn8 mn8Var = photoViewer.f0;
                if (mn8Var != null && photoViewer.h0 != null) {
                    mn8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.I0();
                    photoViewer.n4 = 0L;
                    photoViewer.H1 = null;
                    photoViewer.F1.a = false;
                    photoViewer.I1 = null;
                    photoViewer.G1.a = false;
                    photoViewer.N1();
                    photoViewer.J1();
                    photoViewer.f0.invalidate();
                    for (ClippingImageView clippingImageView : clippingImageViewArr) {
                        clippingImageView.setVisibility(8);
                    }
                    rn8 rn8Var = photoViewer.p4;
                    if (rn8Var != null) {
                        rn8Var.a.t0(true, true);
                    }
                    rn8 rn8Var2 = photoViewer.q4;
                    if (rn8Var2 != null && !rn8Var2.s) {
                        rn8Var2.a.t0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.d2) != 3 && i3 != 1 && ((qn8Var = photoViewer.d) == null || !qn8Var.P())) {
                        photoViewer.X0();
                    }
                    ctc ctcVar = photoViewer.G2;
                    if (ctcVar != null && ctcVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.C1(photoViewer.G2.S());
                        photoViewer.r1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.H0(num.intValue());
                    }
                    if (qn8Var2 != null) {
                        qn8Var2.e();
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
                    privacyControlActivity.M0();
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
                        privacyControlActivity.C0();
                    }
                    privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                    break;
                }
            case 10:
                ay8 ay8Var = (ay8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                PrivacyControlActivity privacyControlActivity2 = ay8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    b41 Q = j41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, wi6.M0(2131746450, null));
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
                            k0cVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, parentActivity);
                            alertDialog$Builder.a.S = wi6.M0(2131746446, null);
                            alertDialog$Builder.a.U = wi6.M0(2131746447, null);
                            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        xu2.u(null, 2131743356, j41.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                pz8 pz8Var = (pz8) this.f;
                RectF rectF = ProfileActivity.g7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    pz8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.S = wi6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.U = wi6.a0(null, null, 2131754343, yx2.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(wi6.M0(2131747424, null), new e78(pz8Var, (byte) 21));
                    alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
            case 12:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.e;
                RectF rectF2 = ProfileActivity.g7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    hv4.a(profileActivity2.getParentActivity(), 1, str2, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity2.A0);
                    break;
                } else {
                    j41.e0(tL_error7);
                    break;
                }
            case 13:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                l19 l19Var = (l19) this.f;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.e;
                RectF rectF3 = ProfileActivity.g7;
                if (tLObject4 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject4;
                    if (profileActivity3.e1 != 0) {
                        profileActivity3.getMessagesController().Z1(Long.valueOf(profileActivity3.e1));
                    } else {
                        profileActivity3.getMessagesController().M0(Long.valueOf(profileActivity3.f1));
                    }
                    String str3 = "@" + tL_username.username;
                    String format = wi6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = mj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = mj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    b41 w = new j41(l19Var.s1, profileActivity3.A0).w(R.drawable.filled_username, bm.c4(bm.W2(wi6.a0(null, null, 2131750471, str3, format, e, TextUtils.isEmpty(e2) ? "" : ho4.x("(", e2, ")"))), new vk8(profileActivity3, tL_collectibleInfo, (byte) 28)));
                    b09 b09Var = new b09(profileActivity3, tL_collectibleInfo, null == true ? 1 : 0);
                    f31 f31Var = w.e;
                    if (f31Var != null) {
                        f31Var.setOnClickListener(b09Var);
                    }
                    w.k(false);
                    break;
                } else {
                    j41.e0(tL_error8);
                    break;
                }
            case 14:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                RectF rectF4 = ProfileActivity.g7;
                profileActivity4.Q2(tLObject5, userFull2, tL_birthday2, tL_error9);
                break;
            case 15:
                y29 y29Var = (y29) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                e eVar2 = y29Var.e;
                if (str4.equals(y29Var.E)) {
                    if (!y29Var.x && (eVar2 instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar2).P.b.getImageReceiver().u0(false);
                            ((ProfileActivity) eVar2).P.d.setText(wi6.M0(2131745060, null));
                        } catch (Exception e3) {
                            zf4.g(e3, true);
                        }
                    }
                    y29Var.x = true;
                    y29Var.r = arrayList6;
                    y29Var.s = arrayList7;
                    y29Var.n = arrayList8;
                    y29Var.f();
                    if (eVar2 instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar2).P.b.getImageReceiver().u0(false);
                            break;
                        } catch (Exception e4) {
                            zf4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 16:
                bc9 bc9Var = (bc9) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                ac9 ac9Var = (ac9) this.e;
                fc7 fc7Var = (fc7) this.f;
                int i11 = bc9Var.a;
                pk7.u1(i11).m4(arrayList9, true);
                pk7.u1(i11).f4(arrayList10, true);
                ac9Var.e = fc7Var;
                if (fc7Var != null) {
                    fc7Var.l(ac9Var.a, ac9Var.b);
                }
                bc9Var.l();
                xw7.f(i11).k(xw7.H1, new Object[0]);
                break;
            case 17:
                bc9 bc9Var2 = (bc9) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList<Integer> arrayList11 = (ArrayList) this.d;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = (TLMethod_messages_sendQuickReplyMessages) this.f;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                if (tLObject6 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList12 = ((TLRPC.TL_messages_messages) tLObject6).messages;
                    arrayList11.clear();
                    int size = arrayList12.size();
                    int i12 = 0;
                    while (i12 < size) {
                        TLRPC.Message message = arrayList12.get(i12);
                        i12++;
                        arrayList11.add(Integer.valueOf(message.id));
                    }
                    tLMethod_messages_sendQuickReplyMessages.id = arrayList11;
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        tLMethod_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(bc9Var2.a).sendRequest(tLMethod_messages_sendQuickReplyMessages, null);
                    break;
                } else {
                    zf4.d("received " + tLObject6 + " " + tL_error10 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 18:
                bc9 bc9Var3 = (bc9) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                bc9Var3.e = false;
                int i14 = bc9Var3.a;
                pk7.u1(i14).m4(arrayList13, true);
                pk7.u1(i14).f4(arrayList14, true);
                ArrayList arrayList16 = bc9Var3.b;
                arrayList16.clear();
                arrayList16.addAll(arrayList15);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    bc9Var3.i(null, false);
                }
                xw7.f(i14).k(xw7.H1, new Object[0]);
                break;
            case 19:
                TLObject tLObject7 = (TLObject) this.b;
                HashMap hashMap = (HashMap) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                i15 i15Var = (i15) this.e;
                za9 za9Var = (za9) this.f;
                if (tLObject7 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList17 = ((TL_stars.resaleStarGifts) tLObject7).gifts;
                    int size2 = arrayList17.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        TL_stars.StarGift starGift = arrayList17.get(i15);
                        i15++;
                        TL_stars.StarGift starGift2 = starGift;
                        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (stargiftattributemodel = (TL_stars.starGiftAttributeModel) a9b.i(starGift2.attributes, TL_stars.starGiftAttributeModel.class)) != null && stargiftattributemodel.document != null) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.b);
                            double c = !resellAmount.l() ? resellAmount.c() : ho9.A0(tL_starGiftUnique.getResellAmount(jk.a).a());
                            if (c >= 0.0d && ((d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id))) == null || c < d.doubleValue())) {
                                hashMap.put(Long.valueOf(stargiftattributemodel.document.id), Double.valueOf(c));
                            }
                        }
                    }
                }
                zArr2[0] = true;
                if (i15Var.isShowing()) {
                    za9Var.run();
                    break;
                }
                break;
            case 20:
                ((jca) this.b).n((View) this.c, Long.valueOf(((bn) this.d).documentId), (TLRPC.Document) this.e, ((sba) this.f).s, null);
                break;
            case 21:
                yca ycaVar = (yca) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject8;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.f0(password);
                    ycaVar.U0(user3, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 22:
                iea ieaVar = (iea) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                ee9 ee9Var = (ee9) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList18 = new ArrayList();
                arrayList18.add(user4);
                wea weaVar = ieaVar.b;
                yx2.r(weaVar.w).i(arrayList18, false);
                new j41(weaVar, weaVar.s).Q(R.raw.ic_ban, 36, wi6.a0(null, null, 2131751422, str5)).j();
                ee9Var.a(true, weaVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 23:
                xfa xfaVar = (xfa) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.e;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) this.f;
                int i16 = xfaVar.P1;
                e eVar3 = xfaVar.n1;
                if (tLObject9 instanceof TLRPC.TL_boolTrue) {
                    mj0 h = mj0.h();
                    Activity parentActivity2 = eVar3.getParentActivity();
                    k5 a = k5.a(i16);
                    a57 a57Var = new a57((byte) 7, false);
                    a57Var.Y(xfaVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(a57Var.c()));
                    break;
                } else if (tL_error12 != null) {
                    dk.c0(i16, tL_error12, eVar3, tLMethod_payments_canPurchaseStore, new Object[0]);
                    break;
                }
                break;
            case 24:
                pia piaVar = (pia) this.b;
                kia kiaVar = (kia) this.c;
                HashMap hashMap2 = (HashMap) this.d;
                String str6 = (String) this.e;
                zfb zfbVar = (zfb) this.f;
                if (((iia) kiaVar.d.get(0)).f != null) {
                    kiaVar.b();
                } else {
                    piaVar.F.putAll(hashMap2);
                    piaVar.G.put(str6, kiaVar);
                    pia piaVar2 = kiaVar.o;
                    piaVar2.getNotificationCenter().k(xw7.y1, kiaVar.e);
                    kiaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList19 = kiaVar.d;
                    int size3 = arrayList19.size();
                    for (int i17 = 0; i17 < size3; i17++) {
                        piaVar2.getFileLoader().k0(false, 67108864, ((iia) arrayList19.get(i17)).a, true);
                    }
                    piaVar.getNotificationCenter().k(xw7.x1, str6);
                    zfbVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
            case 25:
                pia piaVar3 = (pia) this.b;
                bia biaVar = (bia) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                fc7 fc7Var2 = (fc7) this.f;
                biaVar.l = null;
                biaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        biaVar.g = photoSize;
                        biaVar.h = document2;
                    }
                }
                ArrayList arrayList20 = new ArrayList();
                arrayList20.add(fc7Var2.k);
                piaVar3.getMessagesStorage().n1(arrayList20, false, true, false, 0, false, fc7Var2.r1 ? 1 : 0, 0L);
                biaVar.p = true;
                piaVar3.L(biaVar, -1);
                piaVar3.getNotificationCenter().k(51, biaVar.m.k);
                break;
            case 26:
                pia piaVar4 = (pia) this.b;
                File file2 = (File) this.c;
                bm.g3(new f4a(piaVar4, piaVar4.z(file2.toString(), null, false), (fc7) this.d, file2, (bia) this.e, (String) this.f, (byte) 4));
                break;
            case 27:
                a();
                break;
            case 28:
                a9b a9bVar = (a9b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.e;
                xg2 xg2Var = (xg2) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    xg2Var.a(Boolean.FALSE, tL_error13.text);
                    break;
                } else {
                    if (tLObject10 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject10;
                        paymentForm.invoice.recurring = true;
                        pk7.u1(a9bVar.a).m4(paymentForm.users, false);
                        pVar2 = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject10 instanceof TLRPC.PaymentReceipt) {
                        pVar2 = new p((TLRPC.PaymentReceipt) tLObject10);
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new eea(xg2Var, (byte) 14);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (bm.w1(R)) {
                                kh0 kh0Var = new kh0();
                                kh0Var.a = true;
                                R.showAsSheet(pVar2, kh0Var);
                                break;
                            } else {
                                R.presentFragment(pVar2);
                                break;
                            }
                        }
                    } else {
                        xg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            default:
                a9b a9bVar2 = (a9b) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.e;
                f05 f05Var = (f05) this.c;
                TLObject tLObject11 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error14 != null) {
                    f05Var.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject11 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject11;
                        paymentForm2.invoice.recurring = true;
                        pk7.u1(a9bVar2.a).m4(paymentForm2.users, false);
                        pVar = new p(paymentForm2, tL_inputInvoiceStars2, null);
                    } else if (tLObject11 instanceof TLRPC.PaymentReceipt) {
                        pVar = new p((TLRPC.PaymentReceipt) tLObject11);
                    }
                    if (pVar != null) {
                        pVar.a1 = new eea(f05Var, (byte) 13);
                        e R2 = LaunchActivity.R();
                        if (R2 != null) {
                            if (bm.w1(R2)) {
                                kh0 kh0Var2 = new kh0();
                                kh0Var2.a = true;
                                R2.showAsSheet(pVar, kh0Var2);
                                break;
                            } else {
                                R2.presentFragment(pVar);
                                break;
                            }
                        }
                    } else {
                        f05Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ht7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ht7(Object obj, TLObject tLObject, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.d = obj2;
        this.f = obj3;
        this.e = tL_error;
    }

    public /* synthetic */ ht7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.e = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.f = tLObject;
    }
}
