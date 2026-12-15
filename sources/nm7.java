// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nm7 {
    public final SparseArray a;
    public o04 b;

    public nm7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(o04 o04Var, int i, int i2) {
        int a = o04Var.a(i);
        SparseArray sparseArray = this.a;
        nm7 nm7Var = (nm7) sparseArray.get(a);
        if (nm7Var == null) {
            nm7Var = new nm7(1);
            sparseArray.put(o04Var.a(i), nm7Var);
        }
        if (i2 > i) {
            nm7Var.a(o04Var, i + 1, i2);
        } else {
            nm7Var.b = o04Var;
        }
    }
}
