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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jt7(yw8 yw8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = yw8Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:8|9|(1:18)(5:11|12|(1:14)|15|16)|17)|5|6) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b1, code lost:
    
        r3 = r11;
        r6 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b3, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        long j;
        long j2;
        int i;
        vi7 vi7Var = (vi7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        ioa ioaVar = (ioa) this.f;
        int i2 = 0;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = vi7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
                int i3 = 0;
                long j3 = 0;
                while (sQLiteCursor.next()) {
                    try {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            TL_stars.StarGift TLdeserialize = TL_stars.StarGift.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                arrayList.add(TLdeserialize);
                            }
                            byteBufferValue.reuse();
                            i3 = (int) sQLiteCursor.longValue(1);
                            j3 = sQLiteCursor.longValue(2);
                        }
                    } catch (Exception e) {
                        e = e;
                        boolean z = true;
                        i2 = i3;
                        j = j3;
                        zd4.g(e, z);
                        j2 = j;
                        i = i2;
                        gl.d3(new ge(ioaVar, arrayList, i, j2, arrayList3, arrayList2));
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    TLRPC.Peer peer = ((TL_stars.StarGift) obj).released_by;
                    if (peer != null) {
                        long n = bh3.n(peer);
                        if (n > 0) {
                            arrayList4.add(Long.valueOf(n));
                        } else if (n < 0) {
                            arrayList5.add(Long.valueOf(-n));
                        }
                    }
                }
                if (!arrayList5.isEmpty()) {
                    vi7Var.R(TextUtils.join(",", arrayList5), arrayList2);
                }
                if (!arrayList4.isEmpty()) {
                    vi7Var.m0(arrayList4, arrayList3, false);
                }
                sQLiteCursor.dispose();
                i = i3;
                j2 = j3;
            } catch (Exception e2) {
                e = e2;
                j = 0;
            }
            gl.d3(new ge(ioaVar, arrayList, i, j2, arrayList3, arrayList2));
        } finally {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        boolean z;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        nhb nhbVar;
        int i4;
        rh8 rh8Var;
        String str;
        atb atbVar;
        byte b = 9;
        byte b2 = 8;
        byte b3 = 7;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                ((pt7) this.b).C((ArrayList) this.c, (fl6) this.e, (ArrayList) this.d, (Collection) this.f);
                break;
            case 1:
                v48 v48Var = (v48) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ja7 ja7Var = (ja7) this.d;
                zo4 zo4Var = (zo4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                l58 l58Var = v48Var.a;
                if (tL_error == null) {
                    l58Var.C1.c(l58Var.F, (String) l58Var.t1.get("email"), null, null, null, null, null, null, null, null, ja7Var, zo4Var);
                    break;
                } else {
                    i = ((e) l58Var).currentAccount;
                    ij.c0(i, tL_error, l58Var, verifyemail, new Object[0]);
                    zo4Var.b0(null, null);
                    break;
                }
            case 2:
                h58 h58Var = (h58) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                h58Var.K = false;
                l58 l58Var2 = h58Var.R;
                if (tL_error2 == null) {
                    l58Var2.e1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) l58Var2).currentAccount;
                    hd c0 = ij.c0(i2, tL_error2, l58Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new c58(h58Var, b4);
                    }
                }
                l58Var2.A1();
                break;
            case 3:
                ((p) this.b).n0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                break;
            case 4:
                ya8 ya8Var = (ya8) this.b;
                pdb pdbVar = (pdb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                xeb xebVar = (xeb) this.f;
                da8 da8Var = ya8Var.S0;
                d73 d73Var = ya8Var.r0;
                if (pdbVar != null) {
                    pdbVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = xebVar;
                    ArrayList arrayList = xebVar.b;
                    int i5 = xebVar.a;
                    ArrayList arrayList2 = xebVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList3 = new ArrayList<>();
                    int i6 = 0;
                    while (i6 < arrayList.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList.get(i6);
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
                                int i7 = 0;
                                while (i7 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i7 = ute.c(i7, 1, tL_inputPrivacyValueDisallowUsers.users.get(i7).user_id, tL_privacyValueDisallowUsers.users);
                                    i6 = i6;
                                }
                                i3 = i6;
                                arrayList3.add(tL_privacyValueDisallowUsers);
                            } else {
                                i3 = i6;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    int i8 = 0;
                                    for (TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule; i8 < tL_inputPrivacyValueAllowUsers.users.size(); tL_inputPrivacyValueAllowUsers = tL_inputPrivacyValueAllowUsers) {
                                        i8 = ute.c(i8, 1, tL_inputPrivacyValueAllowUsers.users.get(i8).user_id, tL_privacyValueAllowUsers.users);
                                    }
                                    arrayList3.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i6 = i3 + 1;
                        }
                        i3 = i6;
                        i6 = i3 + 1;
                    }
                    storyItem.privacy = arrayList3;
                    storyItem.close_friends = i5 == 1;
                    storyItem.contacts = i5 == 2;
                    storyItem.selected_contacts = i5 == 3;
                    fg7.s1(ya8Var.s2).O1().s0(storyItem.dialogId, storyItem, true);
                    ya8Var.R3 = true;
                    if (i5 == 4) {
                        new p31(da8Var, d73Var).Q(R.raw.contact_check, 36, ue6.N0("StorySharedToEveryone")).j();
                    } else if (i5 == 1) {
                        new p31(da8Var, d73Var).Q(R.raw.contact_check, 36, ue6.N0("StorySharedToCloseFriends")).j();
                    } else if (i5 == 2) {
                        if (arrayList2.isEmpty()) {
                            new p31(da8Var, d73Var).Q(R.raw.contact_check, 36, ue6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new p31(da8Var, d73Var).Q(R.raw.contact_check, 36, ue6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i5 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        Iterator it = xebVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new p31(da8Var, d73Var).Q(R.raw.contact_check, 36, ue6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    et2.u(null, 2131743524, new p31(da8Var, d73Var), R.raw.error, 36);
                    z = false;
                }
                ya8Var.c1(z);
                break;
            case 5:
                th3 th3Var = (th3) this.b;
                nj3 nj3Var = (nj3) this.c;
                Long l = (Long) this.d;
                vgb vgbVar = (vgb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (th3Var == null) {
                    th3Var = nj3Var.e(l.longValue());
                }
                vgbVar.Y(qgb.c(th3Var));
                runnable.run();
                break;
            case 6:
                long j = 0;
                sa8 sa8Var = (sa8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ohb ohbVar = (ohb) this.e;
                wa8 wa8Var = (wa8) this.f;
                vgb D = vgb.D(activity, sa8Var.x.s2);
                m30 m30Var = sa8Var.x.C2;
                long j2 = (m30Var == null || (nhbVar = (nhb) m30Var.c) == null) ? 0L : nhbVar.currentPosition;
                ddb n = ddb.n(sa8Var.x.E1.f(), sa8Var.x.E1.a);
                ya8 ya8Var2 = sa8Var.x;
                n.e = ya8Var2.r1;
                TL_stories.StoryItem storyItem3 = ya8Var2.E1.a;
                if (storyItem3 != null && (messageMedia = storyItem3.media) != null && (document = messageMedia.document) != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < document.attributes.size()) {
                            if (document.attributes.get(i9) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i9);
                            } else {
                                i9++;
                            }
                        }
                    }
                    if (tL_documentAttributeVideo != null) {
                        j = (long) (tL_documentAttributeVideo.video_start_ts * 1000.0d);
                    }
                }
                n.e0 = j;
                ddb g = n.g();
                g.b0 = true;
                ya8 ya8Var3 = sa8Var.x;
                TL_stories.StoryItem storyItem4 = ya8Var3.E1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new mq7((Object) sa8Var, (Object) storyItem4, (Object) storyItem2, (byte) 3);
                if (ya8Var3.A0()) {
                    ya8 ya8Var4 = sa8Var.x;
                    g.J0 = ya8Var4.r1;
                    g.L0 = fg7.n5(ya8Var4.E1.a.media);
                    xab xabVar = ohbVar.O0;
                    if (xabVar instanceof rab) {
                        g.K0 = ((rab) xabVar).E;
                    }
                }
                D.S(qgb.d(ohbVar), g, j2);
                D.R = new ia8(sa8Var, b4);
                D.S = new ja8(sa8Var, wa8Var, null == true ? 1 : 0);
                break;
            case 7:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                rh8 rh8Var2 = (rh8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                nh8 nh8Var = photoViewer.f0;
                if (nh8Var != null && photoViewer.h0 != null) {
                    nh8Var.setLayerType(0, null);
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
                    sh8 sh8Var = photoViewer.p4;
                    if (sh8Var != null) {
                        sh8Var.a.v0(true, true);
                    }
                    sh8 sh8Var2 = photoViewer.q4;
                    if (sh8Var2 != null && !sh8Var2.s) {
                        sh8Var2.a.v0(false, true);
                    }
                    if (list != null && (i4 = photoViewer.d2) != 3 && i4 != 1 && ((rh8Var = photoViewer.d) == null || !rh8Var.P())) {
                        photoViewer.W0();
                    }
                    rkc rkcVar = photoViewer.G2;
                    if (rkcVar != null && rkcVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (rh8Var2 != null) {
                        rh8Var2.e();
                        break;
                    }
                }
                break;
            case 8:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean[] zArr = (boolean[]) this.d;
                TLRPC.GlobalPrivacySettings globalPrivacySettings = (TLRPC.GlobalPrivacySettings) this.e;
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = (TL_account.setGlobalPrivacySettings) this.f;
                if (tL_error4 != null) {
                    privacyControlActivity.L0();
                    break;
                } else {
                    zArr[1] = true;
                    if (globalPrivacySettings != null) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = setglobalprivacysettings.settings;
                        globalPrivacySettings.new_noncontact_peers_require_premium = globalPrivacySettings2.new_noncontact_peers_require_premium;
                        int i10 = globalPrivacySettings2.flags;
                        globalPrivacySettings.flags = i10;
                        globalPrivacySettings.disallowed_stargifts = globalPrivacySettings2.disallowed_stargifts;
                        long j3 = globalPrivacySettings2.noncontact_peers_paid_stars;
                        if (j3 > 0) {
                            globalPrivacySettings.flags = i10 | 32;
                            globalPrivacySettings.noncontact_peers_paid_stars = j3;
                        } else {
                            globalPrivacySettings.flags = i10 & (-33);
                            globalPrivacySettings.noncontact_peers_paid_stars = 0L;
                        }
                    }
                    if (zArr[0]) {
                        privacyControlActivity.B0();
                    }
                    privacyControlActivity.getNotificationCenter().k(48, new Object[0]);
                    break;
                }
            case 9:
                fs8 fs8Var = (fs8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = fs8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    h31 Q = p31.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, ue6.M0(2131746575, null));
                    Q.j = 5000;
                    Q.j();
                    break;
                } else {
                    if (userFull != null) {
                        int i11 = userFull.flags2;
                        if (tL_birthday == null) {
                            userFull.flags2 = i11 & (-33);
                        } else {
                            userFull.flags2 = i11 | 32;
                        }
                        userFull.birthday = tL_birthday;
                        privacyControlActivity2.getMessagesStorage().l2(userFull, false);
                    }
                    if (tL_error5 != null && (str = tL_error5.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        if (privacyControlActivity2.getParentActivity() != null) {
                            Activity parentActivity = privacyControlActivity2.getParentActivity();
                            atbVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, parentActivity);
                            alertDialog$Builder.a.S = ue6.M0(2131746571, null);
                            alertDialog$Builder.a.U = ue6.M0(2131746572, null);
                            alertDialog$Builder.j(ue6.M0(2131747548, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        et2.u(null, 2131743524, p31.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                vt8 vt8Var = (vt8) this.f;
                RectF rectF = ProfileActivity.Z6;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    vt8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.S = ue6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.U = ue6.a0(null, null, 2131754343, pw2.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(ue6.M0(2131747548, null), new s38(vt8Var, (byte) 18));
                    alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                nv8 nv8Var = (nv8) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.Z6;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject3;
                    if (profileActivity2.e1 != 0) {
                        profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.e1));
                    } else {
                        profileActivity2.getMessagesController().M0(Long.valueOf(profileActivity2.f1));
                    }
                    String str2 = "@" + tL_username.username;
                    String format = ue6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = ni0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = ni0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    h31 w = new p31(nv8Var.s1, profileActivity2.A0).w(R.drawable.filled_username, gl.Y3(gl.T2(ue6.a0(null, null, 2131750472, str2, format, e, TextUtils.isEmpty(e2) ? "" : rw6.o("(", e2, ")"))), new yr8(profileActivity2, tL_collectibleInfo, b)));
                    wy5 wy5Var = new wy5(profileActivity2, tL_collectibleInfo, (byte) 27);
                    l21 l21Var = w.e;
                    if (l21Var != null) {
                        l21Var.setOnClickListener(wy5Var);
                    }
                    w.k(false);
                    break;
                } else {
                    p31.e0(tL_error6);
                    break;
                }
            case 12:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                String str3 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.Z6;
                if (tLObject4 instanceof TL_fragment.TL_collectibleInfo) {
                    zs4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity3.A0);
                    break;
                } else {
                    p31.e0(tL_error7);
                    break;
                }
            case 13:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity4.D2(tLObject5, userFull2, tL_birthday2, tL_error8);
                break;
            case 14:
                yw8 yw8Var = (yw8) this.b;
                String str4 = (String) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ArrayList arrayList6 = (ArrayList) this.f;
                e eVar = yw8Var.e;
                if (str4.equals(yw8Var.E)) {
                    if (!yw8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(ue6.M0(2131745194, null));
                        } catch (Exception e3) {
                            zd4.g(e3, true);
                        }
                    }
                    yw8Var.x = true;
                    yw8Var.r = arrayList4;
                    yw8Var.s = arrayList5;
                    yw8Var.n = arrayList6;
                    yw8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            break;
                        } catch (Exception e4) {
                            zd4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 15:
                t59 t59Var = (t59) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                s59 s59Var = (s59) this.e;
                z77 z77Var = (z77) this.f;
                int i12 = t59Var.a;
                fg7.s1(i12).j4(arrayList7, true);
                fg7.s1(i12).c4(arrayList8, true);
                s59Var.e = z77Var;
                if (z77Var != null) {
                    z77Var.l(s59Var.a, s59Var.b);
                }
                t59Var.l();
                or7.f(i12).k(or7.F1, new Object[0]);
                break;
            case 16:
                t59 t59Var2 = (t59) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                ArrayList<Integer> arrayList9 = (ArrayList) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList10 = ((TLRPC.TL_messages_messages) tLObject6).messages;
                    arrayList9.clear();
                    int size = arrayList10.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLRPC.Message message = arrayList10.get(i13);
                        i13++;
                        arrayList9.add(Integer.valueOf(message.id));
                    }
                    tL_messages_sendQuickReplyMessages.id = arrayList9;
                    for (int i14 = 0; i14 < arrayList9.size(); i14++) {
                        tL_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(t59Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    break;
                } else {
                    zd4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 17:
                t59 t59Var3 = (t59) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                t59Var3.e = false;
                int i15 = t59Var3.a;
                fg7.s1(i15).j4(arrayList11, true);
                fg7.s1(i15).c4(arrayList12, true);
                ArrayList arrayList14 = t59Var3.b;
                arrayList14.clear();
                arrayList14.addAll(arrayList13);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    t59Var3.i(null, false);
                }
                or7.f(i15).k(or7.F1, new Object[0]);
                break;
            case 18:
                ((i6a) this.b).o((View) this.c, Long.valueOf(((gm) this.d).documentId), (TLRPC.Document) this.e, ((r5a) this.f).w, null);
                break;
            case 19:
                x6a x6aVar = (x6a) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject7;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    x6aVar.T0(user3, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 20:
                h8a h8aVar = (h8a) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                v79 v79Var = (v79) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(user4);
                v8a v8aVar = h8aVar.b;
                pw2.r(v8aVar.w).i(arrayList15, false);
                new p31(v8aVar, v8aVar.s).Q(R.raw.ic_ban, 36, ue6.a0(null, null, 2131751423, str5)).j();
                v79Var.a(true, v8aVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 21:
                w9a w9aVar = (w9a) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = w9aVar.P1;
                e eVar2 = w9aVar.n1;
                if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                    ni0 h = ni0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    t07 t07Var = new t07((byte) 7, false);
                    t07Var.V(w9aVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(t07Var.u()));
                    break;
                } else if (tL_error11 != null) {
                    ij.c0(i16, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    break;
                }
                break;
            case 22:
                oca ocaVar = (oca) this.b;
                jca jcaVar = (jca) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                f9b f9bVar = (f9b) this.f;
                if (((hca) jcaVar.d.get(0)).f != null) {
                    jcaVar.b();
                } else {
                    ocaVar.F.putAll(hashMap);
                    ocaVar.G.put(str6, jcaVar);
                    oca ocaVar2 = jcaVar.o;
                    ocaVar2.getNotificationCenter().k(or7.w1, jcaVar.e);
                    jcaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList16 = jcaVar.d;
                    int size2 = arrayList16.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        ocaVar2.getFileLoader().j0(false, 67108864, ((hca) arrayList16.get(i17)).a, true);
                    }
                    ocaVar.getNotificationCenter().k(or7.v1, str6);
                    f9bVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
            case 23:
                oca ocaVar3 = (oca) this.b;
                aca acaVar = (aca) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                z77 z77Var2 = (z77) this.f;
                acaVar.l = null;
                acaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        acaVar.g = photoSize;
                        acaVar.h = document2;
                    }
                }
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(z77Var2.k);
                ocaVar3.getMessagesStorage().k1(arrayList17, false, true, false, 0, false, z77Var2.r1 ? 1 : 0, 0L);
                acaVar.p = true;
                ocaVar3.L(acaVar, -1);
                ocaVar3.getNotificationCenter().k(49, acaVar.m.k);
                break;
            case 24:
                oca ocaVar4 = (oca) this.b;
                File file2 = (File) this.c;
                gl.d3(new n6a((Object) ocaVar4, (Object) ocaVar4.z(file2.toString(), null, false), this.d, (Object) file2, this.e, this.f, (byte) 2));
                break;
            case 25:
                j2b j2bVar = (j2b) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                tf2 tf2Var = (tf2) this.d;
                TLObject tLObject9 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    tf2Var.a(Boolean.FALSE, tL_error12.text);
                    break;
                } else {
                    if (tLObject9 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject9;
                        paymentForm.invoice.recurring = true;
                        fg7.s1(j2bVar.a).j4(paymentForm.users, false);
                        pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject9 instanceof TLRPC.PaymentReceipt) {
                        pVar3 = new p((TLRPC.PaymentReceipt) tLObject9);
                    }
                    if (pVar3 != null) {
                        pVar3.a1 = new ioa(tf2Var, b);
                        e Q2 = LaunchActivity.Q();
                        if (Q2 != null) {
                            if (gl.t1(Q2)) {
                                lg0 lg0Var = new lg0();
                                lg0Var.a = true;
                                Q2.showAsSheet(pVar3, lg0Var);
                                break;
                            } else {
                                Q2.presentFragment(pVar3);
                                break;
                            }
                        }
                    } else {
                        tf2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 26:
                j2b j2bVar2 = (j2b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                wx4 wx4Var = (wx4) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    wx4Var.a(Boolean.FALSE, tL_error13.text);
                    break;
                } else {
                    if (tLObject10 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                        paymentForm2.invoice.recurring = true;
                        fg7.s1(j2bVar2.a).j4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                    } else if (tLObject10 instanceof TLRPC.PaymentReceipt) {
                        pVar2 = new p((TLRPC.PaymentReceipt) tLObject10);
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new ioa(wx4Var, b2);
                        e Q3 = LaunchActivity.Q();
                        if (Q3 != null) {
                            if (gl.t1(Q3)) {
                                lg0 lg0Var2 = new lg0();
                                lg0Var2.a = true;
                                Q3.showAsSheet(pVar2, lg0Var2);
                                break;
                            } else {
                                Q3.presentFragment(pVar2);
                                break;
                            }
                        }
                    } else {
                        wx4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 27:
                j2b j2bVar3 = (j2b) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                String str7 = (String) this.d;
                TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) this.e;
                ohc ohcVar = (ohc) this.f;
                zArr2[0] = true;
                j2bVar3.Z(str7, chatInvite, new y45(ohcVar, (byte) 1));
                break;
            case 28:
                a();
                break;
            default:
                j2b j2bVar4 = (j2b) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.c;
                ohc ohcVar2 = (ohc) this.d;
                TLObject tLObject11 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error14 != null) {
                    ohcVar2.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject11 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject11;
                        paymentForm3.invoice.recurring = true;
                        fg7.s1(j2bVar4.a).j4(paymentForm3.users, false);
                        pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                    } else if (tLObject11 instanceof TLRPC.PaymentReceipt) {
                        pVar = new p((TLRPC.PaymentReceipt) tLObject11);
                    }
                    if (pVar != null) {
                        pVar.a1 = new ioa(ohcVar2, b3);
                        e Q4 = LaunchActivity.Q();
                        if (Q4 != null) {
                            if (gl.t1(Q4)) {
                                lg0 lg0Var3 = new lg0();
                                lg0Var3.a = true;
                                Q4.showAsSheet(pVar, lg0Var3);
                                break;
                            } else {
                                Q4.presentFragment(pVar);
                                break;
                            }
                        }
                    } else {
                        ohcVar2.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jt7(pt7 pt7Var, ArrayList arrayList, fl6 fl6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = pt7Var;
        this.c = arrayList;
        this.e = fl6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public /* synthetic */ jt7(t59 t59Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = t59Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public /* synthetic */ jt7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
