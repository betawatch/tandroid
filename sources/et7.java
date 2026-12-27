// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class et7 {
    public final SparseArray a;
    public n44 b;

    public et7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(n44 n44Var, int i, int i2) {
        int a = n44Var.a(i);
        SparseArray sparseArray = this.a;
        et7 et7Var = (et7) sparseArray.get(a);
        if (et7Var == null) {
            et7Var = new et7(1);
            sparseArray.put(n44Var.a(i), et7Var);
        }
        if (i2 > i) {
            et7Var.a(n44Var, i + 1, i2);
        } else {
            et7Var.b = n44Var;
        }
    }
}
