// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gd3 extends t8f {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public gd3(hd3 hd3Var) {
        d(hd3Var);
        this.J = hd3Var.w0;
        this.K = hd3Var.x0;
        this.L = hd3Var.y0;
        this.M = hd3Var.z0;
        this.N = hd3Var.A0;
        this.O = hd3Var.B0;
        this.P = hd3Var.C0;
        SparseArray sparseArray = hd3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = hd3Var.E0.clone();
    }

    @Override // t8f
    public final void a(r8f r8fVar) {
        this.H.put(r8fVar.a, r8fVar);
    }

    @Override // t8f
    public final u8f b() {
        return new hd3(this);
    }

    @Override // t8f
    public final t8f c() {
        super.c();
        return this;
    }

    public gd3() {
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
