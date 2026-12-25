// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class it7 {
    public final SparseArray a;
    public r44 b;

    public it7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(r44 r44Var, int i, int i2) {
        int a = r44Var.a(i);
        SparseArray sparseArray = this.a;
        it7 it7Var = (it7) sparseArray.get(a);
        if (it7Var == null) {
            it7Var = new it7(1);
            sparseArray.put(r44Var.a(i), it7Var);
        }
        if (i2 > i) {
            it7Var.a(r44Var, i + 1, i2);
        } else {
            it7Var.b = r44Var;
        }
    }
}
