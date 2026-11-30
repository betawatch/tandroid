// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mb9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((lb9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final lb9 b(int i) {
        SparseArray sparseArray = this.a;
        lb9 lb9Var = (lb9) sparseArray.get(i);
        if (lb9Var != null) {
            return lb9Var;
        }
        lb9 lb9Var2 = new lb9();
        sparseArray.put(i, lb9Var2);
        return lb9Var2;
    }
}
