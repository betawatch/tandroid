// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ff3 extends y7c {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public ff3(gf3 gf3Var) {
        d(gf3Var);
        this.J = gf3Var.w0;
        this.K = gf3Var.x0;
        this.L = gf3Var.y0;
        this.M = gf3Var.z0;
        this.N = gf3Var.A0;
        this.O = gf3Var.B0;
        this.P = gf3Var.C0;
        SparseArray sparseArray = gf3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = gf3Var.E0.clone();
    }

    @Override // y7c
    public final void a(w7c w7cVar) {
        this.H.put(w7cVar.a, w7cVar);
    }

    @Override // y7c
    public final z7c b() {
        return new gf3(this);
    }

    @Override // y7c
    public final y7c c() {
        super.c();
        return this;
    }

    public ff3() {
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
