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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fs7(uv8 uv8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = uv8Var;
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
        uh7 uh7Var = (uh7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        bna bnaVar = (bna) this.f;
        int i2 = 0;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = uh7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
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
                        ed4.g(e, z);
                        j2 = j;
                        i = i2;
                        hl.d3(new he(bnaVar, arrayList, i, j2, arrayList3, arrayList2));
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
                        long n = ig3.n(peer);
                        if (n > 0) {
                            arrayList4.add(Long.valueOf(n));
                        } else if (n < 0) {
                            arrayList5.add(Long.valueOf(-n));
                        }
                    }
                }
                if (!arrayList5.isEmpty()) {
                    uh7Var.R(TextUtils.join(",", arrayList5), arrayList2);
                }
                if (!arrayList4.isEmpty()) {
                    uh7Var.m0(arrayList4, arrayList3, false);
                }
                sQLiteCursor.dispose();
                i = i3;
                j2 = j3;
            } catch (Exception e2) {
                e = e2;
                j = 0;
            }
            hl.d3(new he(bnaVar, arrayList, i, j2, arrayList3, arrayList2));
        } finally {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:305:0x08cf  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        boolean z;
        int i3;
        long j;
        t98 t98Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        igb igbVar;
        int i4;
        mg8 mg8Var;
        String str;
        trb trbVar;
        byte b = 7;
        byte b2 = 8;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                ((ls7) this.b).C((ArrayList) this.c, (ik6) this.e, (ArrayList) this.d, (Collection) this.f);
                break;
            case 1:
                r38 r38Var = (r38) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                qg7 qg7Var = (qg7) this.d;
                wn4 wn4Var = (wn4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                g48 g48Var = r38Var.a;
                if (tL_error == null) {
                    g48Var.C1.c(g48Var.F, (String) g48Var.t1.get("email"), null, null, null, null, null, null, null, null, qg7Var, wn4Var);
                    break;
                } else {
                    i = ((e) g48Var).currentAccount;
                    jj.c0(i, tL_error, g48Var, verifyemail, new Object[0]);
                    wn4Var.Z(null, null);
                    break;
                }
            case 2:
                c48 c48Var = (c48) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                c48Var.K = false;
                g48 g48Var2 = c48Var.R;
                if (tL_error2 == null) {
                    g48Var2.d1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) g48Var2).currentAccount;
                    id c0 = jj.c0(i2, tL_error2, g48Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new y38(c48Var, b3);
                    }
                }
                g48Var2.z1();
                break;
            case 3:
                ((p) this.b).m0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                break;
            case 4:
                t98 t98Var2 = (t98) this.b;
                pcb pcbVar = (pcb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                sdb sdbVar = (sdb) this.f;
                z88 z88Var = t98Var2.S0;
                j63 j63Var = t98Var2.r0;
                if (pcbVar != null) {
                    pcbVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = sdbVar;
                    ArrayList arrayList = sdbVar.b;
                    int i5 = sdbVar.a;
                    ArrayList arrayList2 = sdbVar.c;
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
                                    i7 = rse.c(i7, 1, tL_inputPrivacyValueDisallowUsers.users.get(i7).user_id, tL_privacyValueDisallowUsers.users);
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
                                        i8 = rse.c(i8, 1, tL_inputPrivacyValueAllowUsers.users.get(i8).user_id, tL_privacyValueAllowUsers.users);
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
                    ef7.s1(t98Var2.s2).O1().s0(storyItem.dialogId, storyItem, true);
                    t98Var2.R3 = true;
                    if (i5 == 4) {
                        new e31(z88Var, j63Var).Q(R.raw.contact_check, 36, xd6.N0("StorySharedToEveryone")).j();
                    } else if (i5 == 1) {
                        new e31(z88Var, j63Var).Q(R.raw.contact_check, 36, xd6.N0("StorySharedToCloseFriends")).j();
                    } else if (i5 == 2) {
                        if (arrayList2.isEmpty()) {
                            new e31(z88Var, j63Var).Q(R.raw.contact_check, 36, xd6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new e31(z88Var, j63Var).Q(R.raw.contact_check, 36, xd6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i5 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        Iterator it = sdbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new e31(z88Var, j63Var).Q(R.raw.contact_check, 36, xd6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    ls2.u(null, 2131743526, new e31(z88Var, j63Var), R.raw.error, 36);
                    z = false;
                }
                t98Var2.c1(z);
                break;
            case 5:
                ah3 ah3Var = (ah3) this.b;
                ui3 ui3Var = (ui3) this.c;
                Long l = (Long) this.d;
                qfb qfbVar = (qfb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (ah3Var == null) {
                    ah3Var = ui3Var.e(l.longValue());
                }
                qfbVar.Y(lfb.c(ah3Var));
                runnable.run();
                break;
            case 6:
                o98 o98Var = (o98) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                jgb jgbVar = (jgb) this.e;
                r98 r98Var = (r98) this.f;
                qfb D = qfb.D(activity, o98Var.x.s2);
                c30 c30Var = o98Var.x.C2;
                long j2 = (c30Var == null || (igbVar = (igb) c30Var.c) == null) ? 0L : igbVar.currentPosition;
                zbb n = zbb.n(o98Var.x.E1.f(), o98Var.x.E1.a);
                t98 t98Var3 = o98Var.x;
                n.e = t98Var3.r1;
                TL_stories.StoryItem storyItem3 = t98Var3.E1.a;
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
                        n.e0 = j;
                        zbb g = n.g();
                        g.b0 = true;
                        t98Var = o98Var.x;
                        TL_stories.StoryItem storyItem4 = t98Var.E1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new jp7((Object) o98Var, (Object) storyItem4, (Object) storyItem2, (byte) 3);
                        if (t98Var.A0()) {
                            t98 t98Var4 = o98Var.x;
                            g.J0 = t98Var4.r1;
                            g.L0 = ef7.n5(t98Var4.E1.a.media);
                            s9b s9bVar = jgbVar.O0;
                            if (s9bVar instanceof m9b) {
                                g.K0 = ((m9b) s9bVar).E;
                            }
                        }
                        D.S(lfb.d(jgbVar), g, j2);
                        D.R = new e98(o98Var, b3);
                        D.S = new f98(o98Var, r98Var, null == true ? 1 : 0);
                        break;
                    }
                }
                j = 0;
                n.e0 = j;
                zbb g2 = n.g();
                g2.b0 = true;
                t98Var = o98Var.x;
                TL_stories.StoryItem storyItem42 = t98Var.E1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new jp7((Object) o98Var, (Object) storyItem42, (Object) storyItem2, (byte) 3);
                if (t98Var.A0()) {
                }
                D.S(lfb.d(jgbVar), g2, j2);
                D.R = new e98(o98Var, b3);
                D.S = new f98(o98Var, r98Var, null == true ? 1 : 0);
                break;
            case 7:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                mg8 mg8Var2 = (mg8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                ig8 ig8Var = photoViewer.f0;
                if (ig8Var != null && photoViewer.h0 != null) {
                    ig8Var.setLayerType(0, null);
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
                    ng8 ng8Var = photoViewer.p4;
                    if (ng8Var != null) {
                        ng8Var.a.v0(true, true);
                    }
                    ng8 ng8Var2 = photoViewer.q4;
                    if (ng8Var2 != null && !ng8Var2.s) {
                        ng8Var2.a.v0(false, true);
                    }
                    if (list != null && (i4 = photoViewer.d2) != 3 && i4 != 1 && ((mg8Var = photoViewer.d) == null || !mg8Var.P())) {
                        photoViewer.W0();
                    }
                    jjc jjcVar = photoViewer.G2;
                    if (jjcVar != null && jjcVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (mg8Var2 != null) {
                        mg8Var2.e();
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
                zq8 zq8Var = (zq8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = zq8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    w21 Q = e31.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, xd6.M0(2131746577, null));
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
                            trbVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, parentActivity);
                            alertDialog$Builder.a.S = xd6.M0(2131746573, null);
                            alertDialog$Builder.a.U = xd6.M0(2131746574, null);
                            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        ls2.u(null, 2131743526, e31.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                rs8 rs8Var = (rs8) this.f;
                RectF rectF = ProfileActivity.Z6;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    rs8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.S = xd6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.U = xd6.a0(null, null, 2131754343, wv2.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(xd6.M0(2131747550, null), new o28(rs8Var, (byte) 18));
                    alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                ju8 ju8Var = (ju8) this.e;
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
                    String format = xd6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = di0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = di0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    w21 w = new e31(ju8Var.w1, profileActivity2.A0).w(R.drawable.filled_username, hl.Y3(hl.T2(xd6.a0(null, null, 2131750472, str2, format, e, TextUtils.isEmpty(e2) ? "" : uv6.o("(", e2, ")"))), new er8(profileActivity2, tL_collectibleInfo, b2)));
                    yx5 yx5Var = new yx5(profileActivity2, tL_collectibleInfo, (byte) 27);
                    a21 a21Var = w.e;
                    if (a21Var != null) {
                        a21Var.setOnClickListener(yx5Var);
                    }
                    w.k(false);
                    break;
                } else {
                    e31.e0(tL_error6);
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
                    ds4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity3.A0);
                    break;
                } else {
                    e31.e0(tL_error7);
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
                uv8 uv8Var = (uv8) this.b;
                String str4 = (String) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ArrayList arrayList6 = (ArrayList) this.f;
                e eVar = uv8Var.e;
                if (str4.equals(uv8Var.E)) {
                    if (!uv8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(xd6.M0(2131745196, null));
                        } catch (Exception e3) {
                            ed4.g(e3, true);
                        }
                    }
                    uv8Var.x = true;
                    uv8Var.r = arrayList4;
                    uv8Var.s = arrayList5;
                    uv8Var.n = arrayList6;
                    uv8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            break;
                        } catch (Exception e4) {
                            ed4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 15:
                p49 p49Var = (p49) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                o49 o49Var = (o49) this.e;
                a77 a77Var = (a77) this.f;
                int i12 = p49Var.a;
                ef7.s1(i12).j4(arrayList7, true);
                ef7.s1(i12).c4(arrayList8, true);
                o49Var.e = a77Var;
                if (a77Var != null) {
                    a77Var.l(o49Var.a, o49Var.b);
                }
                p49Var.l();
                lq7.f(i12).k(lq7.F1, new Object[0]);
                break;
            case 16:
                p49 p49Var2 = (p49) this.b;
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
                    ConnectionsManager.getInstance(p49Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    break;
                } else {
                    ed4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 17:
                p49 p49Var3 = (p49) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                p49Var3.e = false;
                int i15 = p49Var3.a;
                ef7.s1(i15).j4(arrayList11, true);
                ef7.s1(i15).c4(arrayList12, true);
                ArrayList arrayList14 = p49Var3.b;
                arrayList14.clear();
                arrayList14.addAll(arrayList13);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    p49Var3.i(null, false);
                }
                lq7.f(i15).k(lq7.F1, new Object[0]);
                break;
            case 18:
                ((f5a) this.b).o((View) this.c, Long.valueOf(((hm) this.d).documentId), (TLRPC.Document) this.e, ((o4a) this.f).w, null);
                break;
            case 19:
                u5a u5aVar = (u5a) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject7;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.e0(password);
                    u5aVar.Z0(user3, twoStepVerificationActivity.d0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 20:
                d7a d7aVar = (d7a) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                s69 s69Var = (s69) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(user4);
                r7a r7aVar = d7aVar.b;
                wv2.r(r7aVar.w).i(arrayList15, false);
                new e31(r7aVar, r7aVar.s).Q(R.raw.ic_ban, 36, xd6.a0(null, null, 2131751423, str5)).j();
                s69Var.a(true, r7aVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 21:
                s8a s8aVar = (s8a) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = s8aVar.T1;
                e eVar2 = s8aVar.r1;
                if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                    di0 h = di0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    vz6 vz6Var = new vz6(b, (boolean) (null == true ? 1 : 0));
                    vz6Var.O(s8aVar.Z1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(vz6Var.e()));
                    break;
                } else if (tL_error11 != null) {
                    jj.c0(i16, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    break;
                }
                break;
            case 22:
                kba kbaVar = (kba) this.b;
                fba fbaVar = (fba) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                z7b z7bVar = (z7b) this.f;
                if (((dba) fbaVar.d.get(0)).f != null) {
                    fbaVar.b();
                } else {
                    kbaVar.F.putAll(hashMap);
                    kbaVar.G.put(str6, fbaVar);
                    kba kbaVar2 = fbaVar.o;
                    kbaVar2.getNotificationCenter().k(lq7.w1, fbaVar.e);
                    fbaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList16 = fbaVar.d;
                    int size2 = arrayList16.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        kbaVar2.getFileLoader().i0(false, 67108864, ((dba) arrayList16.get(i17)).a, true);
                    }
                    kbaVar.getNotificationCenter().k(lq7.v1, str6);
                    z7bVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    ed4.g(th, true);
                    return;
                }
            case 23:
                kba kbaVar3 = (kba) this.b;
                vaa vaaVar = (vaa) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                a77 a77Var2 = (a77) this.f;
                vaaVar.l = null;
                vaaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        vaaVar.g = photoSize;
                        vaaVar.h = document2;
                    }
                }
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(a77Var2.k);
                kbaVar3.getMessagesStorage().k1(arrayList17, false, true, false, 0, false, a77Var2.r1 ? 1 : 0, 0L);
                vaaVar.p = true;
                kbaVar3.L(vaaVar, -1);
                kbaVar3.getNotificationCenter().k(49, vaaVar.m.k);
                break;
            case 24:
                kba kbaVar4 = (kba) this.b;
                File file2 = (File) this.c;
                hl.d3(new k5a((Object) kbaVar4, (Object) kbaVar4.z(file2.toString(), null, false), this.d, (Object) file2, this.e, this.f, (byte) 2));
                break;
            case 25:
                e1b e1bVar = (e1b) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                af2 af2Var = (af2) this.d;
                TLObject tLObject9 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    af2Var.a(Boolean.FALSE, tL_error12.text);
                    break;
                } else {
                    if (tLObject9 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject9;
                        paymentForm.invoice.recurring = true;
                        ef7.s1(e1bVar.a).j4(paymentForm.users, false);
                        pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject9 instanceof TLRPC.PaymentReceipt) {
                        pVar3 = new p((TLRPC.PaymentReceipt) tLObject9);
                    }
                    if (pVar3 != null) {
                        pVar3.a1 = new bna(af2Var, (byte) 9);
                        e Q2 = LaunchActivity.Q();
                        if (Q2 != null) {
                            if (hl.t1(Q2)) {
                                bg0 bg0Var = new bg0();
                                bg0Var.a = true;
                                Q2.showAsSheet(pVar3, bg0Var);
                                break;
                            } else {
                                Q2.presentFragment(pVar3);
                                break;
                            }
                        }
                    } else {
                        af2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 26:
                e1b e1bVar2 = (e1b) this.b;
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
                        ef7.s1(e1bVar2.a).j4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                    } else if (tLObject10 instanceof TLRPC.PaymentReceipt) {
                        pVar2 = new p((TLRPC.PaymentReceipt) tLObject10);
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new bna(ax4Var, b2);
                        e Q3 = LaunchActivity.Q();
                        if (Q3 != null) {
                            if (hl.t1(Q3)) {
                                bg0 bg0Var2 = new bg0();
                                bg0Var2.a = true;
                                Q3.showAsSheet(pVar2, bg0Var2);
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
                e1b e1bVar3 = (e1b) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                String str7 = (String) this.d;
                TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) this.e;
                ggc ggcVar = (ggc) this.f;
                zArr2[0] = true;
                e1bVar3.Z(str7, chatInvite, new b45(ggcVar, (byte) 1));
                break;
            case 28:
                a();
                break;
            default:
                e1b e1bVar4 = (e1b) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.c;
                ggc ggcVar2 = (ggc) this.d;
                TLObject tLObject11 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error14 != null) {
                    ggcVar2.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject11 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject11;
                        paymentForm3.invoice.recurring = true;
                        ef7.s1(e1bVar4.a).j4(paymentForm3.users, false);
                        pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                    } else if (tLObject11 instanceof TLRPC.PaymentReceipt) {
                        pVar = new p((TLRPC.PaymentReceipt) tLObject11);
                    }
                    if (pVar != null) {
                        pVar.a1 = new bna(ggcVar2, b);
                        e Q4 = LaunchActivity.Q();
                        if (Q4 != null) {
                            if (hl.t1(Q4)) {
                                bg0 bg0Var3 = new bg0();
                                bg0Var3.a = true;
                                Q4.showAsSheet(pVar, bg0Var3);
                                break;
                            } else {
                                Q4.presentFragment(pVar);
                                break;
                            }
                        }
                    } else {
                        ggcVar2.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fs7(ls7 ls7Var, ArrayList arrayList, ik6 ik6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = ls7Var;
        this.c = arrayList;
        this.e = ik6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public /* synthetic */ fs7(p49 p49Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = p49Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public /* synthetic */ fs7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
