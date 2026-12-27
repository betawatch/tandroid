// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ui3 extends q4e {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public ui3(vi3 vi3Var) {
        d(vi3Var);
        this.J = vi3Var.w0;
        this.K = vi3Var.x0;
        this.L = vi3Var.y0;
        this.M = vi3Var.z0;
        this.N = vi3Var.A0;
        this.O = vi3Var.B0;
        this.P = vi3Var.C0;
        SparseArray sparseArray = vi3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = vi3Var.E0.clone();
    }

    @Override // q4e
    public final void a(o4e o4eVar) {
        this.H.put(o4eVar.a, o4eVar);
    }

    @Override // q4e
    public final r4e b() {
        return new vi3(this);
    }

    @Override // q4e
    public final q4e c() {
        super.c();
        return this;
    }

    public ui3() {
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
