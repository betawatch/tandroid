// default package

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5a implements d21, NativeLifecycleLock.NativePointerRunnable, v8a, ve, z47, QuickAckDelegate, ds7, en9, ey2, tj7, fn9, rx8, nb9, zk6, gn9, ozb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m5a(qr8 qr8Var, se4 se4Var, pe4 pe4Var) {
        this.a = (byte) 22;
        this.b = qr8Var;
        this.c = pe4Var;
    }

    @Override // rx8
    public final void a(TLRPC.MessageMedia messageMedia) {
        bwd bwdVar = (bwd) this.b;
        qx1 qx1Var = (qx1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = bwdVar.K.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        bwdVar.K.k.media = messageMedia;
        qx1Var.getSendMessagesHelper().s(bwdVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // ey2
    public final void accept(Object obj) {
        ixb ixbVar = (ixb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        h93 h93Var = (h93) obj;
        hxb hxbVar = new hxb(h93Var.b, yn2.t(h93Var.a, h93Var.c));
        ixbVar.c.add(hxbVar);
        long j = h93Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = ixbVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            ixbVar.g(hxbVar);
        }
    }

    @Override // v8a
    public final Object apply(Object obj) {
        x8a x8aVar = (x8a) this.b;
        ld0 ld0Var = (ld0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        kc0 kc0Var = x8aVar.d;
        ArrayList e = x8aVar.e(sQLiteDatabase, ld0Var, kc0Var.b);
        for (q29 q29Var : q29.values()) {
            if (q29Var != ld0Var.c) {
                int size = kc0Var.b - e.size();
                if (size <= 0) {
                    break;
                }
                e.addAll(x8aVar.e(sQLiteDatabase, ld0Var.b(q29Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < e.size(); i++) {
            sb.append(((yc0) e.get(i)).a);
            if (i < e.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new w8a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = e.listIterator();
        while (listIterator.hasNext()) {
            yc0 yc0Var = (yc0) listIterator.next();
            long j2 = yc0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                ic0 c = yc0Var.c.c();
                for (w8a w8aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(w8aVar.a, w8aVar.b);
                }
                listIterator.set(new yc0(j2, yc0Var.b, c.b()));
            }
        }
        return e;
    }

    @Override // z47
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((y47) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = o24.c(((y47) arrayList.get(i)).a);
                    if (o24.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // d21
    public final void cancel() {
        m8a m8aVar = (m8a) this.b;
        m8aVar.b.removeCallbacks((e8a) this.c);
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 11:
                lsb lsbVar = (lsb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = lsbVar.P;
                dv6 dv6Var = lsbVar.b;
                fsb fsbVar = lsbVar.y;
                HashMap hashMap = lsbVar.d;
                ArrayList arrayList3 = lsbVar.c;
                qsb qsbVar = lsbVar.d0;
                uz0 uz0Var = qsbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    bsb bsbVar = (bsb) arrayList2.get(i);
                    int i2 = bsbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = bsbVar.q;
                                if (b2 != 0) {
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                qsbVar.z1 = false;
                                                lsbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = lsbVar.getContext();
                                            int i4 = qsb.W1;
                                            df dfVar = new df(3, qsbVar.K0, context2);
                                            dfVar.r(500L);
                                            ved vedVar = new ved();
                                            vedVar.live_story = true;
                                            TLRPC.InputPeer inputPeer = qsbVar.l1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            vedVar.peer = inputPeer;
                                            ConnectionsManager.getInstance(qsbVar.a).sendRequest(vedVar, new l39(lsbVar, dfVar, vedVar, (byte) 24));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = qsbVar.l1;
                                        long m = inputPeer2 != null ? cm3.m(inputPeer2) : aee.h(qsbVar.a).e();
                                        int i5 = qsb.W1;
                                        w66 I = w66.I(lsbVar, qsbVar.K0, view);
                                        I.b(R.drawable.msg_addfolder, oo6.M0(2131744238, null), new f6a(lsbVar, m, (byte) 8), false);
                                        I.k();
                                        w66.e(I, wp7.w1(qsbVar.a).S1().A(m, true), qsbVar.t1, false, null, new qt9(lsbVar, I, (byte) 22));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    vsb vsbVar = qsbVar.V1;
                                    if (vsbVar != null) {
                                        vsbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof ymd) {
                            ymd ymdVar = (ymd) view;
                            ymdVar.setChecked(!ymdVar.d());
                            bsbVar.k = ymdVar.d();
                            byte b3 = bsbVar.c;
                            if (b3 != 0) {
                                if (b3 != 1) {
                                    if (b3 == 2) {
                                        qsbVar.u1 = ymdVar.d();
                                        lsbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = ymdVar.d();
                                    qsbVar.w1 = d;
                                    boolean z = qsbVar.l1 instanceof TLRPC.TL_inputPeerChannel;
                                    bqd bqdVar = qsbVar.K0;
                                    if (d) {
                                        p51 G = new w51(uz0Var, bqdVar).G(R.raw.msg_story_keep, 4, oo6.M0(z ? 2131744157 : 2131744121, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        p51 G2 = new w51(uz0Var, bqdVar).G(R.raw.fire_on, 4, oo6.M0(z ? 2131744158 : 2131744135, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    lsbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = ymdVar.d();
                                qsbVar.v1 = d2;
                                r11 = qsbVar.G1 == 4 ? (byte) 1 : (byte) 0;
                                bqd bqdVar2 = qsbVar.K0;
                                if (!d2) {
                                    p51 G3 = new w51(uz0Var, bqdVar2).G(R.raw.passcode_lock_close, 4, oo6.M0(r11 != 0 ? 2131744133 : 2131744134, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    p51 G4 = new w51(uz0Var, bqdVar2).G(R.raw.ic_save_to_gallery, 4, oo6.M0(r11 != 0 ? 2131744119 : 2131744120, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!bsbVar.n || !qsbVar.y1) {
                        byte b4 = bsbVar.i;
                        if (b4 != 1) {
                            if (b4 != 3) {
                                if (b4 != 2) {
                                    if (b4 != 4) {
                                        if (b4 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            qsbVar.G1 = bsbVar.i;
                                            fsbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = bsbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = qsb.W1;
                                                if (qsbVar.F0(chat) > 200) {
                                                    try {
                                                        lsbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qsbVar.K0, lsbVar.getContext());
                                                    String M0 = oo6.M0(2131749036, null);
                                                    df dfVar2 = alertDialog$Builder.a;
                                                    dfVar2.V = M0;
                                                    dfVar2.X = oo6.M0(2131749035, null);
                                                    w50.v(null, 2131747396, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            dv6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    lsbVar.j(true);
                                                } else {
                                                    TLRPC.Chat O0 = wp7.w1(qsbVar.a).O0(Long.valueOf(j));
                                                    TLRPC.ChatFull P0 = wp7.w1(qsbVar.a).P0(j);
                                                    if (P0 == null || (chatParticipants = P0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || P0.participants.participants.size() < P0.participants_count - 1) {
                                                        df dfVar3 = lsbVar.K;
                                                        if (dfVar3 != null) {
                                                            dfVar3.dismiss();
                                                            lsbVar.K = null;
                                                        }
                                                        lsbVar.L = j;
                                                        df dfVar4 = new df(3, qsbVar.K0, lsbVar.getContext());
                                                        lsbVar.K = dfVar4;
                                                        dfVar4.r(50L);
                                                        ms7 b0 = ms7.b0(qsbVar.a);
                                                        b0.a.b(new oh9(lsbVar, O0, b0, j));
                                                    } else {
                                                        lsbVar.e(j, P0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(lsbVar.M)) {
                                                        fsbVar.setText("");
                                                        lsbVar.M = null;
                                                        lsbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = bsbVar.g;
                                                if (user != null) {
                                                    if (lsbVar.a == 0) {
                                                        qsbVar.G1 = 0;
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
                                                        dv6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(lsbVar.M)) {
                                                            fsbVar.setText("");
                                                            lsbVar.M = null;
                                                            lsbVar.h(false);
                                                        }
                                                        dv6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    lsbVar.j(true);
                                                }
                                            }
                                        }
                                        lsbVar.g(true);
                                        lsbVar.f(true);
                                        fsbVar.P = true;
                                        break;
                                    } else {
                                        if (qsbVar.G1 == 4) {
                                            qsbVar.F1 = 4;
                                            qsbVar.k1.E(1);
                                        }
                                        qsbVar.G1 = 4;
                                        lsbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (qsbVar.G1 == 2) {
                                        qsbVar.F1 = 2;
                                        qsbVar.k1.E(1);
                                    }
                                    qsbVar.G1 = 2;
                                    lsbVar.g(true);
                                    break;
                                }
                            } else {
                                if (qsbVar.G1 == 3 || (qsbVar.q1.isEmpty() && qsbVar.r1.isEmpty())) {
                                    qsbVar.F1 = 3;
                                    qsbVar.k1.E(1);
                                }
                                qsbVar.G1 = 3;
                                lsbVar.g(true);
                                break;
                            }
                        } else {
                            if (qsbVar.G1 == 1 || qsbVar.D0().isEmpty()) {
                                qsbVar.F1 = 1;
                                qsbVar.k1.E(1);
                            }
                            qsbVar.G1 = 1;
                            lsbVar.g(true);
                            break;
                        }
                    } else {
                        new xrb(context, qsbVar.a, qsbVar.D1, qsbVar.l1, new dsb(lsbVar, r11), qsbVar.K0).show();
                        break;
                    }
                }
                break;
            case 14:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                break;
            default:
                cge cgeVar = (cge) obj;
                zae G5 = ((qce) obj2).j3.G(i);
                if (G5 != null) {
                    cgeVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        z3e z3eVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 16:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i >= 0 && i < g0Var.e.size()) {
                    dqd dqdVar = (dqd) g0Var.e.get(i);
                    if (dqdVar.a >= 100 && !dqdVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = oo6.M0(2131747362, "OpenInEditor");
                        String M02 = oo6.M0(2131744982, "ShareTheme");
                        TLRPC.TL_theme tL_theme = dqdVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : oo6.M0(2131743594, "ThemeSetUrl"), oo6.M0(2131751409, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        xz5 xz5Var = new xz5(f0Var, dqdVar, g0Var, b2);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.T = charSequenceArr;
                        dfVar.U = iArr;
                        dfVar.Q = xz5Var;
                        themeActivity.showDialog(dfVar);
                        dfVar.m(dfVar.O0.size() - 1, fqd.v0(null, fqd.k7, false), fqd.v0(null, fqd.j7, false));
                        break;
                    }
                }
                break;
            default:
                su1 su1Var = (su1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((w2e) ((a3e) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (z3eVar = su1Var.a.k2) != null && z3eVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ozb
    public final Object f() {
        byte b = this.a;
        Object obj = this.c;
        tc0 tc0Var = (tc0) this.b;
        switch (b) {
            case 26:
                Iterable iterable = (Iterable) obj;
                x8a x8aVar = (x8a) tc0Var.c;
                x8aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    x8aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(x8a.j(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((x8a) tc0Var.i).f(((Integer) r2.getValue()).intValue(), dr6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // nb9
    public final void i(c58 c58Var) {
        k2e k2eVar = (k2e) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        n2e n2eVar = k2eVar.a;
        n2eVar.e.add(Integer.valueOf(tL_forumTopic.id));
        n2eVar.i0();
    }

    @Override // zk6
    public final void invoke(Object obj) {
        qr8 qr8Var = (qr8) this.b;
        pe4 pe4Var = (pe4) this.c;
        g4a g4aVar = (g4a) obj;
        ((q5e) qr8Var.b).p.getClass();
        g4aVar.getClass();
        lk4.g(pe4Var, true);
        g4aVar.b.countDown();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        boolean z;
        ww5 ww5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                fp3 fp3Var = (fp3) obj2;
                fp3Var.getClass();
                dfVar.dismiss();
                fp3Var.P0.getDownloadController().j((ArrayList) obj);
                fp3Var.R(false);
                break;
            case 7:
                fja fjaVar = (fja) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    fjaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    ek8 ek8Var = new ek8((Object) fjaVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = ek8Var;
                    T.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 10:
                ((Runnable) obj2).run();
                mgd mgdVar = new mgd();
                mgdVar.stickerset = c57.c0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(aee.w0).sendRequest(mgdVar, new bj2((byte) 9));
                break;
            case 13:
                ((ThemeActivity) obj2).G0((yob) obj);
                break;
            case 17:
                f0 f0Var = (f0) obj2;
                eqd eqdVar = (eqd) obj;
                f0Var.getClass();
                wp7.w1(eqdVar.I).P4(eqdVar, null, eqdVar == fqd.J, true);
                HashMap hashMap = fqd.H;
                if (eqdVar.b == null) {
                    z = false;
                } else {
                    if (fqd.I == eqdVar) {
                        fqd.q(fqd.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (eqdVar == fqd.J) {
                        fqd.J = (eqd) hashMap.get("Dark Blue");
                    }
                    eqdVar.s();
                    fqd.G.remove(eqdVar);
                    hashMap.remove(eqdVar.a);
                    aqd aqdVar = eqdVar.m0;
                    if (aqdVar != null) {
                        aqdVar.a();
                    }
                    fqd.F.remove(eqdVar);
                    new File(eqdVar.b).delete();
                    fqd.x1(true, false);
                }
                if (z) {
                    ww5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) ww5Var).W(true, true);
                }
                q28.e().k(q28.x4, new Object[0]);
                break;
            case 23:
                ((mae) obj2).A0((byte[]) obj);
                break;
            case 28:
                Runnable runnable = (Runnable) obj;
                vvd vvdVar = ((efe) obj2).n;
                if (vvdVar != null) {
                    vvdVar.run();
                }
                runnable.run();
                break;
            default:
                jpe jpeVar = (jpe) obj2;
                ((boolean[]) obj)[0] = true;
                jpeVar.s0 = 17;
                Intent intent = new Intent(jpeVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", jpeVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", jpeVar.a);
                try {
                    jpeVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    lk4.g(th, true);
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ds7
    public final void p(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                t0b t0bVar = (t0b) obj2;
                e eVar = t0bVar.k1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((m28) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(q28.L2, Long.valueOf(t0bVar.c1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().i5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                h2e h2eVar = ((t1e) obj2).b;
                h2eVar.getNotificationCenter().n(h2eVar, 4);
                h2eVar.getNotificationCenter().k(4, new Object[0]);
                h2eVar.finishFragment();
                h2eVar.getNotificationCenter().k(q28.L2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        xoa xoaVar = (xoa) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        an.h3(new xma(xoaVar, message, message.id, (byte) 1));
    }

    @Override // en9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ m5a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override // gn9
    public final void g() {
    }

    @Override // nb9
    public final void m() {
    }

    @Override // gn9
    public final void j(float f) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // gn9
    public final boolean d(float f, float f2, int i, View view) {
        qce qceVar = (qce) this.b;
        dge dgeVar = (dge) this.c;
        zae G = qceVar.j3.G(i);
        if (G == null) {
            return false;
        }
        return dgeVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
