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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
import org.telegram.ui.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rm7(cn7 cn7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, sp6 sp6Var, LongSparseIntArray longSparseIntArray3) {
        this.a = (byte) 0;
        this.b = cn7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.f = sp6Var;
        this.e = longSparseIntArray3;
    }

    private final void a() {
        h7b h7bVar = (h7b) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        b15 b15Var = (b15) this.d;
        TLObject tLObject = (TLObject) this.e;
        q7c q7cVar = (q7c) this.f;
        if (tL_error != null) {
            b15Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        m mVar = null;
        if (tLObject instanceof shd) {
            shd shdVar = (shd) tLObject;
            shdVar.invoice.recurring = true;
            mk7.w1(h7bVar.a).o4(shdVar.users, false);
            mVar = new m(shdVar, q7cVar, null);
        } else if (tLObject instanceof whd) {
            mVar = new m((whd) tLObject);
        }
        if (mVar == null) {
            b15Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        mVar.d1 = new w6a(b15Var, (byte) 17);
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (!nm.w1(R)) {
            R.presentFragment(mVar);
            return;
        }
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        R.showAsSheet(mVar, ai0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        boolean z;
        ag8 ag8Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        kmb kmbVar;
        int i3;
        fn8 fn8Var;
        String str;
        ule uleVar;
        Object[] objArr;
        int size;
        long j = 0;
        b1c b1cVar = null;
        m mVar = null;
        byte b = 1;
        switch (this.a) {
            case 0:
                ((cn7) this.b).b2(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (sp6) this.f, (LongSparseIntArray) this.e);
                break;
            case 1:
                qt7 qt7Var = (qt7) this.b;
                ead eadVar = (ead) this.c;
                t5c t5cVar = (t5c) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                gwd gwdVar = (gwd) this.f;
                e eVar = qt7Var.E1;
                qt7Var.z1 = false;
                if (eadVar != null) {
                    if (eadVar.users.isEmpty()) {
                        if (eVar.getParentActivity() != null) {
                            nm.Y3(qt7Var.P1, true, 0.5f, true, true);
                            nm.Y3(qt7Var.Q1, false, 0.5f, true, true);
                            qk.u(eVar, t5cVar.first_name, t5cVar.last_name, t5cVar.phone);
                            break;
                        }
                    } else {
                        mk7.w1(qt7Var.a).o4(eadVar.users, false);
                        mk7.w1(qt7Var.a).N3(eadVar.users.get(0), null, eVar, 1);
                        qt7Var.dismiss();
                        break;
                    }
                } else {
                    nm.Y3(qt7Var.P1, true, 0.5f, true, true);
                    nm.Y3(qt7Var.Q1, false, 0.5f, true, true);
                    qk.c0(qt7Var.a, tL_error, eVar, gwdVar, new Object[0]);
                    break;
                }
                break;
            case 2:
                ((dz7) this.b).C((ArrayList) this.c, (sp6) this.f, (ArrayList) this.d, (Collection) this.e);
                break;
            case 3:
                ya8 ya8Var = (ya8) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                kv7 kv7Var = (kv7) this.d;
                kf4 kf4Var = (kf4) this.e;
                nqd nqdVar = (nqd) this.f;
                mb8 mb8Var = ya8Var.a;
                if (tL_error2 == null) {
                    mb8Var.F1.p(mb8Var.I, (String) mb8Var.w1.get("email"), null, null, null, null, null, null, null, null, kv7Var, kf4Var);
                    break;
                } else {
                    i = ((e) mb8Var).currentAccount;
                    qk.c0(i, tL_error2, mb8Var, nqdVar, new Object[0]);
                    kf4Var.Q(null, null);
                    break;
                }
            case 4:
                ib8 ib8Var = (ib8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                rrd rrdVar = (rrd) this.f;
                ib8Var.N = false;
                mb8 mb8Var2 = ib8Var.U;
                if (tL_error3 == null) {
                    mb8Var2.m1(bundle, (y8d) tLObject, true);
                } else {
                    i2 = ((e) mb8Var2).currentAccount;
                    ze zeVar = (ze) qk.c0(i2, tL_error3, mb8Var2, rrdVar, new Object[0]);
                    if (zeVar != null && tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                        zeVar.q0 = new eb8(ib8Var, b);
                    }
                }
                mb8Var2.I1();
                break;
            case 5:
                ((m) this.b).v0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (rnd) this.f);
                break;
            case 6:
                tg8 tg8Var = (tg8) this.b;
                ufb ufbVar = (ufb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                vjb vjbVar = (vjb) this.f;
                ag8 ag8Var2 = tg8Var.G0;
                y73 y73Var = tg8Var.f0;
                if (ufbVar != null) {
                    ufbVar.run();
                }
                if (tL_error4 == null || "STORY_NOT_MODIFIED".equals(tL_error4.text)) {
                    storyItem.parsedPrivacy = vjbVar;
                    ArrayList arrayList = vjbVar.b;
                    int i4 = vjbVar.a;
                    ArrayList arrayList2 = vjbVar.c;
                    ArrayList<cnc> arrayList3 = new ArrayList<>();
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        y8c y8cVar = (y8c) arrayList.get(i5);
                        if (y8cVar instanceof z8c) {
                            arrayList3.add(new dnc());
                        } else if (y8cVar instanceof c9c) {
                            arrayList3.add(new gnc());
                        } else if (y8cVar instanceof d9c) {
                            arrayList3.add(new hnc());
                        } else if (y8cVar instanceof g9c) {
                            onc oncVar = new onc();
                            int i6 = 0;
                            for (g9c g9cVar = (g9c) y8cVar; i6 < g9cVar.users.size(); g9cVar = g9cVar) {
                                i6 = zkg.f(i6, 1, g9cVar.users.get(i6).user_id, oncVar.users);
                            }
                            arrayList3.add(oncVar);
                        } else if (y8cVar instanceof e9c) {
                            e9c e9cVar = (e9c) y8cVar;
                            jnc jncVar = new jnc();
                            int i7 = 0;
                            while (i7 < e9cVar.users.size()) {
                                i7 = zkg.f(i7, 1, e9cVar.users.get(i7).user_id, jncVar.users);
                                ag8Var2 = ag8Var2;
                            }
                            ag8Var = ag8Var2;
                            arrayList3.add(jncVar);
                            i5++;
                            ag8Var2 = ag8Var;
                        }
                        ag8Var = ag8Var2;
                        i5++;
                        ag8Var2 = ag8Var;
                    }
                    ag8 ag8Var3 = ag8Var2;
                    storyItem.privacy = arrayList3;
                    storyItem.close_friends = i4 == 1;
                    storyItem.contacts = i4 == 2;
                    storyItem.selected_contacts = i4 == 3;
                    mk7.w1(tg8Var.g2).S1().s0(storyItem.dialogId, storyItem, true);
                    tg8Var.F3 = true;
                    if (i4 == 4) {
                        new v41(ag8Var3, y73Var).Q(R.raw.contact_check, 36, fj6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new v41(ag8Var3, y73Var).Q(R.raw.contact_check, 36, fj6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList2.isEmpty()) {
                            new v41(ag8Var3, y73Var).Q(R.raw.contact_check, 36, fj6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new v41(ag8Var3, y73Var).Q(R.raw.contact_check, 36, fj6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        Iterator it = vjbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        v41 v41Var = new v41(ag8Var3, y73Var);
                        int size2 = hashSet.size();
                        z = false;
                        v41Var.Q(R.raw.contact_check, 36, fj6.G(size2, "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    eu2.v(null, 2131743294, new v41(ag8Var2, y73Var), R.raw.error, 36);
                    z = false;
                }
                tg8Var.W0(z);
                break;
            case 7:
                zj3 zj3Var = (zj3) this.b;
                ak3 ak3Var = (ak3) this.c;
                Long l = (Long) this.d;
                rlb rlbVar = (rlb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (zj3Var == null) {
                    zj3Var = ak3Var.e(l.longValue());
                }
                rlbVar.Y(nlb.c(zj3Var));
                runnable.run();
                break;
            case 8:
                og8 og8Var = (og8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                lmb lmbVar = (lmb) this.e;
                rg8 rg8Var = (rg8) this.f;
                rlb D = rlb.D(activity, og8Var.x.g2);
                d50 d50Var = og8Var.x.q2;
                long j2 = (d50Var == null || (kmbVar = (kmb) d50Var.c) == null) ? 0L : kmbVar.currentPosition;
                fib n = fib.n(og8Var.x.s1.f(), og8Var.x.s1.a);
                tg8 tg8Var2 = og8Var.x;
                n.e = tg8Var2.f1;
                TL_stories.StoryItem storyItem3 = tg8Var2.s1.a;
                if (storyItem3 != null && (messageMedia = storyItem3.media) != null && (document = messageMedia.document) != null) {
                    int i8 = 0;
                    while (true) {
                        if (i8 < document.attributes.size()) {
                            if (document.attributes.get(i8) instanceof b1c) {
                                b1cVar = (b1c) document.attributes.get(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    if (b1cVar != null) {
                        j = (long) (b1cVar.video_start_ts * 1000.0d);
                    }
                }
                n.e0 = j;
                fib g = n.g();
                g.b0 = true;
                tg8 tg8Var3 = og8Var.x;
                TL_stories.StoryItem storyItem4 = tg8Var3.s1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new wy6((Object) og8Var, (Object) storyItem4, (Object) storyItem2, (byte) 6);
                if (tg8Var3.u0()) {
                    tg8 tg8Var4 = og8Var.x;
                    g.J0 = tg8Var4.f1;
                    g.L0 = mk7.s5(tg8Var4.s1.a.media);
                    pfb pfbVar = lmbVar.R0;
                    if (pfbVar instanceof jfb) {
                        g.K0 = ((jfb) pfbVar).E;
                    }
                }
                D.S(nlb.d(lmbVar), g, j2);
                D.U = new fg8(og8Var, b);
                D.V = new gg8(og8Var, rg8Var, null == true ? 1 : 0);
                break;
            case 9:
                s sVar = (s) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                fn8 fn8Var2 = (fn8) this.f;
                PhotoViewer photoViewer = sVar.r;
                photoViewer.r4 = null;
                bn8 bn8Var = photoViewer.i0;
                if (bn8Var != null && photoViewer.k0 != null) {
                    bn8Var.setLayerType(0, null);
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
                    gn8 gn8Var = photoViewer.s4;
                    if (gn8Var != null) {
                        gn8Var.a.t0(true, true);
                    }
                    gn8 gn8Var2 = photoViewer.t4;
                    if (gn8Var2 != null && !gn8Var2.s) {
                        gn8Var2.a.t0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.g2) != 3 && i3 != 1 && ((fn8Var = photoViewer.d) == null || !fn8Var.P())) {
                        photoViewer.X0();
                    }
                    yff yffVar = photoViewer.J2;
                    if (yffVar != null && yffVar.c0() && photoViewer.v1 && !photoViewer.j7.isEmpty()) {
                        photoViewer.C1(photoViewer.J2.S());
                        photoViewer.r1(true);
                    }
                    if (photoViewer.v4) {
                        photoViewer.H0(num.intValue());
                    }
                    if (fn8Var2 != null) {
                        fn8Var2.e();
                        break;
                    }
                }
                break;
            case 10:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                boolean[] zArr = (boolean[]) this.d;
                o3c o3cVar = (o3c) this.e;
                jpd jpdVar = (jpd) this.f;
                if (tL_error5 != null) {
                    privacyControlActivity.T0();
                    break;
                } else {
                    zArr[1] = true;
                    if (o3cVar != null) {
                        o3c o3cVar2 = jpdVar.settings;
                        o3cVar.new_noncontact_peers_require_premium = o3cVar2.new_noncontact_peers_require_premium;
                        int i9 = o3cVar2.flags;
                        o3cVar.flags = i9;
                        o3cVar.disallowed_stargifts = o3cVar2.disallowed_stargifts;
                        long j3 = o3cVar2.noncontact_peers_paid_stars;
                        if (j3 > 0) {
                            o3cVar.flags = i9 | 32;
                            o3cVar.noncontact_peers_paid_stars = j3;
                        } else {
                            o3cVar.flags = i9 & (-33);
                            o3cVar.noncontact_peers_paid_stars = 0L;
                        }
                    }
                    if (zArr[0]) {
                        privacyControlActivity.J0();
                    }
                    privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                    break;
                }
            case 11:
                sx8 sx8Var = (sx8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                l2d l2dVar = (l2d) this.d;
                osb osbVar = (osb) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = sx8Var.d;
                if (mob.d(psb.b, tLObject2)) {
                    o41 Q = v41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, fj6.M0(2131746389, null));
                    Q.j = 5000;
                    Q.j();
                    break;
                } else {
                    if (l2dVar != null) {
                        int i10 = l2dVar.flags2;
                        if (osbVar == null) {
                            l2dVar.flags2 = i10 & (-33);
                        } else {
                            l2dVar.flags2 = i10 | 32;
                        }
                        l2dVar.birthday = osbVar;
                        privacyControlActivity2.getMessagesStorage().r2(l2dVar, false);
                    }
                    if (tL_error6 != null && (str = tL_error6.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        if (privacyControlActivity2.getParentActivity() != null) {
                            Activity parentActivity = privacyControlActivity2.getParentActivity();
                            uleVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, parentActivity);
                            alertDialog$Builder.a.V = fj6.M0(2131746385, null);
                            alertDialog$Builder.a.X = fj6.M0(2131746386, null);
                            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        eu2.v(null, 2131743294, v41.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                k2d k2dVar = (k2d) this.e;
                d09 d09Var = (d09) this.f;
                RectF rectF = ProfileActivity.o7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    d09Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.V = fj6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.X = fj6.a0(null, null, 2131754343, jx2.m(0, k2dVar.first_name, k2dVar.last_name));
                    alertDialog$Builder2.j(fj6.M0(2131747363, null), new c18(d09Var, (byte) 25));
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 13:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                a4d a4dVar = (a4d) this.d;
                z09 z09Var = (z09) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.o7;
                if (tLObject3 instanceof dbd) {
                    dbd dbdVar = (dbd) tLObject3;
                    if (profileActivity2.h1 != 0) {
                        profileActivity2.getMessagesController().b2(Long.valueOf(profileActivity2.h1));
                    } else {
                        profileActivity2.getMessagesController().O0(Long.valueOf(profileActivity2.i1));
                    }
                    String str2 = "@" + a4dVar.username;
                    String format = fj6.D0().n0().format(new Date(dbdVar.purchase_date * 1000));
                    String e = ck0.h().e(dbdVar.crypto_amount, dbdVar.crypto_currency);
                    String e2 = ck0.h().e(dbdVar.amount, dbdVar.currency);
                    o41 w = new v41(z09Var.v1, profileActivity2.D0).w(R.drawable.filled_username, nm.d4(nm.X2(fj6.a0(null, null, 2131750438, str2, format, e, TextUtils.isEmpty(e2) ? "" : zt6.o("(", e2, ")"))), new zw8(profileActivity2, dbdVar, (byte) 12)));
                    rz8 rz8Var = new rz8(profileActivity2, dbdVar, null == true ? 1 : 0);
                    t31 t31Var = w.e;
                    if (t31Var != null) {
                        t31Var.setOnClickListener(rz8Var);
                    }
                    w.k(false);
                    break;
                } else {
                    v41.e0(tL_error7);
                    break;
                }
            case 14:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                String str3 = (String) this.d;
                k2d k2dVar2 = (k2d) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.o7;
                if (tLObject4 instanceof dbd) {
                    cw4.a(profileActivity3.getParentActivity(), 1, str3, k2dVar2, (dbd) tLObject4, profileActivity3.D0);
                    break;
                } else {
                    v41.e0(tL_error8);
                    break;
                }
            case 15:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                l2d l2dVar2 = (l2d) this.d;
                osb osbVar2 = (osb) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity4.Z2(tLObject5, l2dVar2, osbVar2, tL_error9);
                break;
            case 16:
                j29 j29Var = (j29) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                e eVar2 = j29Var.e;
                if (str4.equals(j29Var.H)) {
                    if (!j29Var.x && (eVar2 instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().u0(false);
                            ((ProfileActivity) eVar2).S.d.setText(fj6.M0(2131744999, null));
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                        }
                    }
                    j29Var.x = true;
                    j29Var.r = arrayList4;
                    j29Var.s = arrayList5;
                    j29Var.n = arrayList6;
                    j29Var.f();
                    if (eVar2 instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().u0(false);
                            break;
                        } catch (Exception e4) {
                            ug4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 17:
                jb9 jb9Var = (jb9) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ib9 ib9Var = (ib9) this.e;
                dc7 dc7Var = (dc7) this.f;
                int i11 = jb9Var.a;
                mk7.w1(i11).o4(arrayList7, true);
                mk7.w1(i11).h4(arrayList8, true);
                ib9Var.e = dc7Var;
                if (dc7Var != null) {
                    dc7Var.l(ib9Var.a, ib9Var.b);
                }
                jb9Var.l();
                ex7.f(i11).k(ex7.H1, new Object[0]);
                break;
            case 18:
                jb9 jb9Var2 = (jb9) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList<Integer> arrayList9 = (ArrayList) this.d;
                x5e x5eVar = (x5e) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                if (tLObject6 instanceof kfd) {
                    ArrayList<TLRPC.Message> arrayList10 = ((kfd) tLObject6).messages;
                    arrayList9.clear();
                    int size3 = arrayList10.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        TLRPC.Message message = arrayList10.get(i12);
                        i12++;
                        arrayList9.add(Integer.valueOf(message.id));
                    }
                    x5eVar.id = arrayList9;
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        x5eVar.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(jb9Var2.a).sendRequest(x5eVar, null);
                    break;
                } else {
                    ug4.d("received " + tLObject6 + " " + tL_error10 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 19:
                jb9 jb9Var3 = (jb9) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                jb9Var3.e = false;
                int i14 = jb9Var3.a;
                mk7.w1(i14).o4(arrayList11, true);
                mk7.w1(i14).h4(arrayList12, true);
                ArrayList arrayList14 = jb9Var3.b;
                arrayList14.clear();
                arrayList14.addAll(arrayList13);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    jb9Var3.i(null, false);
                }
                ex7.f(i14).k(ex7.H1, new Object[0]);
                break;
            case 20:
                ((qba) this.b).n((View) this.c, Long.valueOf(((nn) this.d).documentId), (TLRPC.Document) this.e, ((aba) this.f).s, null);
                break;
            case 21:
                yba ybaVar = (yba) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                k2d k2dVar3 = (k2d) this.f;
                if (tL_error11 == null) {
                    j6d j6dVar = (j6d) tLObject7;
                    twoStepVerificationActivity.H = j6dVar;
                    TwoStepVerificationActivity.n0(j6dVar);
                    ybaVar.U0(k2dVar3, twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 22:
                ida idaVar = (ida) this.b;
                k2d k2dVar4 = (k2d) this.c;
                String str5 = (String) this.d;
                ld9 ld9Var = (ld9) this.e;
                ruc rucVar = (ruc) this.f;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(k2dVar4);
                wda wdaVar = idaVar.b;
                jx2.r(wdaVar.w).i(arrayList15, false);
                new v41(wdaVar, wdaVar.s).Q(R.raw.ic_ban, 36, fj6.a0(null, null, 2131751389, str5)).j();
                ld9Var.a(true, wdaVar.b(rucVar) ? 1.0f : 0.5f);
                break;
            case 23:
                xea xeaVar = (xea) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                fbc fbcVar = (fbc) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.e;
                o7e o7eVar = (o7e) this.f;
                int i15 = xeaVar.S1;
                e eVar3 = xeaVar.q1;
                if (mob.d(psb.b, tLObject8)) {
                    ck0 h = ck0.h();
                    Activity parentActivity2 = eVar3.getParentActivity();
                    j5 a = j5.a(i15);
                    gj2 gj2Var = new gj2((byte) 9, false);
                    gj2Var.l0(xeaVar.Y1.g);
                    h.k(parentActivity2, a, fbcVar, Collections.singletonList(gj2Var.r()));
                    break;
                } else if (tL_error12 != null) {
                    qk.c0(i15, tL_error12, eVar3, o7eVar, new Object[0]);
                    break;
                }
                break;
            case 24:
                oha ohaVar = (oha) this.b;
                jha jhaVar = (jha) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                ydb ydbVar = (ydb) this.f;
                if (((hha) jhaVar.d.get(0)).f != null) {
                    jhaVar.b();
                } else {
                    ohaVar.I.putAll(hashMap);
                    ohaVar.J.put(str6, jhaVar);
                    oha ohaVar2 = jhaVar.o;
                    ohaVar2.getNotificationCenter().k(ex7.y1, jhaVar.e);
                    jhaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList16 = jhaVar.d;
                    int size4 = arrayList16.size();
                    for (int i16 = 0; i16 < size4; i16++) {
                        ohaVar2.getFileLoader().k0(false, 67108864, ((hha) arrayList16.get(i16)).a, true);
                    }
                    ohaVar.getNotificationCenter().k(ex7.x1, str6);
                    ydbVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    ug4.g(th, true);
                    return;
                }
            case 25:
                oha ohaVar3 = (oha) this.b;
                aha ahaVar = (aha) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                dc7 dc7Var2 = (dc7) this.f;
                ahaVar.l = null;
                ahaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        ahaVar.g = photoSize;
                        ahaVar.h = document2;
                    }
                }
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(dc7Var2.k);
                ohaVar3.getMessagesStorage().p1(arrayList17, false, true, false, 0, false, dc7Var2.r1 ? 1 : 0, 0L);
                ahaVar.p = true;
                ohaVar3.L(ahaVar, -1);
                ohaVar3.getNotificationCenter().k(51, ahaVar.m.k);
                break;
            case 26:
                oha ohaVar4 = (oha) this.b;
                File file2 = (File) this.c;
                nm.h3(new i3a(ohaVar4, ohaVar4.z(file2.toString(), null, false), (dc7) this.d, file2, (aha) this.e, (String) this.f, (byte) 5));
                break;
            case 27:
                ava avaVar = (ava) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                uka ukaVar = (uka) this.f;
                ArrayList arrayList18 = avaVar.b;
                avaVar.d = false;
                int i17 = avaVar.a;
                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                if (!(tLObject9 instanceof y1d)) {
                    if (tL_error13 != null) {
                        avaVar.g("upload error " + tL_error13.text);
                        String str7 = tL_error13.text;
                        if (str7 != null && str7.startsWith("FLOOD_WAIT_")) {
                            avaVar.f = Math.max(60, Utilities.A(tL_error13.text).intValue()) + currentTime;
                        } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error13.text)) {
                            avaVar.e = currentTime + 60;
                        }
                    }
                    objArr = false;
                    if (objArr != false && !avaVar.g) {
                        avaVar.h = false;
                        for (size = arrayList18.size() - 1; size >= 0; size--) {
                            if (hashSet2.contains(((zua) arrayList18.get(size)).b.event_id)) {
                                arrayList18.remove(size);
                            } else {
                                String str8 = ((zua) arrayList18.get(size)).b.trigger;
                                if (!"foreground".equals(str8) && !"resume".equals(str8) && !"background".equals(str8)) {
                                    avaVar.h = true;
                                }
                            }
                        }
                        avaVar.j();
                    }
                    if (ukaVar == null) {
                        ukaVar.run();
                        break;
                    } else if (objArr != false) {
                        avaVar.l();
                        break;
                    }
                } else {
                    avaVar.e = 0;
                    mk7.w1(i17).d4((y1d) tLObject9, false);
                }
                objArr = true;
                if (objArr != false) {
                    avaVar.h = false;
                    while (size >= 0) {
                    }
                    avaVar.j();
                }
                if (ukaVar == null) {
                }
                break;
            case 28:
                a();
                break;
            default:
                h7b h7bVar = (h7b) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.c;
                kg2 kg2Var = (kg2) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                q7c q7cVar = (q7c) this.f;
                if (tL_error14 != null) {
                    kg2Var.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject10 instanceof shd) {
                        shd shdVar = (shd) tLObject10;
                        shdVar.invoice.recurring = true;
                        mk7.w1(h7bVar.a).o4(shdVar.users, false);
                        mVar = new m(shdVar, q7cVar, null);
                    } else if (tLObject10 instanceof whd) {
                        mVar = new m((whd) tLObject10);
                    }
                    if (mVar != null) {
                        mVar.d1 = new w6a(kg2Var, (byte) 18);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (nm.w1(R)) {
                                ai0 ai0Var = new ai0();
                                ai0Var.a = true;
                                R.showAsSheet(mVar, ai0Var);
                                break;
                            } else {
                                R.presentFragment(mVar);
                                break;
                            }
                        }
                    } else {
                        kg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rm7(dz7 dz7Var, ArrayList arrayList, sp6 sp6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 2;
        this.b = dz7Var;
        this.c = arrayList;
        this.f = sp6Var;
        this.d = arrayList2;
        this.e = collection;
    }

    public /* synthetic */ rm7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
