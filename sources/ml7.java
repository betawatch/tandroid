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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ml7(xl7 xl7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, xo6 xo6Var, LongSparseIntArray longSparseIntArray3) {
        this.a = (byte) 0;
        this.b = xl7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.f = xo6Var;
        this.e = longSparseIntArray3;
    }

    private final void a() {
        o5b o5bVar = (o5b) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        a15 a15Var = (a15) this.d;
        TLObject tLObject = (TLObject) this.e;
        z4c z4cVar = (z4c) this.f;
        if (tL_error != null) {
            a15Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        m mVar = null;
        if (tLObject instanceof yed) {
            yed yedVar = (yed) tLObject;
            yedVar.invoice.recurring = true;
            gj7.w1(o5bVar.a).q4(yedVar.users, false);
            mVar = new m(yedVar, z4cVar, null);
        } else if (tLObject instanceof cfd) {
            mVar = new m((cfd) tLObject);
        }
        if (mVar == null) {
            a15Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        mVar.d1 = new saa(a15Var, (byte) 14);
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
    /* JADX WARN: Removed duplicated region for block: B:303:0x0899  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015e  */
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
        bf8 bf8Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        pkb pkbVar;
        int i3;
        nl8 nl8Var;
        String str;
        wie wieVar;
        Object[] objArr;
        int size;
        byte b = 4;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        m mVar = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((xl7) this.b).a2(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (xo6) this.f, (LongSparseIntArray) this.e);
                break;
            case 1:
                ls7 ls7Var = (ls7) this.b;
                k7d k7dVar = (k7d) this.c;
                c3c c3cVar = (c3c) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                ltd ltdVar = (ltd) this.f;
                e eVar = ls7Var.E1;
                ls7Var.z1 = false;
                if (k7dVar != null) {
                    if (k7dVar.users.isEmpty()) {
                        if (eVar.getParentActivity() != null) {
                            nm.Y3(ls7Var.P1, true, 0.5f, true, true);
                            nm.Y3(ls7Var.Q1, false, 0.5f, true, true);
                            qk.u(eVar, c3cVar.first_name, c3cVar.last_name, c3cVar.phone);
                            break;
                        }
                    } else {
                        gj7.w1(ls7Var.a).q4(k7dVar.users, false);
                        gj7.w1(ls7Var.a).P3(k7dVar.users.get(0), null, eVar, 1);
                        ls7Var.dismiss();
                        break;
                    }
                } else {
                    nm.Y3(ls7Var.P1, true, 0.5f, true, true);
                    nm.Y3(ls7Var.Q1, false, 0.5f, true, true);
                    qk.c0(ls7Var.a, tL_error, eVar, ltdVar, new Object[0]);
                    break;
                }
                break;
            case 2:
                ((xx7) this.b).C((ArrayList) this.c, (xo6) this.f, (ArrayList) this.d, (Collection) this.e);
                break;
            case 3:
                g98 g98Var = (g98) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                su7 su7Var = (su7) this.d;
                jf4 jf4Var = (jf4) this.e;
                snd sndVar = (snd) this.f;
                u98 u98Var = g98Var.a;
                if (tL_error2 == null) {
                    u98Var.F1.p(u98Var.I, (String) u98Var.w1.get("email"), null, null, null, null, null, null, null, null, su7Var, jf4Var);
                    break;
                } else {
                    i = ((e) u98Var).currentAccount;
                    qk.c0(i, tL_error2, u98Var, sndVar, new Object[0]);
                    jf4Var.Q(null, null);
                    break;
                }
            case 4:
                q98 q98Var = (q98) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                wod wodVar = (wod) this.f;
                q98Var.N = false;
                u98 u98Var2 = q98Var.U;
                if (tL_error3 == null) {
                    u98Var2.m1(bundle, (e6d) tLObject, true);
                } else {
                    i2 = ((e) u98Var2).currentAccount;
                    ze zeVar = (ze) qk.c0(i2, tL_error3, u98Var2, wodVar, new Object[0]);
                    if (zeVar != null && tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                        zeVar.q0 = new m98(q98Var, b2);
                    }
                }
                u98Var2.I1();
                break;
            case 5:
                ((m) this.b).v0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (wkd) this.f);
                break;
            case 6:
                bf8 bf8Var2 = (bf8) this.b;
                oeb oebVar = (oeb) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                aib aibVar = (aib) this.f;
                ie8 ie8Var = bf8Var2.G0;
                x73 x73Var = bf8Var2.f0;
                if (oebVar != null) {
                    oebVar.run();
                }
                if (tL_error4 == null || "STORY_NOT_MODIFIED".equals(tL_error4.text)) {
                    storyItem.parsedPrivacy = aibVar;
                    ArrayList arrayList2 = aibVar.b;
                    int i4 = aibVar.a;
                    ArrayList arrayList3 = aibVar.c;
                    ArrayList<kkc> arrayList4 = new ArrayList<>();
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        h6c h6cVar = (h6c) arrayList2.get(i5);
                        if (h6cVar instanceof i6c) {
                            arrayList4.add(new lkc());
                        } else if (h6cVar instanceof l6c) {
                            arrayList4.add(new okc());
                        } else if (h6cVar instanceof m6c) {
                            arrayList4.add(new pkc());
                        } else {
                            if (h6cVar instanceof p6c) {
                                p6c p6cVar = (p6c) h6cVar;
                                wkc wkcVar = new wkc();
                                int i6 = 0;
                                while (i6 < p6cVar.users.size()) {
                                    i6 = fhg.f(i6, 1, p6cVar.users.get(i6).user_id, wkcVar.users);
                                    p6cVar = p6cVar;
                                    arrayList3 = arrayList3;
                                }
                                arrayList = arrayList3;
                                arrayList4.add(wkcVar);
                            } else {
                                arrayList = arrayList3;
                                if (h6cVar instanceof n6c) {
                                    n6c n6cVar = (n6c) h6cVar;
                                    rkc rkcVar = new rkc();
                                    for (int i7 = 0; i7 < n6cVar.users.size(); i7 = fhg.f(i7, 1, n6cVar.users.get(i7).user_id, rkcVar.users)) {
                                    }
                                    arrayList4.add(rkcVar);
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
                    gj7.w1(bf8Var2.g2).S1().s0(storyItem.dialogId, storyItem, true);
                    bf8Var2.F3 = true;
                    if (i4 == 4) {
                        new u41(ie8Var, x73Var).Q(R.raw.contact_check, 36, ki6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new u41(ie8Var, x73Var).Q(R.raw.contact_check, 36, ki6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList5.isEmpty()) {
                            new u41(ie8Var, x73Var).Q(R.raw.contact_check, 36, ki6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new u41(ie8Var, x73Var).Q(R.raw.contact_check, 36, ki6.G(arrayList5.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList5);
                        Iterator it = aibVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new u41(ie8Var, x73Var).Q(R.raw.contact_check, 36, ki6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    du2.v(null, 2131743328, new u41(ie8Var, x73Var), R.raw.error, 36);
                    z = false;
                }
                bf8Var2.W0(z);
                break;
            case 7:
                yj3 yj3Var = (yj3) this.b;
                zj3 zj3Var = (zj3) this.c;
                Long l = (Long) this.d;
                xjb xjbVar = (xjb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (yj3Var == null) {
                    yj3Var = zj3Var.e(l.longValue());
                }
                xjbVar.Y(sjb.c(yj3Var));
                runnable.run();
                break;
            case 8:
                we8 we8Var = (we8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                qkb qkbVar = (qkb) this.e;
                ze8 ze8Var = (ze8) this.f;
                xjb D = xjb.D(activity, we8Var.x.g2);
                d50 d50Var = we8Var.x.q2;
                long j2 = (d50Var == null || (pkbVar = (pkb) d50Var.c) == null) ? 0L : pkbVar.currentPosition;
                kgb n = kgb.n(we8Var.x.s1.f(), we8Var.x.s1.a);
                bf8 bf8Var3 = we8Var.x;
                n.e = bf8Var3.f1;
                TL_stories.StoryItem storyItem3 = bf8Var3.s1.a;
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
                        kgb g = n.g();
                        g.b0 = true;
                        bf8Var = we8Var.x;
                        TL_stories.StoryItem storyItem4 = bf8Var.s1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new bg7(we8Var, storyItem4, storyItem2, b);
                        if (bf8Var.u0()) {
                            bf8 bf8Var4 = we8Var.x;
                            g.J0 = bf8Var4.f1;
                            g.L0 = gj7.u5(bf8Var4.s1.a.media);
                            wdb wdbVar = qkbVar.R0;
                            if (wdbVar instanceof qdb) {
                                g.K0 = ((qdb) wdbVar).E;
                            }
                        }
                        D.S(sjb.d(qkbVar), g, j2);
                        D.U = new ne8(we8Var, b2);
                        D.V = new oe8(we8Var, ze8Var, null == true ? 1 : 0);
                        break;
                    }
                }
                j = 0;
                n.e0 = j;
                kgb g2 = n.g();
                g2.b0 = true;
                bf8Var = we8Var.x;
                TL_stories.StoryItem storyItem42 = bf8Var.s1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new bg7(we8Var, storyItem42, storyItem2, b);
                if (bf8Var.u0()) {
                }
                D.S(sjb.d(qkbVar), g2, j2);
                D.U = new ne8(we8Var, b2);
                D.V = new oe8(we8Var, ze8Var, null == true ? 1 : 0);
                break;
            case 9:
                s sVar = (s) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                nl8 nl8Var2 = (nl8) this.f;
                PhotoViewer photoViewer = sVar.r;
                photoViewer.r4 = null;
                jl8 jl8Var = photoViewer.i0;
                if (jl8Var != null && photoViewer.k0 != null) {
                    jl8Var.setLayerType(0, null);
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
                    ol8 ol8Var = photoViewer.s4;
                    if (ol8Var != null) {
                        ol8Var.a.t0(true, true);
                    }
                    ol8 ol8Var2 = photoViewer.t4;
                    if (ol8Var2 != null && !ol8Var2.s) {
                        ol8Var2.a.t0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.g2) != 3 && i3 != 1 && ((nl8Var = photoViewer.d) == null || !nl8Var.P())) {
                        photoViewer.X0();
                    }
                    ccf ccfVar = photoViewer.J2;
                    if (ccfVar != null && ccfVar.c0() && photoViewer.v1 && !photoViewer.j7.isEmpty()) {
                        photoViewer.C1(photoViewer.J2.S());
                        photoViewer.r1(true);
                    }
                    if (photoViewer.v4) {
                        photoViewer.H0(num.intValue());
                    }
                    if (nl8Var2 != null) {
                        nl8Var2.e();
                        break;
                    }
                }
                break;
            case 10:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                boolean[] zArr = (boolean[]) this.d;
                x0c x0cVar = (x0c) this.e;
                omd omdVar = (omd) this.f;
                if (tL_error5 != null) {
                    privacyControlActivity.T0();
                    break;
                } else {
                    zArr[1] = true;
                    if (x0cVar != null) {
                        x0c x0cVar2 = omdVar.settings;
                        x0cVar.new_noncontact_peers_require_premium = x0cVar2.new_noncontact_peers_require_premium;
                        int i9 = x0cVar2.flags;
                        x0cVar.flags = i9;
                        x0cVar.disallowed_stargifts = x0cVar2.disallowed_stargifts;
                        long j3 = x0cVar2.noncontact_peers_paid_stars;
                        if (j3 > 0) {
                            x0cVar.flags = i9 | 32;
                            x0cVar.noncontact_peers_paid_stars = j3;
                        } else {
                            x0cVar.flags = i9 & (-33);
                            x0cVar.noncontact_peers_paid_stars = 0L;
                        }
                    }
                    if (zArr[0]) {
                        privacyControlActivity.J0();
                    }
                    privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                    break;
                }
            case 11:
                aw8 aw8Var = (aw8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                rzc rzcVar = (rzc) this.d;
                gqb gqbVar = (gqb) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = aw8Var.d;
                if (emb.d(hqb.b, tLObject2)) {
                    n41 Q = u41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, ki6.M0(2131746422, null));
                    Q.j = 5000;
                    Q.j();
                    break;
                } else {
                    if (rzcVar != null) {
                        int i10 = rzcVar.flags2;
                        if (gqbVar == null) {
                            rzcVar.flags2 = i10 & (-33);
                        } else {
                            rzcVar.flags2 = i10 | 32;
                        }
                        rzcVar.birthday = gqbVar;
                        privacyControlActivity2.getMessagesStorage().q2(rzcVar, false);
                    }
                    if (tL_error6 != null && (str = tL_error6.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        if (privacyControlActivity2.getParentActivity() != null) {
                            Activity parentActivity = privacyControlActivity2.getParentActivity();
                            wieVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, parentActivity);
                            alertDialog$Builder.a.V = ki6.M0(2131746418, null);
                            alertDialog$Builder.a.X = ki6.M0(2131746419, null);
                            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        du2.v(null, 2131743328, u41.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                qzc qzcVar = (qzc) this.e;
                ly8 ly8Var = (ly8) this.f;
                RectF rectF = ProfileActivity.o7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ly8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.V = ki6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.X = ki6.a0(null, null, 2131754343, hx2.m(0, qzcVar.first_name, qzcVar.last_name));
                    alertDialog$Builder2.j(ki6.M0(2131747396, null), new e58(ly8Var, (byte) 21));
                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 13:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                g1d g1dVar = (g1d) this.d;
                iz8 iz8Var = (iz8) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.o7;
                if (tLObject3 instanceof j8d) {
                    j8d j8dVar = (j8d) tLObject3;
                    if (profileActivity2.h1 != 0) {
                        profileActivity2.getMessagesController().b2(Long.valueOf(profileActivity2.h1));
                    } else {
                        profileActivity2.getMessagesController().O0(Long.valueOf(profileActivity2.i1));
                    }
                    String str2 = "@" + g1dVar.username;
                    String format = ki6.D0().n0().format(new Date(j8dVar.purchase_date * 1000));
                    String e = ck0.h().e(j8dVar.crypto_amount, j8dVar.crypto_currency);
                    String e2 = ck0.h().e(j8dVar.amount, j8dVar.currency);
                    n41 w = new u41(iz8Var.v1, profileActivity2.D0).w(R.drawable.filled_username, nm.d4(nm.X2(ki6.a0(null, null, 2131750438, str2, format, e, TextUtils.isEmpty(e2) ? "" : ss6.o("(", e2, ")"))), new fw8(profileActivity2, j8dVar, (byte) 7)));
                    zx8 zx8Var = new zx8(profileActivity2, j8dVar, null == true ? 1 : 0);
                    s31 s31Var = w.e;
                    if (s31Var != null) {
                        s31Var.setOnClickListener(zx8Var);
                    }
                    w.k(false);
                    break;
                } else {
                    u41.e0(tL_error7);
                    break;
                }
            case 14:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                String str3 = (String) this.d;
                qzc qzcVar2 = (qzc) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.o7;
                if (tLObject4 instanceof j8d) {
                    bw4.a(profileActivity3.getParentActivity(), 1, str3, qzcVar2, (j8d) tLObject4, profileActivity3.D0);
                    break;
                } else {
                    u41.e0(tL_error8);
                    break;
                }
            case 15:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                rzc rzcVar2 = (rzc) this.d;
                gqb gqbVar2 = (gqb) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity4.Z2(tLObject5, rzcVar2, gqbVar2, tL_error9);
                break;
            case 16:
                s09 s09Var = (s09) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                e eVar2 = s09Var.e;
                if (str4.equals(s09Var.H)) {
                    if (!s09Var.x && (eVar2 instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().u0(false);
                            ((ProfileActivity) eVar2).S.d.setText(ki6.M0(2131745032, null));
                        } catch (Exception e3) {
                            tg4.g(e3, true);
                        }
                    }
                    s09Var.x = true;
                    s09Var.r = arrayList6;
                    s09Var.s = arrayList7;
                    s09Var.n = arrayList8;
                    s09Var.f();
                    if (eVar2 instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().u0(false);
                            break;
                        } catch (Exception e4) {
                            tg4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 17:
                q99 q99Var = (q99) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                p99 p99Var = (p99) this.e;
                xa7 xa7Var = (xa7) this.f;
                int i11 = q99Var.a;
                gj7.w1(i11).q4(arrayList9, true);
                gj7.w1(i11).j4(arrayList10, true);
                p99Var.e = xa7Var;
                if (xa7Var != null) {
                    xa7Var.l(p99Var.a, p99Var.b);
                }
                q99Var.l();
                yv7.f(i11).k(yv7.H1, new Object[0]);
                break;
            case 18:
                q99 q99Var2 = (q99) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList<Integer> arrayList11 = (ArrayList) this.d;
                a3e a3eVar = (a3e) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                if (tLObject6 instanceof rcd) {
                    ArrayList<TLRPC.Message> arrayList12 = ((rcd) tLObject6).messages;
                    arrayList11.clear();
                    int size2 = arrayList12.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        TLRPC.Message message = arrayList12.get(i12);
                        i12++;
                        arrayList11.add(Integer.valueOf(message.id));
                    }
                    a3eVar.id = arrayList11;
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        a3eVar.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(q99Var2.a).sendRequest(a3eVar, null);
                    break;
                } else {
                    tg4.d("received " + tLObject6 + " " + tL_error10 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 19:
                q99 q99Var3 = (q99) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                q99Var3.e = false;
                int i14 = q99Var3.a;
                gj7.w1(i14).q4(arrayList13, true);
                gj7.w1(i14).j4(arrayList14, true);
                ArrayList arrayList16 = q99Var3.b;
                arrayList16.clear();
                arrayList16.addAll(arrayList15);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    q99Var3.i(null, false);
                }
                yv7.f(i14).k(yv7.H1, new Object[0]);
                break;
            case 20:
                ((v9a) this.b).n((View) this.c, Long.valueOf(((nn) this.d).documentId), (TLRPC.Document) this.e, ((f9a) this.f).s, null);
                break;
            case 21:
                daa daaVar = (daa) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                qzc qzcVar3 = (qzc) this.f;
                if (tL_error11 == null) {
                    p3d p3dVar = (p3d) tLObject7;
                    twoStepVerificationActivity.H = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    daaVar.U0(qzcVar3, twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 22:
                oba obaVar = (oba) this.b;
                qzc qzcVar4 = (qzc) this.c;
                String str5 = (String) this.d;
                sb9 sb9Var = (sb9) this.e;
                zrc zrcVar = (zrc) this.f;
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(qzcVar4);
                cca ccaVar = obaVar.b;
                hx2.r(ccaVar.w).i(arrayList17, false);
                new u41(ccaVar, ccaVar.s).Q(R.raw.ic_ban, 36, ki6.a0(null, null, 2131751389, str5)).j();
                sb9Var.a(true, ccaVar.b(zrcVar) ? 1.0f : 0.5f);
                break;
            case 23:
                dda ddaVar = (dda) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                o8c o8cVar = (o8c) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.e;
                r4e r4eVar = (r4e) this.f;
                int i15 = ddaVar.S1;
                e eVar3 = ddaVar.q1;
                if (emb.d(hqb.b, tLObject8)) {
                    ck0 h = ck0.h();
                    Activity parentActivity2 = eVar3.getParentActivity();
                    j5 a = j5.a(i15);
                    fj2 fj2Var = new fj2((byte) 9, false);
                    fj2Var.m0(ddaVar.Y1.g);
                    h.k(parentActivity2, a, o8cVar, Collections.singletonList(fj2Var.r()));
                    break;
                } else if (tL_error12 != null) {
                    qk.c0(i15, tL_error12, eVar3, r4eVar, new Object[0]);
                    break;
                }
                break;
            case 24:
                vfa vfaVar = (vfa) this.b;
                qfa qfaVar = (qfa) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                fcb fcbVar = (fcb) this.f;
                if (((ofa) qfaVar.d.get(0)).f != null) {
                    qfaVar.b();
                } else {
                    vfaVar.I.putAll(hashMap);
                    vfaVar.J.put(str6, qfaVar);
                    vfa vfaVar2 = qfaVar.o;
                    vfaVar2.getNotificationCenter().k(yv7.y1, qfaVar.e);
                    qfaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList18 = qfaVar.d;
                    int size3 = arrayList18.size();
                    for (int i16 = 0; i16 < size3; i16++) {
                        vfaVar2.getFileLoader().k0(false, 67108864, ((ofa) arrayList18.get(i16)).a, true);
                    }
                    vfaVar.getNotificationCenter().k(yv7.x1, str6);
                    fcbVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    tg4.g(th, true);
                    return;
                }
            case 25:
                vfa vfaVar3 = (vfa) this.b;
                hfa hfaVar = (hfa) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                xa7 xa7Var2 = (xa7) this.f;
                hfaVar.l = null;
                hfaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        hfaVar.g = photoSize;
                        hfaVar.h = document2;
                    }
                }
                ArrayList arrayList19 = new ArrayList();
                arrayList19.add(xa7Var2.k);
                vfaVar3.getMessagesStorage().o1(arrayList19, false, true, false, 0, false, xa7Var2.r1 ? 1 : 0, 0L);
                hfaVar.p = true;
                vfaVar3.L(hfaVar, -1);
                vfaVar3.getNotificationCenter().k(51, hfaVar.m.k);
                break;
            case 26:
                vfa vfaVar4 = (vfa) this.b;
                File file2 = (File) this.c;
                nm.h3(new p1a(vfaVar4, vfaVar4.z(file2.toString(), null, false), (xa7) this.d, file2, (hfa) this.e, (String) this.f, (byte) 5));
                break;
            case 27:
                gta gtaVar = (gta) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                xna xnaVar = (xna) this.f;
                ArrayList arrayList20 = gtaVar.b;
                gtaVar.d = false;
                int i17 = gtaVar.a;
                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                if (!(tLObject9 instanceof ezc)) {
                    if (tL_error13 != null) {
                        gtaVar.g("upload error " + tL_error13.text);
                        String str7 = tL_error13.text;
                        if (str7 != null && str7.startsWith("FLOOD_WAIT_")) {
                            gtaVar.f = Math.max(60, Utilities.A(tL_error13.text).intValue()) + currentTime;
                        } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error13.text)) {
                            gtaVar.e = currentTime + 60;
                        }
                    }
                    objArr = false;
                    if (objArr != false && !gtaVar.g) {
                        gtaVar.h = false;
                        for (size = arrayList20.size() - 1; size >= 0; size--) {
                            if (hashSet2.contains(((fta) arrayList20.get(size)).b.event_id)) {
                                arrayList20.remove(size);
                            } else {
                                String str8 = ((fta) arrayList20.get(size)).b.trigger;
                                if (!"foreground".equals(str8) && !"resume".equals(str8) && !"background".equals(str8)) {
                                    gtaVar.h = true;
                                }
                            }
                        }
                        gtaVar.j();
                    }
                    if (xnaVar == null) {
                        xnaVar.run();
                        break;
                    } else if (objArr != false) {
                        gtaVar.l();
                        break;
                    }
                } else {
                    gtaVar.e = 0;
                    gj7.w1(i17).f4((ezc) tLObject9, false);
                }
                objArr = true;
                if (objArr != false) {
                    gtaVar.h = false;
                    while (size >= 0) {
                    }
                    gtaVar.j();
                }
                if (xnaVar == null) {
                }
                break;
            case 28:
                a();
                break;
            default:
                o5b o5bVar = (o5b) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.c;
                jg2 jg2Var = (jg2) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                z4c z4cVar = (z4c) this.f;
                if (tL_error14 != null) {
                    jg2Var.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject10 instanceof yed) {
                        yed yedVar = (yed) tLObject10;
                        yedVar.invoice.recurring = true;
                        gj7.w1(o5bVar.a).q4(yedVar.users, false);
                        mVar = new m(yedVar, z4cVar, null);
                    } else if (tLObject10 instanceof cfd) {
                        mVar = new m((cfd) tLObject10);
                    }
                    if (mVar != null) {
                        mVar.d1 = new saa(jg2Var, (byte) 15);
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
                        jg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ml7(xx7 xx7Var, ArrayList arrayList, xo6 xo6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 2;
        this.b = xx7Var;
        this.c = arrayList;
        this.f = xo6Var;
        this.d = arrayList2;
        this.e = collection;
    }

    public /* synthetic */ ml7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
