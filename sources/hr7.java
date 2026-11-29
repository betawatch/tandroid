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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hr7(uu8 uu8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = uu8Var;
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
        nh7 nh7Var = (nh7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        eha ehaVar = (eha) this.f;
        int i2 = 0;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = nh7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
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
                        fd4.g(e, z);
                        j2 = j;
                        i = i2;
                        hm.c3(new hf(ehaVar, arrayList, i, j2, arrayList3, arrayList2));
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
                        long n = fh3.n(peer);
                        if (n > 0) {
                            arrayList4.add(Long.valueOf(n));
                        } else if (n < 0) {
                            arrayList5.add(Long.valueOf(-n));
                        }
                    }
                }
                if (!arrayList5.isEmpty()) {
                    nh7Var.R(TextUtils.join(",", arrayList5), arrayList2);
                }
                if (!arrayList4.isEmpty()) {
                    nh7Var.m0(arrayList4, arrayList3, false);
                }
                sQLiteCursor.dispose();
                i = i3;
                j2 = j3;
            } catch (Exception e2) {
                e = e2;
                j = 0;
            }
            hm.c3(new hf(ehaVar, arrayList, i, j2, arrayList3, arrayList2));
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
        ArrayList arrayList;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        kfb kfbVar;
        int i3;
        of8 of8Var;
        String str;
        wqb wqbVar;
        long j = 0;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        byte b = 1;
        switch (this.a) {
            case 0:
                ((nr7) this.b).C((ArrayList) this.c, (zj6) this.e, (ArrayList) this.d, (Collection) this.f);
                break;
            case 1:
                u28 u28Var = (u28) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                c97 c97Var = (c97) this.d;
                do4 do4Var = (do4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                j38 j38Var = u28Var.a;
                if (tL_error == null) {
                    j38Var.C1.c(j38Var.F, (String) j38Var.t1.get("email"), null, null, null, null, null, null, null, null, c97Var, do4Var);
                    break;
                } else {
                    i = ((e) j38Var).currentAccount;
                    jk.c0(i, tL_error, j38Var, verifyemail, new Object[0]);
                    do4Var.b0(null, null);
                    break;
                }
            case 2:
                f38 f38Var = (f38) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                f38Var.K = false;
                j38 j38Var2 = f38Var.R;
                if (tL_error2 == null) {
                    j38Var2.e1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) j38Var2).currentAccount;
                    ie c0 = jk.c0(i2, tL_error2, j38Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new b38(f38Var, b);
                    }
                }
                j38Var2.A1();
                break;
            case 3:
                ((p) this.b).n0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                break;
            case 4:
                x88 x88Var = (x88) this.b;
                wbb wbbVar = (wbb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                ucb ucbVar = (ucb) this.f;
                c88 c88Var = x88Var.S0;
                f73 f73Var = x88Var.r0;
                if (wbbVar != null) {
                    wbbVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = ucbVar;
                    ArrayList arrayList2 = ucbVar.b;
                    int i4 = ucbVar.a;
                    ArrayList arrayList3 = ucbVar.c;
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
                                    i6 = m2f.c(i6, 1, tL_inputPrivacyValueDisallowUsers.users.get(i6).user_id, tL_privacyValueDisallowUsers.users);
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
                                    for (int i7 = 0; i7 < tL_inputPrivacyValueAllowUsers.users.size(); i7 = m2f.c(i7, 1, tL_inputPrivacyValueAllowUsers.users.get(i7).user_id, tL_privacyValueAllowUsers.users)) {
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
                    ye7.t1(x88Var.s2).P1().s0(storyItem.dialogId, storyItem, true);
                    x88Var.R3 = true;
                    if (i4 == 4) {
                        new d41(c88Var, f73Var).Q(R.raw.contact_check, 36, nd6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new d41(c88Var, f73Var).Q(R.raw.contact_check, 36, nd6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList5.isEmpty()) {
                            new d41(c88Var, f73Var).Q(R.raw.contact_check, 36, nd6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new d41(c88Var, f73Var).Q(R.raw.contact_check, 36, nd6.G(arrayList5.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList5);
                        Iterator it = ucbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new d41(c88Var, f73Var).Q(R.raw.contact_check, 36, nd6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    ht2.v(null, 2131743502, new d41(c88Var, f73Var), R.raw.error, 36);
                    z = false;
                }
                x88Var.c1(z);
                break;
            case 5:
                xh3 xh3Var = (xh3) this.b;
                yh3 yh3Var = (yh3) this.c;
                Long l = (Long) this.d;
                seb sebVar = (seb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (xh3Var == null) {
                    xh3Var = yh3Var.e(l.longValue());
                }
                sebVar.Y(neb.c(xh3Var));
                runnable.run();
                break;
            case 6:
                r88 r88Var = (r88) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                lfb lfbVar = (lfb) this.e;
                v88 v88Var = (v88) this.f;
                seb D = seb.D(activity, r88Var.x.s2);
                c40 c40Var = r88Var.x.C2;
                long j2 = (c40Var == null || (kfbVar = (kfb) c40Var.c) == null) ? 0L : kfbVar.currentPosition;
                zab n = zab.n(r88Var.x.E1.f(), r88Var.x.E1.a);
                x88 x88Var2 = r88Var.x;
                n.e = x88Var2.r1;
                TL_stories.StoryItem storyItem3 = x88Var2.E1.a;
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
                zab g = n.g();
                g.b0 = true;
                x88 x88Var3 = r88Var.x;
                TL_stories.StoryItem storyItem4 = x88Var3.E1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new e88(r88Var, storyItem4, storyItem2, b);
                if (x88Var3.A0()) {
                    x88 x88Var4 = r88Var.x;
                    g.J0 = x88Var4.r1;
                    g.L0 = ye7.o5(x88Var4.E1.a.media);
                    s8b s8bVar = lfbVar.O0;
                    if (s8bVar instanceof m8b) {
                        g.K0 = ((m8b) s8bVar).E;
                    }
                }
                D.S(neb.d(lfbVar), g, j2);
                D.R = new i88(r88Var, b);
                D.S = new j88(r88Var, v88Var, null == true ? 1 : 0);
                break;
            case 7:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                of8 of8Var2 = (of8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                kf8 kf8Var = photoViewer.f0;
                if (kf8Var != null && photoViewer.h0 != null) {
                    kf8Var.setLayerType(0, null);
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
                    pf8 pf8Var = photoViewer.p4;
                    if (pf8Var != null) {
                        pf8Var.a.v0(true, true);
                    }
                    pf8 pf8Var2 = photoViewer.q4;
                    if (pf8Var2 != null && !pf8Var2.s) {
                        pf8Var2.a.v0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.d2) != 3 && i3 != 1 && ((of8Var = photoViewer.d) == null || !of8Var.P())) {
                        photoViewer.W0();
                    }
                    mic micVar = photoViewer.G2;
                    if (micVar != null && micVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (of8Var2 != null) {
                        of8Var2.e();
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
                        privacyControlActivity.B0();
                    }
                    privacyControlActivity.getNotificationCenter().k(48, new Object[0]);
                    break;
                }
            case 9:
                zp8 zp8Var = (zp8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = zp8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    v31 Q = d41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, nd6.M0(2131746553, null));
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
                        privacyControlActivity2.getMessagesStorage().l2(userFull, false);
                    }
                    if (tL_error5 != null && (str = tL_error5.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        if (privacyControlActivity2.getParentActivity() != null) {
                            Activity parentActivity = privacyControlActivity2.getParentActivity();
                            wqbVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, parentActivity);
                            alertDialog$Builder.a.S = nd6.M0(2131746549, null);
                            alertDialog$Builder.a.U = nd6.M0(2131746550, null);
                            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        ht2.v(null, 2131743502, d41.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                rr8 rr8Var = (rr8) this.f;
                RectF rectF = ProfileActivity.e7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    rr8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.S = nd6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.U = nd6.a0(null, null, 2131754343, rw2.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(nd6.M0(2131747526, null), new ez7(rr8Var, (byte) 21));
                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                jt8 jt8Var = (jt8) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.e7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject3;
                    if (profileActivity2.e1 != 0) {
                        profileActivity2.getMessagesController().Y1(Long.valueOf(profileActivity2.e1));
                    } else {
                        profileActivity2.getMessagesController().N0(Long.valueOf(profileActivity2.f1));
                    }
                    String str2 = "@" + tL_username.username;
                    String format = nd6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = dj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = dj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    v31 w = new d41(jt8Var.w1, profileActivity2.A0).w(R.drawable.filled_username, hm.X3(hm.S2(nd6.a0(null, null, 2131750448, str2, format, e, TextUtils.isEmpty(e2) ? "" : te4.y("(", e2, ")"))), new lr8(profileActivity2, tL_collectibleInfo, (byte) 5)));
                    qx5 qx5Var = new qx5(profileActivity2, tL_collectibleInfo, (byte) 26);
                    z21 z21Var = w.e;
                    if (z21Var != null) {
                        z21Var.setOnClickListener(qx5Var);
                    }
                    w.k(false);
                    break;
                } else {
                    d41.e0(tL_error6);
                    break;
                }
            case 12:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                String str3 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.e7;
                if (tLObject4 instanceof TL_fragment.TL_collectibleInfo) {
                    ds4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity3.A0);
                    break;
                } else {
                    d41.e0(tL_error7);
                    break;
                }
            case 13:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF4 = ProfileActivity.e7;
                profileActivity4.F2(tLObject5, userFull2, tL_birthday2, tL_error8);
                break;
            case 14:
                uu8 uu8Var = (uu8) this.b;
                String str4 = (String) this.e;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.f;
                e eVar = uu8Var.e;
                if (str4.equals(uu8Var.E)) {
                    if (!uu8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(nd6.M0(2131745172, null));
                        } catch (Exception e3) {
                            fd4.g(e3, true);
                        }
                    }
                    uu8Var.x = true;
                    uu8Var.r = arrayList6;
                    uu8Var.s = arrayList7;
                    uu8Var.n = arrayList8;
                    uu8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            break;
                        } catch (Exception e4) {
                            fd4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 15:
                q39 q39Var = (q39) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                p39 p39Var = (p39) this.e;
                s67 s67Var = (s67) this.f;
                int i11 = q39Var.a;
                ye7.t1(i11).k4(arrayList9, true);
                ye7.t1(i11).d4(arrayList10, true);
                p39Var.e = s67Var;
                if (s67Var != null) {
                    s67Var.l(p39Var.a, p39Var.b);
                }
                q39Var.l();
                op7.f(i11).k(op7.F1, new Object[0]);
                break;
            case 16:
                q39 q39Var2 = (q39) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                ArrayList<Integer> arrayList11 = (ArrayList) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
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
                    tL_messages_sendQuickReplyMessages.id = arrayList11;
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        tL_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(q39Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    break;
                } else {
                    fd4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 17:
                q39 q39Var3 = (q39) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                q39Var3.e = false;
                int i14 = q39Var3.a;
                ye7.t1(i14).k4(arrayList13, true);
                ye7.t1(i14).d4(arrayList14, true);
                ArrayList arrayList16 = q39Var3.b;
                arrayList16.clear();
                arrayList16.addAll(arrayList15);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    q39Var3.i(null, false);
                }
                op7.f(i14).k(op7.F1, new Object[0]);
                break;
            case 18:
                ((g4a) this.b).o((View) this.c, Long.valueOf(((hn) this.d).documentId), (TLRPC.Document) this.e, ((p3a) this.f).w, null);
                break;
            case 19:
                u4a u4aVar = (u4a) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject7;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    u4aVar.Z0(user3, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 20:
                d6a d6aVar = (d6a) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                t59 t59Var = (t59) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(user4);
                r6a r6aVar = d6aVar.b;
                rw2.r(r6aVar.w).i(arrayList17, false);
                new d41(r6aVar, r6aVar.s).Q(R.raw.ic_ban, 36, nd6.a0(null, null, 2131751399, str5)).j();
                t59Var.a(true, r6aVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 21:
                s7a s7aVar = (s7a) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i15 = s7aVar.T1;
                e eVar2 = s7aVar.r1;
                if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                    dj0 h = dj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i15);
                    si2 si2Var = new si2((byte) 9, false);
                    si2Var.T(s7aVar.Z1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(si2Var.u()));
                    break;
                } else if (tL_error11 != null) {
                    jk.c0(i15, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    break;
                }
                break;
            case 22:
                jaa jaaVar = (jaa) this.b;
                eaa eaaVar = (eaa) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                a7b a7bVar = (a7b) this.f;
                if (((caa) eaaVar.d.get(0)).f != null) {
                    eaaVar.b();
                } else {
                    jaaVar.F.putAll(hashMap);
                    jaaVar.G.put(str6, eaaVar);
                    jaa jaaVar2 = eaaVar.o;
                    jaaVar2.getNotificationCenter().k(op7.w1, eaaVar.e);
                    eaaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList18 = eaaVar.d;
                    int size2 = arrayList18.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        jaaVar2.getFileLoader().h0(false, 67108864, ((caa) arrayList18.get(i16)).a, true);
                    }
                    jaaVar.getNotificationCenter().k(op7.v1, str6);
                    a7bVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
            case 23:
                jaa jaaVar3 = (jaa) this.b;
                v9a v9aVar = (v9a) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                s67 s67Var2 = (s67) this.f;
                v9aVar.l = null;
                v9aVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        v9aVar.g = photoSize;
                        v9aVar.h = document2;
                    }
                }
                ArrayList arrayList19 = new ArrayList();
                arrayList19.add(s67Var2.k);
                jaaVar3.getMessagesStorage().k1(arrayList19, false, true, false, 0, false, s67Var2.r1 ? 1 : 0, 0L);
                v9aVar.p = true;
                jaaVar3.L(v9aVar, -1);
                jaaVar3.getNotificationCenter().k(49, v9aVar.m.k);
                break;
            case 24:
                jaa jaaVar4 = (jaa) this.b;
                File file2 = (File) this.c;
                hm.c3(new cb7(jaaVar4, jaaVar4.z(file2.toString(), null, false), (s67) this.d, file2, (v9a) this.e, (String) this.f));
                break;
            case 25:
                e0b e0bVar = (e0b) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                wf2 wf2Var = (wf2) this.d;
                TLObject tLObject9 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    wf2Var.a(Boolean.FALSE, tL_error12.text);
                    break;
                } else {
                    if (tLObject9 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject9;
                        paymentForm.invoice.recurring = true;
                        ye7.t1(e0bVar.a).k4(paymentForm.users, false);
                        pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject9 instanceof TLRPC.PaymentReceipt) {
                        pVar3 = new p((TLRPC.PaymentReceipt) tLObject9);
                    }
                    if (pVar3 != null) {
                        pVar3.a1 = new eha(wf2Var, (byte) 12);
                        e Q2 = LaunchActivity.Q();
                        if (Q2 != null) {
                            if (hm.s1(Q2)) {
                                ch0 ch0Var = new ch0();
                                ch0Var.a = true;
                                Q2.showAsSheet(pVar3, ch0Var);
                                break;
                            } else {
                                Q2.presentFragment(pVar3);
                                break;
                            }
                        }
                    } else {
                        wf2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 26:
                e0b e0bVar2 = (e0b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                ax4 ax4Var = (ax4) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    ax4Var.a(Boolean.FALSE, tL_error13.text);
                    break;
                } else {
                    if (tLObject10 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                        paymentForm2.invoice.recurring = true;
                        ye7.t1(e0bVar2.a).k4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                    } else if (tLObject10 instanceof TLRPC.PaymentReceipt) {
                        pVar2 = new p((TLRPC.PaymentReceipt) tLObject10);
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new eha(ax4Var, (byte) 11);
                        e Q3 = LaunchActivity.Q();
                        if (Q3 != null) {
                            if (hm.s1(Q3)) {
                                ch0 ch0Var2 = new ch0();
                                ch0Var2.a = true;
                                Q3.showAsSheet(pVar2, ch0Var2);
                                break;
                            } else {
                                Q3.presentFragment(pVar2);
                                break;
                            }
                        }
                    } else {
                        ax4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 27:
                e0b e0bVar3 = (e0b) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                String str7 = (String) this.d;
                TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) this.e;
                kfc kfcVar = (kfc) this.f;
                zArr2[0] = true;
                e0bVar3.Z(str7, chatInvite, new b45(kfcVar, (byte) 1));
                break;
            case 28:
                a();
                break;
            default:
                e0b e0bVar4 = (e0b) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.c;
                kfc kfcVar2 = (kfc) this.d;
                TLObject tLObject11 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error14 != null) {
                    kfcVar2.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject11 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject11;
                        paymentForm3.invoice.recurring = true;
                        ye7.t1(e0bVar4.a).k4(paymentForm3.users, false);
                        pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                    } else if (tLObject11 instanceof TLRPC.PaymentReceipt) {
                        pVar = new p((TLRPC.PaymentReceipt) tLObject11);
                    }
                    if (pVar != null) {
                        pVar.a1 = new eha(kfcVar2, (byte) 10);
                        e Q4 = LaunchActivity.Q();
                        if (Q4 != null) {
                            if (hm.s1(Q4)) {
                                ch0 ch0Var3 = new ch0();
                                ch0Var3.a = true;
                                Q4.showAsSheet(pVar, ch0Var3);
                                break;
                            } else {
                                Q4.presentFragment(pVar);
                                break;
                            }
                        }
                    } else {
                        kfcVar2.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hr7(nr7 nr7Var, ArrayList arrayList, zj6 zj6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = nr7Var;
        this.c = arrayList;
        this.e = zj6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public /* synthetic */ hr7(q39 q39Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = q39Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public /* synthetic */ hr7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
