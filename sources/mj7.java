// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mj7 {
    public final SparseArray a;
    public yy3 b;

    public mj7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(yy3 yy3Var, int i, int i2) {
        int a = yy3Var.a(i);
        SparseArray sparseArray = this.a;
        mj7 mj7Var = (mj7) sparseArray.get(a);
        if (mj7Var == null) {
            mj7Var = new mj7(1);
            sparseArray.put(yy3Var.a(i), mj7Var);
        }
        if (i2 > i) {
            mj7Var.a(yy3Var, i + 1, i2);
        } else {
            mj7Var.b = yy3Var;
        }
    }
}
