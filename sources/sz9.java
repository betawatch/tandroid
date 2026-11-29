// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.telegram.utils.twidget.w;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz9 implements fe, fu6, QuickAckDelegate, fh7, j99, tu2, k99, hk8, ox8, l99, sjb, OnSuccessListener, t3d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sz9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fh7
    public final void A(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                zla zlaVar = (zla) obj2;
                e eVar = zlaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((kp7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(op7.J2, Long.valueOf(zlaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                u2c u2cVar = ((f2c) obj2).b;
                u2cVar.getNotificationCenter().n(u2cVar, 4);
                u2cVar.getNotificationCenter().k(4, new Object[0]);
                u2cVar.finishFragment();
                u2cVar.getNotificationCenter().k(op7.J2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // hk8
    public final void a(TLRPC.MessageMedia messageMedia) {
        lwb lwbVar = (lwb) this.b;
        zv1 zv1Var = (zv1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = lwbVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        lwbVar.H.k.media = messageMedia;
        zv1Var.getSendMessagesHelper().s(lwbVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // tu2
    public final void accept(Object obj) {
        nhb nhbVar = (nhb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        w53 w53Var = (w53) obj;
        mhb mhbVar = new mhb(w53Var.b, iaf.l3(w53Var.a, w53Var.c));
        nhbVar.c.add(mhbVar);
        long j = w53Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = nhbVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            nhbVar.g(mhbVar);
        }
    }

    @Override // fu6
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((eu6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = uw3.c(((eu6) arrayList.get(i)).a);
                    if (uw3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // k99
    public final boolean d(int i, View view) {
        m4c m4cVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 11:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i >= 0 && i < g0Var.e.size()) {
                    zqb zqbVar = (zqb) g0Var.e.get(i);
                    if (zqbVar.a >= 100 && !zqbVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = nd6.M0(2131747492, "OpenInEditor");
                        String M02 = nd6.M0(2131745122, "ShareTheme");
                        TLRPC.TL_theme tL_theme = zqbVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : nd6.M0(2131743766, "ThemeSetUrl"), nd6.M0(2131751419, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        pp5 pp5Var = new pp5(f0Var, zqbVar, g0Var, b2);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.Q = charSequenceArr;
                        ieVar.R = iArr;
                        ieVar.N = pp5Var;
                        themeActivity.showDialog(ieVar);
                        ieVar.l(ieVar.O0.size() - 1, brb.w0(null, brb.q7, false), brb.w0(null, brb.p7, false));
                        break;
                    }
                }
                break;
            default:
                ct1 ct1Var = (ct1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((k3c) ((o3c) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (m4cVar = ct1Var.a.g2) != null && m4cVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ox8
    public final void e(bs7 bs7Var) {
        x2c x2cVar = (x2c) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        a3c a3cVar = x2cVar.a;
        a3cVar.e.add(Integer.valueOf(tL_forumTopic.id));
        a3cVar.a0();
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                rcb rcbVar = (rcb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = rcbVar.M;
                zj6 zj6Var = rcbVar.b;
                kcb kcbVar = rcbVar.y;
                HashMap hashMap = rcbVar.d;
                ArrayList arrayList3 = rcbVar.c;
                wcb wcbVar = rcbVar.a0;
                dy0 dy0Var = wcbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    gcb gcbVar = (gcb) arrayList2.get(i);
                    int i2 = gcbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = gcbVar.q;
                                if (b2 != 0) {
                                    byte b3 = 5;
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                wcbVar.A1 = false;
                                                rcbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = rcbVar.getContext();
                                            int i4 = wcb.X1;
                                            ie ieVar = new ie(3, wcbVar.J0, context2);
                                            ieVar.q(500L);
                                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                                            getgroupcallstreamrtmpurl.live_story = true;
                                            TLRPC.InputPeer inputPeer = wcbVar.m1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            getgroupcallstreamrtmpurl.peer = inputPeer;
                                            ConnectionsManager.getInstance(wcbVar.a).sendRequest(getgroupcallstreamrtmpurl, new dq8((Object) rcbVar, (Object) ieVar, (Object) getgroupcallstreamrtmpurl, (byte) 22));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = wcbVar.m1;
                                        long m = inputPeer2 != null ? fh3.m(inputPeer2) : aec.h(wcbVar.a).e();
                                        int i5 = wcb.X1;
                                        bw5 G = bw5.G(rcbVar, wcbVar.J0, view);
                                        G.b(R.drawable.msg_addfolder, nd6.M0(2131744410, null), new kta(rcbVar, m, b3), false);
                                        G.j();
                                        bw5.e(G, ye7.t1(wcbVar.a).P1().A(m, true), wcbVar.u1, false, null, new xt9(rcbVar, G, (byte) 14));
                                        G.a0();
                                        break;
                                    }
                                } else {
                                    bdb bdbVar = wcbVar.W1;
                                    if (bdbVar != null) {
                                        bdbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof tnb) {
                            tnb tnbVar = (tnb) view;
                            tnbVar.setChecked(!tnbVar.d());
                            gcbVar.k = tnbVar.d();
                            byte b4 = gcbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        wcbVar.v1 = tnbVar.d();
                                        rcbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = tnbVar.d();
                                    wcbVar.x1 = d;
                                    boolean z = wcbVar.m1 instanceof TLRPC.TL_inputPeerChannel;
                                    wqb wqbVar = wcbVar.J0;
                                    if (d) {
                                        v31 G2 = new d41(dy0Var, wqbVar).G(R.raw.msg_story_keep, 4, nd6.M0(z ? 2131744329 : 2131744293, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    } else {
                                        v31 G3 = new d41(dy0Var, wqbVar).G(R.raw.fire_on, 4, nd6.M0(z ? 2131744330 : 2131744307, null));
                                        G3.j = 5000;
                                        G3.k(true);
                                    }
                                    rcbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = tnbVar.d();
                                wcbVar.w1 = d2;
                                r11 = wcbVar.H1 == 4 ? (byte) 1 : (byte) 0;
                                wqb wqbVar2 = wcbVar.J0;
                                if (!d2) {
                                    v31 G4 = new d41(dy0Var, wqbVar2).G(R.raw.passcode_lock_close, 4, nd6.M0(r11 != 0 ? 2131744305 : 2131744306, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                } else {
                                    v31 G5 = new d41(dy0Var, wqbVar2).G(R.raw.ic_save_to_gallery, 4, nd6.M0(r11 != 0 ? 2131744291 : 2131744292, null));
                                    G5.j = 5000;
                                    G5.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!gcbVar.n || !wcbVar.z1) {
                        byte b5 = gcbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            wcbVar.H1 = gcbVar.i;
                                            kcbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = gcbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = wcb.X1;
                                                if (wcbVar.K0(chat) > 200) {
                                                    try {
                                                        rcbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wcbVar.J0, rcbVar.getContext());
                                                    String M0 = nd6.M0(2131749116, null);
                                                    ie ieVar2 = alertDialog$Builder.a;
                                                    ieVar2.S = M0;
                                                    ieVar2.U = nd6.M0(2131749115, null);
                                                    b10.u(null, 2131747526, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            zj6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    rcbVar.j(true);
                                                } else {
                                                    TLRPC.Chat N0 = ye7.t1(wcbVar.a).N0(Long.valueOf(j));
                                                    TLRPC.ChatFull O0 = ye7.t1(wcbVar.a).O0(j);
                                                    if (O0 == null || (chatParticipants = O0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || O0.participants.participants.size() < O0.participants_count - 1) {
                                                        ie ieVar3 = rcbVar.H;
                                                        if (ieVar3 != null) {
                                                            ieVar3.dismiss();
                                                            rcbVar.H = null;
                                                        }
                                                        rcbVar.I = j;
                                                        ie ieVar4 = new ie(3, wcbVar.J0, rcbVar.getContext());
                                                        rcbVar.H = ieVar4;
                                                        ieVar4.q(50L);
                                                        nh7 a0 = nh7.a0(wcbVar.a);
                                                        a0.a.c(new o39(rcbVar, N0, a0, j));
                                                    } else {
                                                        rcbVar.e(j, O0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(rcbVar.J)) {
                                                        kcbVar.setText("");
                                                        rcbVar.J = null;
                                                        rcbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = gcbVar.g;
                                                if (user != null) {
                                                    if (rcbVar.a == 0) {
                                                        wcbVar.H1 = 0;
                                                    }
                                                    long j2 = user.id;
                                                    HashSet hashSet = new HashSet(arrayList3);
                                                    if (arrayList3.contains(Long.valueOf(j2))) {
                                                        Iterator it = hashMap.entrySet().iterator();
                                                        while (it.hasNext()) {
                                                            Map.Entry entry = (Map.Entry) it.next();
                                                            if (((ArrayList) entry.getValue()).contains(Long.valueOf(j2))) {
                                                                it.remove();
                                                                hashSet.addAll((Collection) entry.getValue());
                                                            }
                                                        }
                                                        hashSet.remove(Long.valueOf(j2));
                                                        zj6Var.k(j2, Boolean.FALSE);
                                                    } else {
                                                        Iterator it2 = hashMap.entrySet().iterator();
                                                        while (it2.hasNext()) {
                                                            Map.Entry entry2 = (Map.Entry) it2.next();
                                                            if (((ArrayList) entry2.getValue()).contains(Long.valueOf(j2))) {
                                                                it2.remove();
                                                                hashSet.addAll((Collection) entry2.getValue());
                                                            }
                                                        }
                                                        hashSet.add(Long.valueOf(j2));
                                                        if (!TextUtils.isEmpty(rcbVar.J)) {
                                                            kcbVar.setText("");
                                                            rcbVar.J = null;
                                                            rcbVar.h(false);
                                                        }
                                                        zj6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    rcbVar.j(true);
                                                }
                                            }
                                        }
                                        rcbVar.g(true);
                                        rcbVar.f(true);
                                        kcbVar.M = true;
                                        break;
                                    } else {
                                        if (wcbVar.H1 == 4) {
                                            wcbVar.G1 = 4;
                                            wcbVar.l1.F(1);
                                        }
                                        wcbVar.H1 = 4;
                                        rcbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (wcbVar.H1 == 2) {
                                        wcbVar.G1 = 2;
                                        wcbVar.l1.F(1);
                                    }
                                    wcbVar.H1 = 2;
                                    rcbVar.g(true);
                                    break;
                                }
                            } else {
                                if (wcbVar.H1 == 3 || (wcbVar.r1.isEmpty() && wcbVar.s1.isEmpty())) {
                                    wcbVar.G1 = 3;
                                    wcbVar.l1.F(1);
                                }
                                wcbVar.H1 = 3;
                                rcbVar.g(true);
                                break;
                            }
                        } else {
                            if (wcbVar.H1 == 1 || wcbVar.I0().isEmpty()) {
                                wcbVar.G1 = 1;
                                wcbVar.l1.F(1);
                            }
                            wcbVar.H1 = 1;
                            rcbVar.g(true);
                            break;
                        }
                    } else {
                        new ccb(context, wcbVar.a, wcbVar.E1, wcbVar.m1, new icb(rcbVar, r11), wcbVar.J0).show();
                        break;
                    }
                }
                break;
            case 10:
                ((ThemeActivity) obj2).z0((Context) obj, view, i, f);
                break;
            default:
                pfc pfcVar = (pfc) obj;
                ebc G6 = ((scc) obj2).g3.G(i);
                if (G6 != null) {
                    pfcVar.m(G6, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // sjb
    public final Object k() {
        byte b = this.a;
        Object obj = this.c;
        bb0 bb0Var = (bb0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                wu9 wu9Var = (wu9) bb0Var.c;
                wu9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    wu9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(wu9.g(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((wu9) bb0Var.i).e(((Integer) r2.getValue()).intValue(), bg6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        hn2 hn2Var = (hn2) this.b;
        c61 c61Var = (c61) this.c;
        fd4.b("wear-auth: /token delivered to " + ((String) hn2Var.e));
        c61Var.setLoading(false);
        szc.d = null;
        my0 my0Var = szc.c;
        if (my0Var != null) {
            my0Var.dismiss();
            szc.c = null;
        }
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // t3d
    public final Object run() {
        w wVar = (w) this.b;
        byte[] bArr = (byte[]) this.c;
        synchronized (wVar) {
            if (bArr != null) {
                if (wVar.d.size() + bArr.length <= 16777216) {
                    wVar.d.write(bArr, 0, bArr.length);
                }
            }
            wVar.d.reset();
            throw new IllegalStateException("Widget engine: argument too large");
        }
        return null;
    }

    @Override // j99
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        boolean z;
        qm5 qm5Var;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hk3 hk3Var = (hk3) obj2;
                hk3Var.getClass();
                ieVar.dismiss();
                hk3Var.M0.getDownloadController().j((ArrayList) obj);
                hk3Var.S(false);
                break;
            case 3:
                u4a u4aVar = (u4a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    u4aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    w68 w68Var = new w68((Object) u4aVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = w68Var;
                    S.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = iu6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(aec.t0).sendRequest(tL_stickers_deleteStickerSet, new dg2((byte) 9));
                break;
            case 9:
                ((ThemeActivity) obj2).y0((wbb) obj);
                break;
            case 12:
                f0 f0Var = (f0) obj2;
                arb arbVar = (arb) obj;
                f0Var.getClass();
                ye7.t1(arbVar.F).J4(arbVar, null, arbVar == brb.J, true);
                HashMap hashMap = brb.H;
                if (arbVar.b == null) {
                    z = false;
                } else {
                    if (brb.I == arbVar) {
                        brb.t(brb.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (arbVar == brb.J) {
                        brb.J = (arb) hashMap.get("Dark Blue");
                    }
                    arbVar.s();
                    brb.G.remove(arbVar);
                    hashMap.remove(arbVar.a);
                    vqb vqbVar = arbVar.j0;
                    if (vqbVar != null) {
                        vqbVar.a();
                    }
                    brb.F.remove(arbVar);
                    new File(arbVar.b).delete();
                    brb.w1(true, false);
                }
                if (z) {
                    qm5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) qm5Var).W(true, true);
                }
                op7.e().k(op7.r4, new Object[0]);
                break;
            case 17:
                ((rac) obj2).y0((byte[]) obj);
                break;
            case 22:
                pnc pncVar = (pnc) obj2;
                ((boolean[]) obj)[0] = true;
                pncVar.p0 = 17;
                Intent intent = new Intent(pncVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", pncVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", pncVar.a);
                try {
                    pncVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
            case 23:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                break;
            case 24:
                ieVar.dismiss();
                gwc gwcVar = new gwc();
                gwcVar.r = !((Boolean) obj).booleanValue();
                ((mwc) obj2).presentFragment(gwcVar);
                break;
            case 25:
                ((xmc) obj2).run();
                ((my0) obj).dismiss();
                break;
            case 26:
                c cVar = (c) obj;
                l11 g = ieVar.g(i, true, true);
                g.d();
                jwc jwcVar = new jwc((mwc) obj2, g, b2);
                c.P("disableBackupWithoutUpdatingPhrase");
                cVar.A0(new db1((Object) cVar, (Object) new i45(cVar, jwcVar, b3), true, false, (byte) 3));
                break;
            default:
                m11.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // l99
    public final void g() {
    }

    @Override // ox8
    public final void j() {
    }

    @Override // l99
    public final void i(float f) {
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        jaa jaaVar = (jaa) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        hm.c3(new o8a(jaaVar, message, message.id, (byte) 1));
    }

    private final void b(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }

    private final void l(View view, float f, float f2) {
    }

    @Override // l99
    public final boolean h(float f, float f2, int i, View view) {
        scc sccVar = (scc) this.b;
        qfc qfcVar = (qfc) this.c;
        ebc G = sccVar.g3.G(i);
        if (G == null) {
            return false;
        }
        return qfcVar.d(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
