// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lf3 extends t9c {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public lf3(mf3 mf3Var) {
        d(mf3Var);
        this.J = mf3Var.w0;
        this.K = mf3Var.x0;
        this.L = mf3Var.y0;
        this.M = mf3Var.z0;
        this.N = mf3Var.A0;
        this.O = mf3Var.B0;
        this.P = mf3Var.C0;
        SparseArray sparseArray = mf3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = mf3Var.E0.clone();
    }

    @Override // t9c
    public final void a(r9c r9cVar) {
        this.H.put(r9cVar.a, r9cVar);
    }

    @Override // t9c
    public final u9c b() {
        return new mf3(this);
    }

    @Override // t9c
    public final t9c c() {
        super.c();
        return this;
    }

    public lf3() {
        this.Q = new SparseArray();
        this.R = new SparseBooleanArray();
        this.J = true;
        this.K = true;
        this.L = true;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = true;
    }
}
