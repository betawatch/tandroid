// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gd9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((fd9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final fd9 b(int i) {
        SparseArray sparseArray = this.a;
        fd9 fd9Var = (fd9) sparseArray.get(i);
        if (fd9Var != null) {
            return fd9Var;
        }
        fd9 fd9Var2 = new fd9();
        sparseArray.put(i, fd9Var2);
        return fd9Var2;
    }
}
