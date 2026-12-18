// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class un9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((tn9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final tn9 b(int i) {
        SparseArray sparseArray = this.a;
        tn9 tn9Var = (tn9) sparseArray.get(i);
        if (tn9Var != null) {
            return tn9Var;
        }
        tn9 tn9Var2 = new tn9();
        sparseArray.put(i, tn9Var2);
        return tn9Var2;
    }
}
