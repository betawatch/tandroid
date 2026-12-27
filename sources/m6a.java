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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m6a implements e21, NativeLifecycleLock.NativePointerRunnable, u9a, ve, n57, QuickAckDelegate, rs7, do9, fy2, hk7, eo9, ry8, mc9, bl6, fo9, v0c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m6a(qs8 qs8Var, te4 te4Var, qe4 qe4Var) {
        this.a = (byte) 22;
        this.b = qs8Var;
        this.c = qe4Var;
    }

    @Override // ry8
    public final void a(TLRPC.MessageMedia messageMedia) {
        nxd nxdVar = (nxd) this.b;
        rx1 rx1Var = (rx1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = nxdVar.K.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        nxdVar.K.k.media = messageMedia;
        rx1Var.getSendMessagesHelper().s(nxdVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // fy2
    public final void accept(Object obj) {
        oyb oybVar = (oyb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        i93 i93Var = (i93) obj;
        nyb nybVar = new nyb(i93Var.b, zn2.t(i93Var.a, i93Var.c));
        oybVar.c.add(nybVar);
        long j = i93Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = oybVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            oybVar.g(nybVar);
        }
    }

    @Override // u9a
    public final Object apply(Object obj) {
        w9a w9aVar = (w9a) this.b;
        ld0 ld0Var = (ld0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        kc0 kc0Var = w9aVar.d;
        ArrayList e = w9aVar.e(sQLiteDatabase, ld0Var, kc0Var.b);
        for (q39 q39Var : q39.values()) {
            if (q39Var != ld0Var.c) {
                int size = kc0Var.b - e.size();
                if (size <= 0) {
                    break;
                }
                e.addAll(w9aVar.e(sQLiteDatabase, ld0Var.b(q39Var), size));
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
                set.add(new v9a(query.getString(1), query.getString(2)));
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
                for (v9a v9aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(v9aVar.a, v9aVar.b);
                }
                listIterator.set(new yc0(j2, yc0Var.b, c.b()));
            }
        }
        return e;
    }

    @Override // n57
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((m57) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = p24.c(((m57) arrayList.get(i)).a);
                    if (p24.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // e21
    public final void cancel() {
        l9a l9aVar = (l9a) this.b;
        l9aVar.b.removeCallbacks((d9a) this.c);
    }

    @Override // do9
    public final void d(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 11:
                ktb ktbVar = (ktb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = ktbVar.P;
                fv6 fv6Var = ktbVar.b;
                etb etbVar = ktbVar.y;
                HashMap hashMap = ktbVar.d;
                ArrayList arrayList3 = ktbVar.c;
                ptb ptbVar = ktbVar.d0;
                uz0 uz0Var = ptbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    atb atbVar = (atb) arrayList2.get(i);
                    int i2 = atbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            byte b2 = 9;
                            if (i2 == 9) {
                                byte b3 = atbVar.q;
                                if (b3 != 0) {
                                    if (b3 != 1) {
                                        if (b3 != 5) {
                                            if (b3 == 6) {
                                                ptbVar.z1 = false;
                                                ktbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = ktbVar.getContext();
                                            int i4 = ptb.W1;
                                            df dfVar = new df(3, ptbVar.K0, context2);
                                            dfVar.r(500L);
                                            fgd fgdVar = new fgd();
                                            fgdVar.live_story = true;
                                            TLRPC.InputPeer inputPeer = ptbVar.l1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            fgdVar.peer = inputPeer;
                                            ConnectionsManager.getInstance(ptbVar.a).sendRequest(fgdVar, new ui8((Object) ktbVar, (Object) dfVar, (Object) fgdVar, (byte) 27));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = ptbVar.l1;
                                        long m = inputPeer2 != null ? dm3.m(inputPeer2) : mfe.h(ptbVar.a).e();
                                        int i5 = ptb.W1;
                                        y66 I = y66.I(ktbVar, ptbVar.K0, view);
                                        I.b(R.drawable.msg_addfolder, qo6.M0(2131744238, null), new l6a(ktbVar, m, b2), false);
                                        I.k();
                                        y66.e(I, kq7.w1(ptbVar.a).S1().A(m, true), ptbVar.t1, false, null, new pu9(ktbVar, I, (byte) 22));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    utb utbVar = ptbVar.V1;
                                    if (utbVar != null) {
                                        utbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof hod) {
                            hod hodVar = (hod) view;
                            hodVar.setChecked(!hodVar.d());
                            atbVar.k = hodVar.d();
                            byte b4 = atbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        ptbVar.u1 = hodVar.d();
                                        ktbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = hodVar.d();
                                    ptbVar.w1 = d;
                                    boolean z = ptbVar.l1 instanceof TLRPC.TL_inputPeerChannel;
                                    krd krdVar = ptbVar.K0;
                                    if (d) {
                                        q51 G = new x51(uz0Var, krdVar).G(R.raw.msg_story_keep, 4, qo6.M0(z ? 2131744157 : 2131744121, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        q51 G2 = new x51(uz0Var, krdVar).G(R.raw.fire_on, 4, qo6.M0(z ? 2131744158 : 2131744135, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    ktbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = hodVar.d();
                                ptbVar.v1 = d2;
                                r11 = ptbVar.G1 == 4 ? (byte) 1 : (byte) 0;
                                krd krdVar2 = ptbVar.K0;
                                if (!d2) {
                                    q51 G3 = new x51(uz0Var, krdVar2).G(R.raw.passcode_lock_close, 4, qo6.M0(r11 != 0 ? 2131744133 : 2131744134, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    q51 G4 = new x51(uz0Var, krdVar2).G(R.raw.ic_save_to_gallery, 4, qo6.M0(r11 != 0 ? 2131744119 : 2131744120, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!atbVar.n || !ptbVar.y1) {
                        byte b5 = atbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            ptbVar.G1 = atbVar.i;
                                            etbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = atbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = ptb.W1;
                                                if (ptbVar.F0(chat) > 200) {
                                                    try {
                                                        ktbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ptbVar.K0, ktbVar.getContext());
                                                    String M0 = qo6.M0(2131749036, null);
                                                    df dfVar2 = alertDialog$Builder.a;
                                                    dfVar2.V = M0;
                                                    dfVar2.X = qo6.M0(2131749035, null);
                                                    w50.v(null, 2131747396, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            fv6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    ktbVar.j(true);
                                                } else {
                                                    TLRPC.Chat O0 = kq7.w1(ptbVar.a).O0(Long.valueOf(j));
                                                    TLRPC.ChatFull P0 = kq7.w1(ptbVar.a).P0(j);
                                                    if (P0 == null || (chatParticipants = P0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || P0.participants.participants.size() < P0.participants_count - 1) {
                                                        df dfVar3 = ktbVar.K;
                                                        if (dfVar3 != null) {
                                                            dfVar3.dismiss();
                                                            ktbVar.K = null;
                                                        }
                                                        ktbVar.L = j;
                                                        df dfVar4 = new df(3, ptbVar.K0, ktbVar.getContext());
                                                        ktbVar.K = dfVar4;
                                                        dfVar4.r(50L);
                                                        at7 b0 = at7.b0(ptbVar.a);
                                                        b0.a.b(new ni9(ktbVar, O0, b0, j));
                                                    } else {
                                                        ktbVar.e(j, P0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(ktbVar.M)) {
                                                        etbVar.setText("");
                                                        ktbVar.M = null;
                                                        ktbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = atbVar.g;
                                                if (user != null) {
                                                    if (ktbVar.a == 0) {
                                                        ptbVar.G1 = 0;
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
                                                        fv6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(ktbVar.M)) {
                                                            etbVar.setText("");
                                                            ktbVar.M = null;
                                                            ktbVar.h(false);
                                                        }
                                                        fv6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    ktbVar.j(true);
                                                }
                                            }
                                        }
                                        ktbVar.g(true);
                                        ktbVar.f(true);
                                        etbVar.P = true;
                                        break;
                                    } else {
                                        if (ptbVar.G1 == 4) {
                                            ptbVar.F1 = 4;
                                            ptbVar.k1.E(1);
                                        }
                                        ptbVar.G1 = 4;
                                        ktbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (ptbVar.G1 == 2) {
                                        ptbVar.F1 = 2;
                                        ptbVar.k1.E(1);
                                    }
                                    ptbVar.G1 = 2;
                                    ktbVar.g(true);
                                    break;
                                }
                            } else {
                                if (ptbVar.G1 == 3 || (ptbVar.q1.isEmpty() && ptbVar.r1.isEmpty())) {
                                    ptbVar.F1 = 3;
                                    ptbVar.k1.E(1);
                                }
                                ptbVar.G1 = 3;
                                ktbVar.g(true);
                                break;
                            }
                        } else {
                            if (ptbVar.G1 == 1 || ptbVar.D0().isEmpty()) {
                                ptbVar.F1 = 1;
                                ptbVar.k1.E(1);
                            }
                            ptbVar.G1 = 1;
                            ktbVar.g(true);
                            break;
                        }
                    } else {
                        new wsb(context, ptbVar.a, ptbVar.D1, ptbVar.l1, new ctb(ktbVar, r11), ptbVar.K0).show();
                        break;
                    }
                }
                break;
            case 14:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                break;
            default:
                ohe oheVar = (ohe) obj;
                lce G5 = ((cee) obj2).j3.G(i);
                if (G5 != null) {
                    oheVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        m5e m5eVar;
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
                    mrd mrdVar = (mrd) g0Var.e.get(i);
                    if (mrdVar.a >= 100 && !mrdVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = qo6.M0(2131747362, "OpenInEditor");
                        String M02 = qo6.M0(2131744982, "ShareTheme");
                        TLRPC.TL_theme tL_theme = mrdVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : qo6.M0(2131743594, "ThemeSetUrl"), qo6.M0(2131751409, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        zz5 zz5Var = new zz5(f0Var, mrdVar, g0Var, b2);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.T = charSequenceArr;
                        dfVar.U = iArr;
                        dfVar.Q = zz5Var;
                        themeActivity.showDialog(dfVar);
                        dfVar.m(dfVar.O0.size() - 1, ord.v0(null, ord.k7, false), ord.v0(null, ord.j7, false));
                        break;
                    }
                }
                break;
            default:
                tu1 tu1Var = (tu1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((j4e) ((n4e) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (m5eVar = tu1Var.a.k2) != null && m5eVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // v0c
    public final Object f() {
        byte b = this.a;
        Object obj = this.c;
        tc0 tc0Var = (tc0) this.b;
        switch (b) {
            case 26:
                Iterable iterable = (Iterable) obj;
                w9a w9aVar = (w9a) tc0Var.c;
                w9aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    w9aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(w9a.j(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((w9a) tc0Var.i).f(((Integer) r2.getValue()).intValue(), fr6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // mc9
    public final void i(q58 q58Var) {
        x3e x3eVar = (x3e) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        a4e a4eVar = x3eVar.a;
        a4eVar.e.add(Integer.valueOf(tL_forumTopic.id));
        a4eVar.i0();
    }

    @Override // bl6
    public final void invoke(Object obj) {
        qs8 qs8Var = (qs8) this.b;
        qe4 qe4Var = (qe4) this.c;
        f5a f5aVar = (f5a) obj;
        ((c7e) qs8Var.b).p.getClass();
        f5aVar.getClass();
        mk4.g(qe4Var, true);
        f5aVar.b.countDown();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        boolean z;
        yw5 yw5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                gp3 gp3Var = (gp3) obj2;
                gp3Var.getClass();
                dfVar.dismiss();
                gp3Var.P0.getDownloadController().j((ArrayList) obj);
                gp3Var.R(false);
                break;
            case 7:
                gka gkaVar = (gka) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    gkaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    fl8 fl8Var = new fl8((Object) gkaVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = fl8Var;
                    T.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 10:
                ((Runnable) obj2).run();
                whd whdVar = new whd();
                whdVar.stickerset = q57.c0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(mfe.w0).sendRequest(whdVar, new cj2((byte) 9));
                break;
            case 13:
                ((ThemeActivity) obj2).G0((lpb) obj);
                break;
            case 17:
                f0 f0Var = (f0) obj2;
                nrd nrdVar = (nrd) obj;
                f0Var.getClass();
                kq7.w1(nrdVar.I).P4(nrdVar, null, nrdVar == ord.J, true);
                HashMap hashMap = ord.H;
                if (nrdVar.b == null) {
                    z = false;
                } else {
                    if (ord.I == nrdVar) {
                        ord.q(ord.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (nrdVar == ord.J) {
                        ord.J = (nrd) hashMap.get("Dark Blue");
                    }
                    nrdVar.s();
                    ord.G.remove(nrdVar);
                    hashMap.remove(nrdVar.a);
                    jrd jrdVar = nrdVar.m0;
                    if (jrdVar != null) {
                        jrdVar.a();
                    }
                    ord.F.remove(nrdVar);
                    new File(nrdVar.b).delete();
                    ord.x1(true, false);
                }
                if (z) {
                    yw5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) yw5Var).W(true, true);
                }
                e38.e().k(e38.x4, new Object[0]);
                break;
            case 23:
                ((ybe) obj2).A0((byte[]) obj);
                break;
            case 28:
                Runnable runnable = (Runnable) obj;
                rud rudVar = ((rge) obj2).n;
                if (rudVar != null) {
                    rudVar.run();
                }
                runnable.run();
                break;
            default:
                yqe yqeVar = (yqe) obj2;
                ((boolean[]) obj)[0] = true;
                yqeVar.s0 = 17;
                Intent intent = new Intent(yqeVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", yqeVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", yqeVar.a);
                try {
                    yqeVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rs7
    public final void p(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                s1b s1bVar = (s1b) obj2;
                e eVar = s1bVar.k1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((a38) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(e38.L2, Long.valueOf(s1bVar.c1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().i5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                u3e u3eVar = ((g3e) obj2).b;
                u3eVar.getNotificationCenter().n(u3eVar, 4);
                u3eVar.getNotificationCenter().k(4, new Object[0]);
                u3eVar.finishFragment();
                u3eVar.getNotificationCenter().k(e38.L2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        wpa wpaVar = (wpa) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        an.h3(new wna(wpaVar, message, message.id, (byte) 1));
    }

    @Override // do9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ m6a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override // fo9
    public final void g() {
    }

    @Override // mc9
    public final void m() {
    }

    @Override // fo9
    public final void j(float f) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void h(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // fo9
    public final boolean d(float f, float f2, int i, View view) {
        cee ceeVar = (cee) this.b;
        phe pheVar = (phe) this.c;
        lce G = ceeVar.j3.G(i);
        if (G == null) {
            return false;
        }
        return pheVar.e(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
