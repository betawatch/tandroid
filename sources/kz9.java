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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz9 implements ed, lt6, QuickAckDelegate, jg7, a99, xt2, b99, xj8, ex8, c99, ijb, OnSuccessListener, j3d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kz9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jg7
    public final void A(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                sla slaVar = (sla) obj2;
                e eVar = slaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((ap7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(ep7.K2, Long.valueOf(slaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().b5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                k2c k2cVar = ((u1c) obj2).b;
                k2cVar.getNotificationCenter().n(k2cVar, 4);
                k2cVar.getNotificationCenter().k(4, new Object[0]);
                k2cVar.finishFragment();
                k2cVar.getNotificationCenter().k(ep7.K2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // a99
    public final boolean C(View view) {
        byte b = this.a;
        return false;
    }

    @Override // xj8
    public final void a(TLRPC.MessageMedia messageMedia) {
        bwb bwbVar = (bwb) this.b;
        cv1 cv1Var = (cv1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = bwbVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        bwbVar.H.k.media = messageMedia;
        cv1Var.getSendMessagesHelper().s(bwbVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // xt2
    public final void accept(Object obj) {
        dhb dhbVar = (dhb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        y43 y43Var = (y43) obj;
        chb chbVar = new chb(y43Var.b, w9f.l3(y43Var.a, y43Var.c));
        dhbVar.c.add(chbVar);
        long j = y43Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = dhbVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            dhbVar.g(chbVar);
        }
    }

    @Override // lt6
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((kt6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = yv3.c(((kt6) arrayList.get(i)).a);
                    if (yv3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                jcb jcbVar = (jcb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = jcbVar.M;
                ej6 ej6Var = jcbVar.b;
                dcb dcbVar = jcbVar.y;
                HashMap hashMap = jcbVar.d;
                ArrayList arrayList3 = jcbVar.c;
                ocb ocbVar = jcbVar.a0;
                ex0 ex0Var = ocbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    zbb zbbVar = (zbb) arrayList2.get(i);
                    int i2 = zbbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = zbbVar.q;
                                if (b2 != 0) {
                                    byte b3 = 5;
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                ocbVar.A1 = false;
                                                jcbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = jcbVar.getContext();
                                            int i4 = ocb.X1;
                                            hd hdVar = new hd(3, ocbVar.J0, context2);
                                            hdVar.q(500L);
                                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                                            getgroupcallstreamrtmpurl.live_story = true;
                                            TLRPC.InputPeer inputPeer = ocbVar.m1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            getgroupcallstreamrtmpurl.peer = inputPeer;
                                            ConnectionsManager.getInstance(ocbVar.a).sendRequest(getgroupcallstreamrtmpurl, new qp8(jcbVar, hdVar, getgroupcallstreamrtmpurl, (byte) 23));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = ocbVar.m1;
                                        long m = inputPeer2 != null ? fg3.m(inputPeer2) : pdc.h(ocbVar.a).e();
                                        int i5 = ocb.X1;
                                        gv5 I = gv5.I(jcbVar, ocbVar.J0, view);
                                        I.b(R.drawable.msg_addfolder, sc6.M0(2131744434, null), new bta(jcbVar, m, b3), false);
                                        I.k();
                                        gv5.e(I, ce7.s1(ocbVar.a).O1().A(m, true), ocbVar.u1, false, null, new tw9(jcbVar, I, (byte) 13));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    tcb tcbVar = ocbVar.W1;
                                    if (tcbVar != null) {
                                        tcbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof hnb) {
                            hnb hnbVar = (hnb) view;
                            hnbVar.setChecked(!hnbVar.d());
                            zbbVar.k = hnbVar.d();
                            byte b4 = zbbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        ocbVar.v1 = hnbVar.d();
                                        jcbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = hnbVar.d();
                                    ocbVar.x1 = d;
                                    boolean z = ocbVar.m1 instanceof TLRPC.TL_inputPeerChannel;
                                    kqb kqbVar = ocbVar.J0;
                                    if (d) {
                                        w21 G = new e31(ex0Var, kqbVar).G(R.raw.msg_story_keep, 4, sc6.M0(z ? 2131744353 : 2131744317, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        w21 G2 = new e31(ex0Var, kqbVar).G(R.raw.fire_on, 4, sc6.M0(z ? 2131744354 : 2131744331, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    jcbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = hnbVar.d();
                                ocbVar.w1 = d2;
                                r11 = ocbVar.H1 == 4 ? (byte) 1 : (byte) 0;
                                kqb kqbVar2 = ocbVar.J0;
                                if (!d2) {
                                    w21 G3 = new e31(ex0Var, kqbVar2).G(R.raw.passcode_lock_close, 4, sc6.M0(r11 != 0 ? 2131744329 : 2131744330, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    w21 G4 = new e31(ex0Var, kqbVar2).G(R.raw.ic_save_to_gallery, 4, sc6.M0(r11 != 0 ? 2131744315 : 2131744316, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!zbbVar.n || !ocbVar.z1) {
                        byte b5 = zbbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            ocbVar.H1 = zbbVar.i;
                                            dcbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = zbbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = ocb.X1;
                                                if (ocbVar.K0(chat) > 200) {
                                                    try {
                                                        jcbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ocbVar.J0, jcbVar.getContext());
                                                    String M0 = sc6.M0(2131749140, null);
                                                    hd hdVar2 = alertDialog$Builder.a;
                                                    hdVar2.S = M0;
                                                    hdVar2.U = sc6.M0(2131749139, null);
                                                    b00.u(null, 2131747550, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            ej6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    jcbVar.j(true);
                                                } else {
                                                    TLRPC.Chat M02 = ce7.s1(ocbVar.a).M0(Long.valueOf(j));
                                                    TLRPC.ChatFull N0 = ce7.s1(ocbVar.a).N0(j);
                                                    if (N0 == null || (chatParticipants = N0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || N0.participants.participants.size() < N0.participants_count - 1) {
                                                        hd hdVar3 = jcbVar.H;
                                                        if (hdVar3 != null) {
                                                            hdVar3.dismiss();
                                                            jcbVar.H = null;
                                                        }
                                                        jcbVar.I = j;
                                                        hd hdVar4 = new hd(3, ocbVar.J0, jcbVar.getContext());
                                                        jcbVar.H = hdVar4;
                                                        hdVar4.q(50L);
                                                        rg7 a0 = rg7.a0(ocbVar.a);
                                                        a0.a.c(new h39(jcbVar, M02, a0, j));
                                                    } else {
                                                        jcbVar.e(j, N0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(jcbVar.J)) {
                                                        dcbVar.setText("");
                                                        jcbVar.J = null;
                                                        jcbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = zbbVar.g;
                                                if (user != null) {
                                                    if (jcbVar.a == 0) {
                                                        ocbVar.H1 = 0;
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
                                                        ej6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(jcbVar.J)) {
                                                            dcbVar.setText("");
                                                            jcbVar.J = null;
                                                            jcbVar.h(false);
                                                        }
                                                        ej6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    jcbVar.j(true);
                                                }
                                            }
                                        }
                                        jcbVar.g(true);
                                        jcbVar.f(true);
                                        dcbVar.M = true;
                                        break;
                                    } else {
                                        if (ocbVar.H1 == 4) {
                                            ocbVar.G1 = 4;
                                            ocbVar.l1.F(1);
                                        }
                                        ocbVar.H1 = 4;
                                        jcbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (ocbVar.H1 == 2) {
                                        ocbVar.G1 = 2;
                                        ocbVar.l1.F(1);
                                    }
                                    ocbVar.H1 = 2;
                                    jcbVar.g(true);
                                    break;
                                }
                            } else {
                                if (ocbVar.H1 == 3 || (ocbVar.r1.isEmpty() && ocbVar.s1.isEmpty())) {
                                    ocbVar.G1 = 3;
                                    ocbVar.l1.F(1);
                                }
                                ocbVar.H1 = 3;
                                jcbVar.g(true);
                                break;
                            }
                        } else {
                            if (ocbVar.H1 == 1 || ocbVar.I0().isEmpty()) {
                                ocbVar.G1 = 1;
                                ocbVar.l1.F(1);
                            }
                            ocbVar.H1 = 1;
                            jcbVar.g(true);
                            break;
                        }
                    } else {
                        new vbb(context, ocbVar.a, ocbVar.E1, ocbVar.m1, new bcb(jcbVar, r11), ocbVar.J0).show();
                        break;
                    }
                }
                break;
            case 10:
                ((ThemeActivity) obj2).y0((Context) obj, view, i, f);
                break;
            default:
                efc efcVar = (efc) obj;
                tac G5 = ((hcc) obj2).g3.G(i);
                if (G5 != null) {
                    efcVar.i(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // b99
    public final boolean e(int i, View view) {
        c4c c4cVar;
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
                    nqb nqbVar = (nqb) g0Var.e.get(i);
                    if (nqbVar.a >= 100 && !nqbVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = sc6.M0(2131747516, "OpenInEditor");
                        String M02 = sc6.M0(2131745146, "ShareTheme");
                        TLRPC.TL_theme tL_theme = nqbVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : sc6.M0(2131743790, "ThemeSetUrl"), sc6.M0(2131751443, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        to5 to5Var = new to5(f0Var, nqbVar, g0Var, b2);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.Q = charSequenceArr;
                        hdVar.R = iArr;
                        hdVar.N = to5Var;
                        themeActivity.showDialog(hdVar);
                        hdVar.l(hdVar.O0.size() - 1, pqb.w0(null, pqb.q7, false), pqb.w0(null, pqb.p7, false));
                        break;
                    }
                }
                break;
            default:
                es1 es1Var = (es1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((a3c) ((e3c) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (c4cVar = es1Var.a.g2) != null && c4cVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ex8
    public final void i(qr7 qr7Var) {
        n2c n2cVar = (n2c) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        q2c q2cVar = n2cVar.a;
        q2cVar.e.add(Integer.valueOf(tL_forumTopic.id));
        q2cVar.Y();
    }

    @Override // ijb
    public final Object j() {
        byte b = this.a;
        Object obj = this.c;
        ba0 ba0Var = (ba0) this.b;
        switch (b) {
            case 20:
                Iterable iterable = (Iterable) obj;
                mu9 mu9Var = (mu9) ba0Var.c;
                mu9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    mu9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(mu9.g(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((mu9) ba0Var.i).e(((Integer) r2.getValue()).intValue(), gf6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        jm2 jm2Var = (jm2) this.b;
        d51 d51Var = (d51) this.c;
        yc4.b("wear-auth: /token delivered to " + ((String) jm2Var.e));
        d51Var.setLoading(false);
        izc.d = null;
        nx0 nx0Var = izc.c;
        if (nx0Var != null) {
            nx0Var.dismiss();
            izc.c = null;
        }
    }

    @Override // j3d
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

    @Override // a99
    public final void u(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        boolean z;
        vl5 vl5Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kj3 kj3Var = (kj3) obj2;
                kj3Var.getClass();
                hdVar.dismiss();
                kj3Var.M0.getDownloadController().j((ArrayList) obj);
                kj3Var.S(false);
                break;
            case 3:
                m4a m4aVar = (m4a) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    m4aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    n68 n68Var = new n68((Object) m4aVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.a0 = (byte) 0;
                    twoStepVerificationActivity.c0 = n68Var;
                    S.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 6:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = ot6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(pdc.t0).sendRequest(tL_stickers_deleteStickerSet, new gf2((byte) 9));
                break;
            case 9:
                ((ThemeActivity) obj2).x0((pbb) obj);
                break;
            case 12:
                f0 f0Var = (f0) obj2;
                oqb oqbVar = (oqb) obj;
                f0Var.getClass();
                ce7.s1(oqbVar.F).I4(oqbVar, null, oqbVar == pqb.J, true);
                HashMap hashMap = pqb.H;
                if (oqbVar.b == null) {
                    z = false;
                } else {
                    if (pqb.I == oqbVar) {
                        pqb.t(pqb.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (oqbVar == pqb.J) {
                        pqb.J = (oqb) hashMap.get("Dark Blue");
                    }
                    oqbVar.s();
                    pqb.G.remove(oqbVar);
                    hashMap.remove(oqbVar.a);
                    jqb jqbVar = oqbVar.j0;
                    if (jqbVar != null) {
                        jqbVar.a();
                    }
                    pqb.F.remove(oqbVar);
                    new File(oqbVar.b).delete();
                    pqb.w1(true, false);
                }
                if (z) {
                    vl5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) vl5Var).W(true, true);
                }
                ep7.e().k(ep7.r4, new Object[0]);
                break;
            case 17:
                ((gac) obj2).x0((byte[]) obj);
                break;
            case 22:
                enc encVar = (enc) obj2;
                ((boolean[]) obj)[0] = true;
                encVar.p0 = 17;
                Intent intent = new Intent(encVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", encVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", encVar.a);
                try {
                    encVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    yc4.g(th, true);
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
                hdVar.dismiss();
                wvc wvcVar = new wvc();
                wvcVar.r = !((Boolean) obj).booleanValue();
                ((cwc) obj2).presentFragment(wvcVar);
                break;
            case 25:
                ((fmc) obj2).run();
                ((nx0) obj).dismiss();
                break;
            case 26:
                c cVar = (c) obj;
                m01 g = hdVar.g(i, true, true);
                g.d();
                zvc zvcVar = new zvc((cwc) obj2, g, b2);
                c.P("disableBackupWithoutUpdatingPhrase");
                cVar.A0(new da1((Object) cVar, (Object) new ux1((Object) cVar, (Object) zvcVar, (byte) 29), true, false, (byte) 3));
                break;
            default:
                n01.r((Activity) obj2, Uri.parse((String) obj), true, false);
                break;
        }
    }

    @Override // c99
    public final void f() {
    }

    @Override // ex8
    public final void l() {
    }

    @Override // c99
    public final void h(float f) {
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        eaa eaaVar = (eaa) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        gl.d3(new h8a(eaaVar, message, message.id, (byte) 1));
    }

    private final void b(View view, float f, float f2) {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // c99
    public final boolean d(float f, float f2, int i, View view) {
        hcc hccVar = (hcc) this.b;
        ffc ffcVar = (ffc) this.c;
        tac G = hccVar.g3.G(i);
        if (G == null) {
            return false;
        }
        return ffcVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
