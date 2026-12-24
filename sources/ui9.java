// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ui9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((ti9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final ti9 b(int i) {
        SparseArray sparseArray = this.a;
        ti9 ti9Var = (ti9) sparseArray.get(i);
        if (ti9Var != null) {
            return ti9Var;
        }
        ti9 ti9Var2 = new ti9();
        sparseArray.put(i, ti9Var2);
        return ti9Var2;
    }
}
