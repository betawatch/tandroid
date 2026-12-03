// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hd9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((gd9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final gd9 b(int i) {
        SparseArray sparseArray = this.a;
        gd9 gd9Var = (gd9) sparseArray.get(i);
        if (gd9Var != null) {
            return gd9Var;
        }
        gd9 gd9Var2 = new gd9();
        sparseArray.put(i, gd9Var2);
        return gd9Var2;
    }
}
