// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dm7 {
    public final SparseArray a;
    public c04 b;

    public dm7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(c04 c04Var, int i, int i2) {
        int a = c04Var.a(i);
        SparseArray sparseArray = this.a;
        dm7 dm7Var = (dm7) sparseArray.get(a);
        if (dm7Var == null) {
            dm7Var = new dm7(1);
            sparseArray.put(c04Var.a(i), dm7Var);
        }
        if (i2 > i) {
            dm7Var.a(c04Var, i + 1, i2);
        } else {
            dm7Var.b = c04Var;
        }
    }
}
