// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ql7 {
    public final SparseArray a;
    public a04 b;

    public ql7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(a04 a04Var, int i, int i2) {
        int a = a04Var.a(i);
        SparseArray sparseArray = this.a;
        ql7 ql7Var = (ql7) sparseArray.get(a);
        if (ql7Var == null) {
            ql7Var = new ql7(1);
            sparseArray.put(a04Var.a(i), ql7Var);
        }
        if (i2 > i) {
            ql7Var.a(a04Var, i + 1, i2);
        } else {
            ql7Var.b = a04Var;
        }
    }
}
