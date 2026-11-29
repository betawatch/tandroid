// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ei7 {
    public final SparseArray a;
    public vy3 b;

    public ei7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(vy3 vy3Var, int i, int i2) {
        int a = vy3Var.a(i);
        SparseArray sparseArray = this.a;
        ei7 ei7Var = (ei7) sparseArray.get(a);
        if (ei7Var == null) {
            ei7Var = new ei7(1);
            sparseArray.put(vy3Var.a(i), ei7Var);
        }
        if (i2 > i) {
            ei7Var.a(vy3Var, i + 1, i2);
        } else {
            ei7Var.b = vy3Var;
        }
    }
}
