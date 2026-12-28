// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pm7 {
    public final SparseArray a;
    public l14 b;

    public pm7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(l14 l14Var, int i, int i2) {
        int a = l14Var.a(i);
        SparseArray sparseArray = this.a;
        pm7 pm7Var = (pm7) sparseArray.get(a);
        if (pm7Var == null) {
            pm7Var = new pm7(1);
            sparseArray.put(l14Var.a(i), pm7Var);
        }
        if (i2 > i) {
            pm7Var.a(l14Var, i + 1, i2);
        } else {
            pm7Var.b = l14Var;
        }
    }
}
