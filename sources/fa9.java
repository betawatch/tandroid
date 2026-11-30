// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fa9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((ea9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final ea9 b(int i) {
        SparseArray sparseArray = this.a;
        ea9 ea9Var = (ea9) sparseArray.get(i);
        if (ea9Var != null) {
            return ea9Var;
        }
        ea9 ea9Var2 = new ea9();
        sparseArray.put(i, ea9Var2);
        return ea9Var2;
    }
}
