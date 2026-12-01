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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class it7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ it7(xw8 xw8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = xw8Var;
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
        cla claVar = (cla) this.f;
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
                        ae4.g(e, z);
                        j2 = j;
                        i = i2;
                        gl.d3(new ge(claVar, arrayList, i, j2, arrayList3, arrayList2));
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
            gl.d3(new ge(claVar, arrayList, i, j2, arrayList3, arrayList2));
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
        mhb mhbVar;
        int i4;
        qh8 qh8Var;
        String str;
        ysb ysbVar;
        byte b = 8;
        long j = 0;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((ot7) this.b).C((ArrayList) this.c, (gl6) this.e, (ArrayList) this.d, (Collection) this.f);
                break;
            case 1:
                u48 u48Var = (u48) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                gg7 gg7Var = (gg7) this.d;
                ap4 ap4Var = (ap4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                j58 j58Var = u48Var.a;
                if (tL_error == null) {
                    j58Var.C1.c(j58Var.F, (String) j58Var.t1.get("email"), null, null, null, null, null, null, null, null, gg7Var, ap4Var);
                    break;
                } else {
                    i = ((e) j58Var).currentAccount;
                    ij.c0(i, tL_error, j58Var, verifyemail, new Object[0]);
                    ap4Var.b0(null, null);
                    break;
                }
            case 2:
                f58 f58Var = (f58) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                f58Var.K = false;
                j58 j58Var2 = f58Var.R;
                if (tL_error2 == null) {
                    j58Var2.d1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) j58Var2).currentAccount;
                    hd c0 = ij.c0(i2, tL_error2, j58Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new b58(f58Var, b2);
                    }
                }
                j58Var2.z1();
                break;
            case 3:
                ((p) this.b).m0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                break;
            case 4:
                xa8 xa8Var = (xa8) this.b;
                sdb sdbVar = (sdb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                web webVar = (web) this.f;
                ca8 ca8Var = xa8Var.S0;
                d73 d73Var = xa8Var.r0;
                if (sdbVar != null) {
                    sdbVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = webVar;
                    ArrayList arrayList = webVar.b;
                    int i5 = webVar.a;
                    ArrayList arrayList2 = webVar.c;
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
                                    i7 = tte.c(i7, 1, tL_inputPrivacyValueDisallowUsers.users.get(i7).user_id, tL_privacyValueDisallowUsers.users);
                                    tL_inputPrivacyValueDisallowUsers = tL_inputPrivacyValueDisallowUsers;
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
                                        i8 = tte.c(i8, 1, tL_inputPrivacyValueAllowUsers.users.get(i8).user_id, tL_privacyValueAllowUsers.users);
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
                    fg7.s1(xa8Var.s2).O1().s0(storyItem.dialogId, storyItem, true);
                    xa8Var.R3 = true;
                    if (i5 == 4) {
                        new p31(ca8Var, d73Var).Q(R.raw.contact_check, 36, ve6.N0("StorySharedToEveryone")).j();
                    } else if (i5 == 1) {
                        new p31(ca8Var, d73Var).Q(R.raw.contact_check, 36, ve6.N0("StorySharedToCloseFriends")).j();
                    } else if (i5 == 2) {
                        if (arrayList2.isEmpty()) {
                            new p31(ca8Var, d73Var).Q(R.raw.contact_check, 36, ve6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new p31(ca8Var, d73Var).Q(R.raw.contact_check, 36, ve6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i5 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        Iterator it = webVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new p31(ca8Var, d73Var).Q(R.raw.contact_check, 36, ve6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    et2.u(null, 2131743526, new p31(ca8Var, d73Var), R.raw.error, 36);
                    z = false;
                }
                xa8Var.c1(z);
                break;
            case 5:
                th3 th3Var = (th3) this.b;
                uh3 uh3Var = (uh3) this.c;
                Long l = (Long) this.d;
                ugb ugbVar = (ugb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (th3Var == null) {
                    th3Var = uh3Var.e(l.longValue());
                }
                ugbVar.Y(pgb.c(th3Var));
                runnable.run();
                break;
            case 6:
                ra8 ra8Var = (ra8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                nhb nhbVar = (nhb) this.e;
                va8 va8Var = (va8) this.f;
                ugb D = ugb.D(activity, ra8Var.x.s2);
                m30 m30Var = ra8Var.x.C2;
                long j2 = (m30Var == null || (mhbVar = (mhb) m30Var.c) == null) ? 0L : mhbVar.currentPosition;
                cdb n = cdb.n(ra8Var.x.E1.f(), ra8Var.x.E1.a);
                xa8 xa8Var2 = ra8Var.x;
                n.e = xa8Var2.r1;
                TL_stories.StoryItem storyItem3 = xa8Var2.E1.a;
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
                cdb g = n.g();
                g.b0 = true;
                xa8 xa8Var3 = ra8Var.x;
                TL_stories.StoryItem storyItem4 = xa8Var3.E1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new lq7((Object) ra8Var, (Object) storyItem4, (Object) storyItem2, (byte) 3);
                if (xa8Var3.A0()) {
                    xa8 xa8Var4 = ra8Var.x;
                    g.J0 = xa8Var4.r1;
                    g.L0 = fg7.n5(xa8Var4.E1.a.media);
                    wab wabVar = nhbVar.O0;
                    if (wabVar instanceof qab) {
                        g.K0 = ((qab) wabVar).E;
                    }
                }
                D.S(pgb.d(nhbVar), g, j2);
                D.R = new ha8(ra8Var, b2);
                D.S = new ia8(ra8Var, va8Var, null == true ? 1 : 0);
                break;
            case 7:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                qh8 qh8Var2 = (qh8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                mh8 mh8Var = photoViewer.f0;
                if (mh8Var != null && photoViewer.h0 != null) {
                    mh8Var.setLayerType(0, null);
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
                    rh8 rh8Var = photoViewer.p4;
                    if (rh8Var != null) {
                        rh8Var.a.v0(true, true);
                    }
                    rh8 rh8Var2 = photoViewer.q4;
                    if (rh8Var2 != null && !rh8Var2.s) {
                        rh8Var2.a.v0(false, true);
                    }
                    if (list != null && (i4 = photoViewer.d2) != 3 && i4 != 1 && ((qh8Var = photoViewer.d) == null || !qh8Var.P())) {
                        photoViewer.W0();
                    }
                    okc okcVar = photoViewer.G2;
                    if (okcVar != null && okcVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (qh8Var2 != null) {
                        qh8Var2.e();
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
                    privacyControlActivity.K0();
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
                        privacyControlActivity.A0();
                    }
                    privacyControlActivity.getNotificationCenter().k(48, new Object[0]);
                    break;
                }
            case 9:
                ds8 ds8Var = (ds8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = ds8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    h31 Q = p31.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, ve6.M0(2131746577, null));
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
                            ysbVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, parentActivity);
                            alertDialog$Builder.a.S = ve6.M0(2131746573, null);
                            alertDialog$Builder.a.U = ve6.M0(2131746574, null);
                            alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        et2.u(null, 2131743526, p31.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                ut8 ut8Var = (ut8) this.f;
                RectF rectF = ProfileActivity.Z6;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ut8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.S = ve6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.U = ve6.a0(null, null, 2131754343, pw2.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(ve6.M0(2131747550, null), new d38(ut8Var, (byte) 19));
                    alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                mv8 mv8Var = (mv8) this.e;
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
                    String format = ve6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = ni0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = ni0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    h31 w = new p31(mv8Var.s1, profileActivity2.A0).w(R.drawable.filled_username, gl.Y3(gl.T2(ve6.a0(null, null, 2131750472, str2, format, e, TextUtils.isEmpty(e2) ? "" : sw6.o("(", e2, ")"))), new is8(profileActivity2, tL_collectibleInfo, b)));
                    xy5 xy5Var = new xy5(profileActivity2, tL_collectibleInfo, (byte) 27);
                    l21 l21Var = w.e;
                    if (l21Var != null) {
                        l21Var.setOnClickListener(xy5Var);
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
                    at4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity3.A0);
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
                profileActivity4.C2(tLObject5, userFull2, tL_birthday2, tL_error8);
                break;
            case 14:
                xw8 xw8Var = (xw8) this.b;
                String str4 = (String) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ArrayList arrayList6 = (ArrayList) this.f;
                e eVar = xw8Var.e;
                if (str4.equals(xw8Var.E)) {
                    if (!xw8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(ve6.M0(2131745196, null));
                        } catch (Exception e3) {
                            ae4.g(e3, true);
                        }
                    }
                    xw8Var.x = true;
                    xw8Var.r = arrayList4;
                    xw8Var.s = arrayList5;
                    xw8Var.n = arrayList6;
                    xw8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            break;
                        } catch (Exception e4) {
                            ae4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 15:
                r59 r59Var = (r59) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                q59 q59Var = (q59) this.e;
                a87 a87Var = (a87) this.f;
                int i12 = r59Var.a;
                fg7.s1(i12).j4(arrayList7, true);
                fg7.s1(i12).c4(arrayList8, true);
                q59Var.e = a87Var;
                if (a87Var != null) {
                    a87Var.l(q59Var.a, q59Var.b);
                }
                r59Var.l();
                nr7.f(i12).k(nr7.F1, new Object[0]);
                break;
            case 16:
                r59 r59Var2 = (r59) this.b;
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
                    ConnectionsManager.getInstance(r59Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    break;
                } else {
                    ae4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 17:
                r59 r59Var3 = (r59) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                r59Var3.e = false;
                int i15 = r59Var3.a;
                fg7.s1(i15).j4(arrayList11, true);
                fg7.s1(i15).c4(arrayList12, true);
                ArrayList arrayList14 = r59Var3.b;
                arrayList14.clear();
                arrayList14.addAll(arrayList13);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    r59Var3.i(null, false);
                }
                nr7.f(i15).k(nr7.F1, new Object[0]);
                break;
            case 18:
                ((h6a) this.b).o((View) this.c, Long.valueOf(((gm) this.d).documentId), (TLRPC.Document) this.e, ((q5a) this.f).w, null);
                break;
            case 19:
                w6a w6aVar = (w6a) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject7;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.e0(password);
                    w6aVar.T0(user3, twoStepVerificationActivity.d0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 20:
                g8a g8aVar = (g8a) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                u79 u79Var = (u79) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(user4);
                u8a u8aVar = g8aVar.b;
                pw2.r(u8aVar.w).i(arrayList15, false);
                new p31(u8aVar, u8aVar.s).Q(R.raw.ic_ban, 36, ve6.a0(null, null, 2131751423, str5)).j();
                u79Var.a(true, u8aVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 21:
                v9a v9aVar = (v9a) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = v9aVar.P1;
                e eVar2 = v9aVar.n1;
                if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                    ni0 h = ni0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    u07 u07Var = new u07((byte) 7, false);
                    u07Var.V(v9aVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(u07Var.u()));
                    break;
                } else if (tL_error11 != null) {
                    ij.c0(i16, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    break;
                }
                break;
            case 22:
                nca ncaVar = (nca) this.b;
                ica icaVar = (ica) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                e9b e9bVar = (e9b) this.f;
                if (((gca) icaVar.d.get(0)).f != null) {
                    icaVar.b();
                } else {
                    ncaVar.F.putAll(hashMap);
                    ncaVar.G.put(str6, icaVar);
                    nca ncaVar2 = icaVar.o;
                    ncaVar2.getNotificationCenter().k(nr7.w1, icaVar.e);
                    icaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList16 = icaVar.d;
                    int size2 = arrayList16.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        ncaVar2.getFileLoader().j0(false, 67108864, ((gca) arrayList16.get(i17)).a, true);
                    }
                    ncaVar.getNotificationCenter().k(nr7.v1, str6);
                    e9bVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    ae4.g(th, true);
                    return;
                }
            case 23:
                nca ncaVar3 = (nca) this.b;
                yba ybaVar = (yba) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                a87 a87Var2 = (a87) this.f;
                ybaVar.l = null;
                ybaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        ybaVar.g = photoSize;
                        ybaVar.h = document2;
                    }
                }
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(a87Var2.k);
                ncaVar3.getMessagesStorage().k1(arrayList17, false, true, false, 0, false, a87Var2.r1 ? 1 : 0, 0L);
                ybaVar.p = true;
                ncaVar3.L(ybaVar, -1);
                ncaVar3.getNotificationCenter().k(49, ybaVar.m.k);
                break;
            case 24:
                nca ncaVar4 = (nca) this.b;
                File file2 = (File) this.c;
                gl.d3(new m6a((Object) ncaVar4, (Object) ncaVar4.z(file2.toString(), null, false), this.d, (Object) file2, this.e, this.f, (byte) 2));
                break;
            case 25:
                i2b i2bVar = (i2b) this.b;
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
                        fg7.s1(i2bVar.a).j4(paymentForm.users, false);
                        pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject9 instanceof TLRPC.PaymentReceipt) {
                        pVar3 = new p((TLRPC.PaymentReceipt) tLObject9);
                    }
                    if (pVar3 != null) {
                        pVar3.a1 = new cla(tf2Var, (byte) 10);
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
                i2b i2bVar2 = (i2b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                xx4 xx4Var = (xx4) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    xx4Var.a(Boolean.FALSE, tL_error13.text);
                    break;
                } else {
                    if (tLObject10 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                        paymentForm2.invoice.recurring = true;
                        fg7.s1(i2bVar2.a).j4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                    } else if (tLObject10 instanceof TLRPC.PaymentReceipt) {
                        pVar2 = new p((TLRPC.PaymentReceipt) tLObject10);
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new cla(xx4Var, (byte) 9);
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
                        xx4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 27:
                i2b i2bVar3 = (i2b) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                String str7 = (String) this.d;
                TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) this.e;
                lhc lhcVar = (lhc) this.f;
                zArr2[0] = true;
                i2bVar3.Z(str7, chatInvite, new z45(lhcVar, (byte) 1));
                break;
            case 28:
                a();
                break;
            default:
                i2b i2bVar4 = (i2b) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.c;
                lhc lhcVar2 = (lhc) this.d;
                TLObject tLObject11 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error14 != null) {
                    lhcVar2.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject11 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject11;
                        paymentForm3.invoice.recurring = true;
                        fg7.s1(i2bVar4.a).j4(paymentForm3.users, false);
                        pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                    } else if (tLObject11 instanceof TLRPC.PaymentReceipt) {
                        pVar = new p((TLRPC.PaymentReceipt) tLObject11);
                    }
                    if (pVar != null) {
                        pVar.a1 = new cla(lhcVar2, b);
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
                        lhcVar2.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ it7(ot7 ot7Var, ArrayList arrayList, gl6 gl6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = ot7Var;
        this.c = arrayList;
        this.e = gl6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public /* synthetic */ it7(r59 r59Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = r59Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public /* synthetic */ it7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
