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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k2a implements nd, fw6, QuickAckDelegate, gj7, bc9, lv2, cc9, bn8, j09, dc9, omb, OnSuccessListener, e7d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k2a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // bn8
    public final void a(TLRPC.MessageMedia messageMedia) {
        izb izbVar = (izb) this.b;
        cw1 cw1Var = (cw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = izbVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        izbVar.H.k.media = messageMedia;
        cw1Var.getSendMessagesHelper().s(izbVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // lv2
    public final void accept(Object obj) {
        jkb jkbVar = (jkb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        p63 p63Var = (p63) obj;
        ikb ikbVar = new ikb(p63Var.b, qdf.l3(p63Var.a, p63Var.c));
        jkbVar.c.add(ikbVar);
        long j = p63Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = jkbVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            jkbVar.g(ikbVar);
        }
    }

    @Override // fw6
    public final void b(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((ew6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = tx3.c(((ew6) arrayList.get(i)).a);
                    if (tx3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        j7c j7cVar;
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
                    utb utbVar = (utb) g0Var.e.get(i);
                    if (utbVar.a >= 100 && !utbVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = qf6.M0(2131747511, "OpenInEditor");
                        String M02 = qf6.M0(2131745138, "ShareTheme");
                        TLRPC.TL_theme tL_theme = utbVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : qf6.M0(2131743781, "ThemeSetUrl"), qf6.M0(2131751443, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        pr5 pr5Var = new pr5(f0Var, utbVar, g0Var, b2);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.Q = charSequenceArr;
                        qdVar.R = iArr;
                        qdVar.N = pr5Var;
                        themeActivity.showDialog(qdVar);
                        qdVar.l(qdVar.O0.size() - 1, wtb.w0(null, wtb.q7, false), wtb.w0(null, wtb.p7, false));
                        break;
                    }
                }
                break;
            default:
                dt1 dt1Var = (dt1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((h6c) ((l6c) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (j7cVar = dt1Var.a.g2) != null && j7cVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // j09
    public final void e(tu7 tu7Var) {
        u5c u5cVar = (u5c) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        x5c x5cVar = u5cVar.a;
        x5cVar.e.add(Integer.valueOf(tL_forumTopic.id));
        x5cVar.a0();
    }

    @Override // bc9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                nfb nfbVar = (nfb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = nfbVar.M;
                bm6 bm6Var = nfbVar.b;
                gfb gfbVar = nfbVar.y;
                HashMap hashMap = nfbVar.d;
                ArrayList arrayList3 = nfbVar.c;
                sfb sfbVar = nfbVar.a0;
                cy0 cy0Var = sfbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    cfb cfbVar = (cfb) arrayList2.get(i);
                    int i2 = cfbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = cfbVar.q;
                                if (b2 != 0) {
                                    byte b3 = 5;
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                sfbVar.w1 = false;
                                                nfbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = nfbVar.getContext();
                                            int i4 = sfb.T1;
                                            qd qdVar = new qd(3, sfbVar.H0, context2);
                                            qdVar.q(500L);
                                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                                            getgroupcallstreamrtmpurl.live_story = true;
                                            TLRPC.InputPeer inputPeer = sfbVar.i1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            getgroupcallstreamrtmpurl.peer = inputPeer;
                                            ConnectionsManager.getInstance(sfbVar.a).sendRequest(getgroupcallstreamrtmpurl, new ts8(nfbVar, qdVar, getgroupcallstreamrtmpurl, (byte) 23));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = sfbVar.i1;
                                        long m = inputPeer2 != null ? vh3.m(inputPeer2) : ygc.h(sfbVar.a).e();
                                        int i5 = sfb.T1;
                                        dy5 I = dy5.I(nfbVar, sfbVar.H0, view);
                                        I.b(R.drawable.msg_addfolder, qf6.M0(2131744425, null), new hwa(nfbVar, m, b3), false);
                                        I.k();
                                        dy5.e(I, ah7.s1(sfbVar.a).O1().A(m, true), sfbVar.q1, false, null, new pw9(nfbVar, I, (byte) 14));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    xfb xfbVar = sfbVar.S1;
                                    if (xfbVar != null) {
                                        xfbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof qqb) {
                            qqb qqbVar = (qqb) view;
                            qqbVar.setChecked(!qqbVar.d());
                            cfbVar.k = qqbVar.d();
                            byte b4 = cfbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        sfbVar.r1 = qqbVar.d();
                                        nfbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = qqbVar.d();
                                    sfbVar.t1 = d;
                                    boolean z = sfbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                    stb stbVar = sfbVar.H0;
                                    if (d) {
                                        u31 G = new c41(cy0Var, stbVar).G(R.raw.msg_story_keep, 4, qf6.M0(z ? 2131744344 : 2131744308, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        u31 G2 = new c41(cy0Var, stbVar).G(R.raw.fire_on, 4, qf6.M0(z ? 2131744345 : 2131744322, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    nfbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = qqbVar.d();
                                sfbVar.s1 = d2;
                                r11 = sfbVar.D1 == 4 ? (byte) 1 : (byte) 0;
                                stb stbVar2 = sfbVar.H0;
                                if (!d2) {
                                    u31 G3 = new c41(cy0Var, stbVar2).G(R.raw.passcode_lock_close, 4, qf6.M0(r11 != 0 ? 2131744320 : 2131744321, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    u31 G4 = new c41(cy0Var, stbVar2).G(R.raw.ic_save_to_gallery, 4, qf6.M0(r11 != 0 ? 2131744306 : 2131744307, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!cfbVar.n || !sfbVar.v1) {
                        byte b5 = cfbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            sfbVar.D1 = cfbVar.i;
                                            gfbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = cfbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = sfb.T1;
                                                if (sfbVar.E0(chat) > 200) {
                                                    try {
                                                        nfbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sfbVar.H0, nfbVar.getContext());
                                                    String M0 = qf6.M0(2131749140, null);
                                                    qd qdVar2 = alertDialog$Builder.a;
                                                    qdVar2.S = M0;
                                                    qdVar2.U = qf6.M0(2131749139, null);
                                                    a10.u(null, 2131747545, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            bm6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    nfbVar.j(true);
                                                } else {
                                                    TLRPC.Chat M02 = ah7.s1(sfbVar.a).M0(Long.valueOf(j));
                                                    TLRPC.ChatFull N0 = ah7.s1(sfbVar.a).N0(j);
                                                    if (N0 == null || (chatParticipants = N0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || N0.participants.participants.size() < N0.participants_count - 1) {
                                                        qd qdVar3 = nfbVar.H;
                                                        if (qdVar3 != null) {
                                                            qdVar3.dismiss();
                                                            nfbVar.H = null;
                                                        }
                                                        nfbVar.I = j;
                                                        qd qdVar4 = new qd(3, sfbVar.H0, nfbVar.getContext());
                                                        nfbVar.H = qdVar4;
                                                        qdVar4.q(50L);
                                                        pj7 a0 = pj7.a0(sfbVar.a);
                                                        a0.a.b(new j69(nfbVar, M02, a0, j));
                                                    } else {
                                                        nfbVar.e(j, N0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(nfbVar.J)) {
                                                        gfbVar.setText("");
                                                        nfbVar.J = null;
                                                        nfbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = cfbVar.g;
                                                if (user != null) {
                                                    if (nfbVar.a == 0) {
                                                        sfbVar.D1 = 0;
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
                                                        bm6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(nfbVar.J)) {
                                                            gfbVar.setText("");
                                                            nfbVar.J = null;
                                                            nfbVar.h(false);
                                                        }
                                                        bm6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    nfbVar.j(true);
                                                }
                                            }
                                        }
                                        nfbVar.g(true);
                                        nfbVar.f(true);
                                        gfbVar.M = true;
                                        break;
                                    } else {
                                        if (sfbVar.D1 == 4) {
                                            sfbVar.C1 = 4;
                                            sfbVar.h1.D(1);
                                        }
                                        sfbVar.D1 = 4;
                                        nfbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (sfbVar.D1 == 2) {
                                        sfbVar.C1 = 2;
                                        sfbVar.h1.D(1);
                                    }
                                    sfbVar.D1 = 2;
                                    nfbVar.g(true);
                                    break;
                                }
                            } else {
                                if (sfbVar.D1 == 3 || (sfbVar.n1.isEmpty() && sfbVar.o1.isEmpty())) {
                                    sfbVar.C1 = 3;
                                    sfbVar.h1.D(1);
                                }
                                sfbVar.D1 = 3;
                                nfbVar.g(true);
                                break;
                            }
                        } else {
                            if (sfbVar.D1 == 1 || sfbVar.C0().isEmpty()) {
                                sfbVar.C1 = 1;
                                sfbVar.h1.D(1);
                            }
                            sfbVar.D1 = 1;
                            nfbVar.g(true);
                            break;
                        }
                    } else {
                        new yeb(context, sfbVar.a, sfbVar.A1, sfbVar.i1, new efb(nfbVar, r11), sfbVar.H0).show();
                        break;
                    }
                }
                break;
            case 10:
                ((ThemeActivity) obj2).z0((Context) obj, view, i, f);
                break;
            default:
                oic oicVar = (oic) obj;
                cec G5 = ((qfc) obj2).g3.G(i);
                if (G5 != null) {
                    oicVar.f(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gj7
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                uoa uoaVar = (uoa) obj2;
                e eVar = uoaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((as7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(es7.J2, Long.valueOf(uoaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                r5c r5cVar = ((c5c) obj2).b;
                r5cVar.getNotificationCenter().n(r5cVar, 4);
                r5cVar.getNotificationCenter().k(4, new Object[0]);
                r5cVar.finishFragment();
                r5cVar.getNotificationCenter().k(es7.J2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // omb
    public final Object m() {
        byte b = this.a;
        Object obj = this.c;
        za0 za0Var = (za0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                nx9 nx9Var = (nx9) za0Var.c;
                nx9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    nx9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(nx9.g(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((nx9) za0Var.i).e(((Integer) r2.getValue()).intValue(), ei6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        boolean z;
        so5 so5Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                zk3 zk3Var = (zk3) obj2;
                zk3Var.getClass();
                qdVar.dismiss();
                zk3Var.M0.getDownloadController().j((ArrayList) obj);
                zk3Var.Q(false);
                break;
            case 3:
                n7a n7aVar = (n7a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    n7aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    o98 o98Var = new o98((Object) n7aVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = o98Var;
                    S.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = iw6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_stickers_deleteStickerSet, new og2((byte) 9));
                break;
            case 9:
                ((ThemeActivity) obj2).y0((ieb) obj);
                break;
            case 12:
                f0 f0Var = (f0) obj2;
                vtb vtbVar = (vtb) obj;
                f0Var.getClass();
                ah7.s1(vtbVar.F).J4(vtbVar, null, vtbVar == wtb.J, true);
                HashMap hashMap = wtb.H;
                if (vtbVar.b == null) {
                    z = false;
                } else {
                    if (wtb.I == vtbVar) {
                        wtb.t(wtb.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (vtbVar == wtb.J) {
                        wtb.J = (vtb) hashMap.get("Dark Blue");
                    }
                    vtbVar.s();
                    wtb.G.remove(vtbVar);
                    hashMap.remove(vtbVar.a);
                    rtb rtbVar = vtbVar.j0;
                    if (rtbVar != null) {
                        rtbVar.a();
                    }
                    wtb.F.remove(vtbVar);
                    new File(vtbVar.b).delete();
                    wtb.w1(true, false);
                }
                if (z) {
                    so5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) so5Var).W(true, true);
                }
                es7.e().k(es7.r4, new Object[0]);
                break;
            case 17:
                ((pdc) obj2).y0((byte[]) obj);
                break;
            case 22:
                qqc qqcVar = (qqc) obj2;
                ((boolean[]) obj)[0] = true;
                qqcVar.p0 = 17;
                Intent intent = new Intent(qqcVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", qqcVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", qqcVar.a);
                try {
                    qqcVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    ve4.g(th, true);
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
                qdVar.dismiss();
                hzc hzcVar = new hzc();
                hzcVar.r = !((Boolean) obj).booleanValue();
                ((nzc) obj2).presentFragment(hzcVar);
                break;
            case 25:
                ((jmc) obj2).run();
                ((ly0) obj).dismiss();
                break;
            case 26:
                c cVar = (c) obj;
                k11 g = qdVar.g(i, true, true);
                g.d();
                kzc kzcVar = new kzc((nzc) obj2, g, b2);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.D0(new cb1((Object) cVar, (Object) new uy1((Object) cVar, (Object) kzcVar, (byte) 29), true, false, (byte) 3));
                break;
            default:
                l11.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        sn2 sn2Var = (sn2) this.b;
        b61 b61Var = (b61) this.c;
        ve4.b("wear-auth: /token delivered to " + ((String) sn2Var.e));
        b61Var.setLoading(false);
        b3d.d = null;
        ly0 ly0Var = b3d.c;
        if (ly0Var != null) {
            ly0Var.dismiss();
            b3d.c = null;
        }
    }

    @Override // e7d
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

    @Override // j09
    public final void f() {
    }

    @Override // dc9
    public final void g() {
    }

    @Override // dc9
    public final void l(float f) {
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        dda ddaVar = (dda) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        pl.e3(new hba(ddaVar, message, message.id, (byte) 1));
    }

    private final void d(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // dc9
    public final boolean h(float f, float f2, int i, View view) {
        qfc qfcVar = (qfc) this.b;
        pic picVar = (pic) this.c;
        cec G = qfcVar.g3.G(i);
        if (G == null) {
            return false;
        }
        return picVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
