// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fk7 {
    public final SparseArray a;
    public tz3 b;

    public fk7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(tz3 tz3Var, int i, int i2) {
        int a = tz3Var.a(i);
        SparseArray sparseArray = this.a;
        fk7 fk7Var = (fk7) sparseArray.get(a);
        if (fk7Var == null) {
            fk7Var = new fk7(1);
            sparseArray.put(tz3Var.a(i), fk7Var);
        }
        if (i2 > i) {
            fk7Var.a(tz3Var, i + 1, i2);
        } else {
            fk7Var.b = tz3Var;
        }
    }
}
