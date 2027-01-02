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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.c0;
import org.telegram.ui.d0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo9 implements n01, NativeLifecycleLock.NativePointerRunnable, sr9, te, rt6, QuickAckDelegate, yf7, p79, ct2, p77, q79, fk8, tw8, j96, r79, meb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qo9(pcb pcbVar, m74 m74Var, j74 j74Var) {
        this.a = (byte) 22;
        this.b = pcbVar;
        this.c = j74Var;
    }

    @Override // p79
    public final boolean H(View view) {
        byte b = this.a;
        return false;
    }

    @Override // fk8
    public final void a(fec fecVar) {
        p0f p0fVar = (p0f) this.b;
        ku1 ku1Var = (ku1) this.c;
        if (fecVar instanceof efc) {
            fec fecVar2 = p0fVar.K.k.media;
            if (fecVar2 instanceof efc) {
                ((efc) fecVar).completions = ((efc) fecVar2).completions;
            }
        }
        p0fVar.K.k.media = fecVar;
        ku1Var.getSendMessagesHelper().s(p0fVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // ct2
    public final void accept(Object obj) {
        hcb hcbVar = (hcb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        v33 v33Var = (v33) obj;
        gcb gcbVar = new gcb(v33Var.b, qh7.y(v33Var.a, v33Var.c));
        hcbVar.c.add(gcbVar);
        long j = v33Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = hcbVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            hcbVar.g(gcbVar);
        }
    }

    @Override // sr9
    public final Object apply(Object obj) {
        ur9 ur9Var = (ur9) this.b;
        pc0 pc0Var = (pc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ob0 ob0Var = ur9Var.d;
        ArrayList e = ur9Var.e(sQLiteDatabase, pc0Var, ob0Var.b);
        for (uo8 uo8Var : uo8.values()) {
            if (uo8Var != pc0Var.c) {
                int size = ob0Var.b - e.size();
                if (size <= 0) {
                    break;
                }
                e.addAll(ur9Var.e(sQLiteDatabase, pc0Var.b(uo8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < e.size(); i++) {
            sb.append(((cc0) e.get(i)).a);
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
                set.add(new tr9(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = e.listIterator();
        while (listIterator.hasNext()) {
            cc0 cc0Var = (cc0) listIterator.next();
            long j2 = cc0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                mb0 c = cc0Var.c.c();
                for (tr9 tr9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(tr9Var.a, tr9Var.b);
                }
                listIterator.set(new cc0(j2, cc0Var.b, c.b()));
            }
        }
        return e;
    }

    @Override // rt6
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((qt6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = lw3.c(((qt6) arrayList.get(i)).a);
                    if (lw3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // n01
    public final void cancel() {
        ir9 ir9Var = (ir9) this.b;
        ir9Var.b.removeCallbacks((br9) this.c);
    }

    @Override // q79
    public final boolean f(int i, View view) {
        c8f c8fVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 16:
                c0 c0Var = (c0) obj2;
                d0 d0Var = (d0) obj;
                ThemeActivity themeActivity = c0Var.e;
                if (i >= 0 && i < d0Var.e.size()) {
                    cve cveVar = (cve) d0Var.e.get(i);
                    if (cveVar.a >= 100 && !cveVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = md6.M0(2131747329, "OpenInEditor");
                        String M02 = md6.M0(2131744949, "ShareTheme");
                        i1d i1dVar = cveVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (i1dVar == null || !i1dVar.creator) ? null : md6.M0(2131743496, "ThemeSetUrl"), md6.M0(2131751409, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        fp5 fp5Var = new fp5(c0Var, cveVar, d0Var, b2);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.T = charSequenceArr;
                        bfVar.U = iArr;
                        bfVar.Q = fp5Var;
                        themeActivity.showDialog(bfVar);
                        bfVar.m(bfVar.O0.size() - 1, eve.v0(null, eve.k7, false), eve.v0(null, eve.j7, false));
                        break;
                    }
                }
                break;
            default:
                wp1 wp1Var = (wp1) obj;
                xvb xvbVar = ((z6f) ((ArrayList) ((d7f) obj2).s.d).get(i)).a;
                if (xvbVar != null && (c8fVar = wp1Var.b.k2) != null && c8fVar.l(xvbVar, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        xnb xnbVar;
        ArrayList<qnb> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 11:
                e7b e7bVar = (e7b) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = e7bVar.P;
                xj6 xj6Var = e7bVar.b;
                y6b y6bVar = e7bVar.y;
                HashMap hashMap = e7bVar.d;
                ArrayList arrayList3 = e7bVar.c;
                j7b j7bVar = e7bVar.d0;
                ey0 ey0Var = j7bVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    u6b u6bVar = (u6b) arrayList2.get(i);
                    int i2 = u6bVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            byte b2 = 9;
                            if (i2 == 9) {
                                byte b3 = u6bVar.q;
                                if (b3 != 0) {
                                    if (b3 != 1) {
                                        if (b3 != 5) {
                                            if (b3 == 6) {
                                                j7bVar.z1 = false;
                                                e7bVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = e7bVar.getContext();
                                            int i4 = j7b.W1;
                                            bf bfVar = new bf(3, j7bVar.K0, context2);
                                            bfVar.r(500L);
                                            jke jkeVar = new jke();
                                            jkeVar.live_story = true;
                                            r2c r2cVar = j7bVar.l1;
                                            if (r2cVar == null) {
                                                r2cVar = new a3c();
                                            }
                                            jkeVar.peer = r2cVar;
                                            ConnectionsManager.getInstance(j7bVar.a).sendRequest(jkeVar, new k58((Object) e7bVar, (Object) bfVar, (Object) jkeVar, (byte) 27));
                                            break;
                                        }
                                    } else {
                                        r2c r2cVar2 = j7bVar.l1;
                                        long m = r2cVar2 != null ? pth.m(r2cVar2) : yhf.h(j7bVar.a).e();
                                        int i5 = j7b.W1;
                                        uv5 I = uv5.I(e7bVar, j7bVar.K0, view);
                                        I.b(R.drawable.msg_addfolder, md6.M0(2131744168, null), new po9(e7bVar, m, b2), false);
                                        I.k();
                                        uv5.e(I, rd7.w1(j7bVar.a).S1().A(m, true), j7bVar.t1, false, null, new qe9(e7bVar, I, (byte) 21));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    n7b n7bVar = j7bVar.V1;
                                    if (n7bVar != null) {
                                        n7bVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof wre) {
                            wre wreVar = (wre) view;
                            wreVar.setChecked(!wreVar.d());
                            u6bVar.k = wreVar.d();
                            byte b4 = u6bVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        j7bVar.u1 = wreVar.d();
                                        e7bVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = wreVar.d();
                                    j7bVar.w1 = d;
                                    boolean z = j7bVar.l1 instanceof t2c;
                                    ave aveVar = j7bVar.K0;
                                    if (d) {
                                        w31 G = new d41(ey0Var, aveVar).G(R.raw.msg_story_keep, 4, md6.M0(z ? 2131744086 : 2131744050, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        w31 G2 = new d41(ey0Var, aveVar).G(R.raw.fire_on, 4, md6.M0(z ? 2131744087 : 2131744064, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    e7bVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = wreVar.d();
                                j7bVar.v1 = d2;
                                r11 = j7bVar.G1 == 4 ? (byte) 1 : (byte) 0;
                                ave aveVar2 = j7bVar.K0;
                                if (!d2) {
                                    w31 G3 = new d41(ey0Var, aveVar2).G(R.raw.passcode_lock_close, 4, md6.M0(r11 != 0 ? 2131744062 : 2131744063, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    w31 G4 = new d41(ey0Var, aveVar2).G(R.raw.ic_save_to_gallery, 4, md6.M0(r11 != 0 ? 2131744048 : 2131744049, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!u6bVar.n || !j7bVar.y1) {
                        byte b5 = u6bVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            j7bVar.G1 = u6bVar.i;
                                            y6bVar.d.a();
                                        } else {
                                            jlb jlbVar = u6bVar.h;
                                            if (jlbVar != null) {
                                                long j = jlbVar.id;
                                                int i6 = j7b.W1;
                                                if (j7bVar.F0(jlbVar) > 200) {
                                                    try {
                                                        e7bVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j7bVar.K0, e7bVar.getContext());
                                                    String M0 = md6.M0(2131749036, null);
                                                    bf bfVar2 = alertDialog$Builder.a;
                                                    bfVar2.V = M0;
                                                    bfVar2.X = md6.M0(2131749035, null);
                                                    b50.v(null, 2131747363, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            xj6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    e7bVar.j(true);
                                                } else {
                                                    jlb O0 = rd7.w1(j7bVar.a).O0(Long.valueOf(j));
                                                    nlb P0 = rd7.w1(j7bVar.a).P0(j);
                                                    if (P0 == null || (xnbVar = P0.participants) == null || (arrayList = xnbVar.participants) == null || arrayList.isEmpty() || P0.participants.participants.size() < P0.participants_count - 1) {
                                                        bf bfVar3 = e7bVar.K;
                                                        if (bfVar3 != null) {
                                                            bfVar3.dismiss();
                                                            e7bVar.K = null;
                                                        }
                                                        e7bVar.L = j;
                                                        bf bfVar4 = new bf(3, j7bVar.K0, e7bVar.getContext());
                                                        e7bVar.K = bfVar4;
                                                        bfVar4.r(50L);
                                                        hg7 c0 = hg7.c0(j7bVar.a);
                                                        c0.a.b(new n29(e7bVar, O0, c0, j));
                                                    } else {
                                                        e7bVar.e(j, P0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(e7bVar.M)) {
                                                        y6bVar.setText("");
                                                        e7bVar.M = null;
                                                        e7bVar.h(false);
                                                    }
                                                }
                                            } else {
                                                w8d w8dVar = u6bVar.g;
                                                if (w8dVar != null) {
                                                    if (e7bVar.a == 0) {
                                                        j7bVar.G1 = 0;
                                                    }
                                                    long j2 = w8dVar.id;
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
                                                        xj6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(e7bVar.M)) {
                                                            y6bVar.setText("");
                                                            e7bVar.M = null;
                                                            e7bVar.h(false);
                                                        }
                                                        xj6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    e7bVar.j(true);
                                                }
                                            }
                                        }
                                        e7bVar.g(true);
                                        e7bVar.f(true);
                                        y6bVar.P = true;
                                        break;
                                    } else {
                                        if (j7bVar.G1 == 4) {
                                            j7bVar.F1 = 4;
                                            j7bVar.k1.E(1);
                                        }
                                        j7bVar.G1 = 4;
                                        e7bVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (j7bVar.G1 == 2) {
                                        j7bVar.F1 = 2;
                                        j7bVar.k1.E(1);
                                    }
                                    j7bVar.G1 = 2;
                                    e7bVar.g(true);
                                    break;
                                }
                            } else {
                                if (j7bVar.G1 == 3 || (j7bVar.q1.isEmpty() && j7bVar.r1.isEmpty())) {
                                    j7bVar.F1 = 3;
                                    j7bVar.k1.E(1);
                                }
                                j7bVar.G1 = 3;
                                e7bVar.g(true);
                                break;
                            }
                        } else {
                            if (j7bVar.G1 == 1 || j7bVar.D0().isEmpty()) {
                                j7bVar.F1 = 1;
                                j7bVar.k1.E(1);
                            }
                            j7bVar.G1 = 1;
                            e7bVar.g(true);
                            break;
                        }
                    } else {
                        new q6b(context, j7bVar.a, j7bVar.D1, j7bVar.l1, new w6b(e7bVar, r11), j7bVar.K0).show();
                        break;
                    }
                }
                break;
            case 14:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                break;
            default:
                vjf vjfVar = (vjf) obj;
                zef G5 = ((ogf) obj2).j3.G(i);
                if (G5 != null) {
                    vjfVar.l(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // j96
    public final void invoke(Object obj) {
        pcb pcbVar = (pcb) this.b;
        j74 j74Var = (j74) this.c;
        ln9 ln9Var = (ln9) obj;
        ((s9f) pcbVar.b).p.getClass();
        ln9Var.getClass();
        xc4.g(j74Var, true);
        ln9Var.b.countDown();
    }

    @Override // meb
    public final Object n() {
        byte b = this.a;
        Object obj = this.c;
        xb0 xb0Var = (xb0) this.b;
        switch (b) {
            case 26:
                Iterable iterable = (Iterable) obj;
                ur9 ur9Var = (ur9) xb0Var.c;
                ur9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    ur9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(ur9.j(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((ur9) xb0Var.i).f(((Integer) r2.getValue()).intValue(), xf6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yf7
    public final void o(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                yga ygaVar = (yga) obj2;
                e eVar = ygaVar.k1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((fq7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(jq7.L2, Long.valueOf(ygaVar.c1), (w8d) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().g5(false);
                break;
            default:
                jlb jlbVar = (jlb) obj;
                n6f n6fVar = (n6f) ((wq1) obj2).c;
                n6fVar.getNotificationCenter().n(n6fVar, 4);
                n6fVar.getNotificationCenter().k(4, new Object[0]);
                n6fVar.finishFragment();
                n6fVar.getNotificationCenter().k(jq7.L2, Long.valueOf(-jlbVar.id), null, jlbVar, Boolean.valueOf(z));
                break;
        }
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        boolean z;
        hm5 hm5Var;
        byte b = this.a;
        byte b2 = 11;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                mj3 mj3Var = (mj3) obj2;
                mj3Var.getClass();
                bfVar.dismiss();
                mj3Var.P0.getDownloadController().j((ArrayList) obj);
                mj3Var.R(false);
                break;
            case 7:
                m1a m1aVar = (m1a) obj2;
                w8d w8dVar = (w8d) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    m1aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    k78 k78Var = new k78(m1aVar, w8dVar, twoStepVerificationActivity, b2);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = k78Var;
                    T.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 10:
                ((Runnable) obj2).run();
                ame ameVar = new ame();
                ameVar.stickerset = ut6.c0((uzc) obj);
                ConnectionsManager.getInstance(yhf.w0).sendRequest(ameVar, new gf1(b2));
                break;
            case 13:
                ((ThemeActivity) obj2).G0((l3b) obj);
                break;
            case 17:
                c0 c0Var = (c0) obj2;
                dve dveVar = (dve) obj;
                c0Var.getClass();
                rd7.w1(dveVar.I).N4(dveVar, null, dveVar == eve.J, true);
                HashMap hashMap = eve.H;
                if (dveVar.b == null) {
                    z = false;
                } else {
                    if (eve.I == dveVar) {
                        eve.q(eve.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (dveVar == eve.J) {
                        eve.J = (dve) hashMap.get("Dark Blue");
                    }
                    dveVar.s();
                    eve.G.remove(dveVar);
                    hashMap.remove(dveVar.a);
                    zue zueVar = dveVar.m0;
                    if (zueVar != null) {
                        zueVar.a();
                    }
                    eve.F.remove(dveVar);
                    new File(dveVar.b).delete();
                    eve.x1(true, false);
                }
                if (z) {
                    hm5Var = ((e) c0Var.e).parentLayout;
                    ((ActionBarLayout) hm5Var).W(true, true);
                }
                jq7.e().k(jq7.x4, new Object[0]);
                break;
            case 23:
                ((mef) obj2).A0((byte[]) obj);
                break;
            case 28:
                Runnable runnable = (Runnable) obj;
                mif mifVar = ((yif) obj2).n;
                if (mifVar != null) {
                    mifVar.run();
                }
                runnable.run();
                break;
            default:
                ktf ktfVar = (ktf) obj2;
                ((boolean[]) obj)[0] = true;
                ktfVar.s0 = 17;
                Intent intent = new Intent(ktfVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", ktfVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", ktfVar.a);
                try {
                    ktfVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
        }
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        u6a u6aVar = (u6a) this.b;
        a9c a9cVar = (a9c) this.c;
        pm.h3(new z4a(u6aVar, a9cVar, a9cVar.id, (byte) 1));
    }

    @Override // tw8
    public final void v(vs7 vs7Var) {
        kf1 kf1Var = (kf1) this.b;
        xvb xvbVar = (xvb) this.c;
        q6f q6fVar = (q6f) kf1Var.b;
        q6fVar.e.add(Integer.valueOf(xvbVar.id));
        q6fVar.g0();
    }

    public /* synthetic */ qo9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override // r79
    public final void h() {
    }

    @Override // tw8
    public final void y() {
    }

    @Override // r79
    public final void m(float f) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void e(View view, float f, float f2) {
    }

    @Override // r79
    public final boolean g(float f, float f2, int i, View view) {
        ogf ogfVar = (ogf) this.b;
        wjf wjfVar = (wjf) this.c;
        zef G = ogfVar.j3.G(i);
        if (G == null) {
            return false;
        }
        return wjfVar.f(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
