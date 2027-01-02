// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kf5 extends ejf {
    public final jf5 M1;
    public int N1;
    public final jlb O1;
    public final nlb P1;
    public final ArrayList Q1;
    public final ArrayList R1;
    public boolean S1;
    public final xj6 T1;
    public final xj6 U1;
    public boolean V1;
    public boolean W1;
    public final xj6 X1;
    public final HashSet Y1;
    public aa5 Z1;
    public boolean a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;

    public kf5(Context context, int i, jlb jlbVar, nlb nlbVar, xj6 xj6Var, HashSet hashSet) {
        super(i, null, context);
        this.Q1 = new ArrayList();
        this.R1 = new ArrayList();
        this.T1 = new xj6();
        this.U1 = new xj6();
        this.r0 = (byte) 75;
        this.O1 = jlbVar;
        this.P1 = nlbVar;
        this.X1 = xj6Var;
        this.Y1 = hashSet;
        this.m1.setOnItemClickListener(new ah4(this, (byte) 7));
        jf5 jf5Var = new jf5(this, context);
        this.M1 = jf5Var;
        this.n1 = jf5Var;
        b78 b78Var = this.m1;
        hf5 hf5Var = new hf5(this, context);
        this.o1 = hf5Var;
        b78Var.setAdapter(hf5Var);
        if (!this.V1) {
            this.S1 = false;
            J0();
        }
        K0();
        D0(0.0f);
    }

    @Override // ejf
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        vb5 vb5Var = this.Z1.a;
        if (vb5Var.p2) {
            return;
        }
        if (motionEvent.getX() <= n7Var.getLeft() || motionEvent.getX() >= n7Var.getRight() || motionEvent.getY() <= n7Var.getTop() || motionEvent.getY() >= n7Var.getBottom()) {
            vb5Var.g1(vb5Var.x3, null, n7Var, false);
        } else {
            vb5Var.g1(vb5Var.x3, null, n7Var, true);
        }
    }

    @Override // ejf
    public final void C0(String str) {
        jf5 jf5Var = this.M1;
        jv9 jv9Var = jf5Var.d;
        kf5 kf5Var = jf5Var.x;
        if5 if5Var = jf5Var.e;
        if (if5Var != null) {
            pm.r(if5Var);
            jf5Var.e = null;
        }
        jv9Var.f(null, null);
        jlb jlbVar = kf5Var.O1;
        b78 b78Var = kf5Var.m1;
        jv9Var.g(null, true, false, true, false, jlbVar.id, false, 2, -1);
        if (TextUtils.isEmpty(str)) {
            jf5Var.n = -1;
            return;
        }
        kf5Var.s1.e(true, true);
        b78Var.a2 = false;
        b78Var.b2 = false;
        jf5Var.f();
        b78Var.a2 = true;
        b78Var.b2 = false;
        jf5Var.h = true;
        int i = jf5Var.n + 1;
        jf5Var.n = i;
        if5 if5Var2 = new if5(jf5Var, str, i, (byte) 0);
        jf5Var.e = if5Var2;
        pm.i3(if5Var2, 300L);
        d89 adapter = b78Var.getAdapter();
        z79 z79Var = kf5Var.n1;
        if (adapter != z79Var) {
            b78Var.setAdapter(z79Var);
        }
    }

    @Override // ejf
    public final void G0() {
        this.B1 = eve.yh;
        this.C1 = eve.Ng;
        this.D1 = eve.Og;
        this.E1 = eve.ch;
        this.F1 = eve.Wg;
        this.G1 = eve.Xg;
        this.H1 = eve.Ug;
        this.I1 = eve.ah;
        this.J1 = eve.Vg;
    }

    public final void I0() {
        if (this.a2) {
            ArrayList arrayList = wu2.r(this.a).i0;
            ArrayList arrayList2 = this.R1;
            arrayList2.addAll(arrayList);
            long j = yhf.h(this.a).n;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLObject tLObject = (TLObject) arrayList2.get(i);
                if (tLObject instanceof ppb) {
                    long j2 = ((ppb) tLObject).user_id;
                    if (j2 == j || this.X1.h(j2) >= 0 || this.Y1.contains(Long.valueOf(j2))) {
                        arrayList2.remove(i);
                        i--;
                        size--;
                    }
                }
                i++;
            }
            Collections.sort(arrayList2, new yt2(rd7.w1(this.a), ConnectionsManager.getInstance(this.a).getCurrentTime(), (byte) 2));
        }
    }

    public final void J0() {
        xj6 xj6Var;
        jlb jlbVar = this.O1;
        boolean T = lc2.T(jlbVar);
        nlb nlbVar = this.P1;
        if (T) {
            this.V1 = true;
            r0b r0bVar = this.s1;
            if (r0bVar != null) {
                r0bVar.e(true, false);
            }
            z79 z79Var = this.o1;
            if (z79Var != null) {
                z79Var.f();
            }
            b3e b3eVar = new b3e();
            b3eVar.channel = rd7.k1(jlbVar);
            if (nlbVar != null && nlbVar.participants_count <= 200) {
                b3eVar.filter = new elb((byte) 3);
            } else if (this.S1) {
                b3eVar.filter = new elb((byte) 3);
            } else {
                this.N1 = 2;
                b3eVar.filter = new glb();
                this.S1 = true;
                J0();
            }
            b3eVar.filter.q = "";
            b3eVar.offset = 0;
            b3eVar.limit = jq7.d3;
            ConnectionsManager.getInstance(this.a).sendRequest(b3eVar, new fx3(this, b3eVar, (byte) 12));
            return;
        }
        this.V1 = false;
        ArrayList arrayList = this.Q1;
        arrayList.clear();
        this.R1.clear();
        xj6 xj6Var2 = this.T1;
        xj6Var2.b();
        this.U1.b();
        if (nlbVar != null) {
            long j = yhf.h(this.a).n;
            int size = nlbVar.participants.participants.size();
            for (int i = 0; i < size; i++) {
                qnb qnbVar = nlbVar.participants.participants.get(i);
                long j2 = qnbVar.user_id;
                if (j2 != j && ((xj6Var = this.X1) == null || xj6Var.h(j2) < 0)) {
                    w8d b2 = rd7.w1(this.a).b2(Long.valueOf(qnbVar.user_id));
                    if (!hif.z(b2) && !b2.bot) {
                        arrayList.add(qnbVar);
                        xj6Var2.k(qnbVar.user_id, qnbVar);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                this.a2 = true;
                I0();
            }
        }
        K0();
        z79 z79Var2 = this.o1;
        if (z79Var2 != null) {
            z79Var2.f();
        }
    }

    public final void K0() {
        this.b2 = -1;
        this.d2 = -1;
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        this.h2 = -1;
        this.i2 = -1;
        this.c2 = -1;
        boolean z = true;
        this.k2 = 1;
        jlb jlbVar = this.O1;
        if (lc2.t0(jlbVar) || lc2.y(3, jlbVar)) {
            int i = this.k2;
            this.k2 = i + 1;
            this.b2 = i;
        }
        if (!this.V1 || this.W1) {
            ArrayList arrayList = this.R1;
            if (arrayList.isEmpty()) {
                z = false;
            } else {
                int i2 = this.k2;
                int i3 = i2 + 1;
                this.k2 = i3;
                this.f2 = i2;
                this.g2 = i3;
                int size = arrayList.size() + i3;
                this.k2 = size;
                this.h2 = size;
            }
            ArrayList arrayList2 = this.Q1;
            if (!arrayList2.isEmpty()) {
                if (z) {
                    int i4 = this.k2;
                    this.k2 = i4 + 1;
                    this.i2 = i4;
                }
                int i5 = this.k2;
                this.d2 = i5;
                int size2 = arrayList2.size() + i5;
                this.k2 = size2;
                this.e2 = size2;
            }
        }
        if (this.V1) {
            int i6 = this.k2;
            this.k2 = i6 + 1;
            this.j2 = i6;
        }
        int i7 = this.k2;
        this.k2 = i7 + 1;
        this.c2 = i7;
    }
}
