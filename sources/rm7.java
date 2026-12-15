// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rm7 {
    public final SparseArray a;
    public r04 b;

    public rm7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(r04 r04Var, int i, int i2) {
        int a = r04Var.a(i);
        SparseArray sparseArray = this.a;
        rm7 rm7Var = (rm7) sparseArray.get(a);
        if (rm7Var == null) {
            rm7Var = new rm7(1);
            sparseArray.put(r04Var.a(i), rm7Var);
        }
        if (i2 > i) {
            rm7Var.a(r04Var, i + 1, i2);
        } else {
            rm7Var.b = r04Var;
        }
    }
}
