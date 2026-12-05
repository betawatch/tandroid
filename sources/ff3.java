// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ff3 extends n9c {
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

    @Override // n9c
    public final void a(l9c l9cVar) {
        this.H.put(l9cVar.a, l9cVar);
    }

    @Override // n9c
    public final o9c b() {
        return new gf3(this);
    }

    @Override // n9c
    public final n9c c() {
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
