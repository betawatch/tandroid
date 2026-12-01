// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class me3 extends e7c {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public me3(ne3 ne3Var) {
        d(ne3Var);
        this.J = ne3Var.w0;
        this.K = ne3Var.x0;
        this.L = ne3Var.y0;
        this.M = ne3Var.z0;
        this.N = ne3Var.A0;
        this.O = ne3Var.B0;
        this.P = ne3Var.C0;
        SparseArray sparseArray = ne3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = ne3Var.E0.clone();
    }

    @Override // e7c
    public final void a(c7c c7cVar) {
        this.H.put(c7cVar.a, c7cVar);
    }

    @Override // e7c
    public final f7c b() {
        return new ne3(this);
    }

    @Override // e7c
    public final e7c c() {
        super.c();
        return this;
    }

    public me3() {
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
