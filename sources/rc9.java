// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class rc9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((qc9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final qc9 b(int i) {
        SparseArray sparseArray = this.a;
        qc9 qc9Var = (qc9) sparseArray.get(i);
        if (qc9Var != null) {
            return qc9Var;
        }
        qc9 qc9Var2 = new qc9();
        sparseArray.put(i, qc9Var2);
        return qc9Var2;
    }
}
