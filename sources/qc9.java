// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qc9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((pc9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final pc9 b(int i) {
        SparseArray sparseArray = this.a;
        pc9 pc9Var = (pc9) sparseArray.get(i);
        if (pc9Var != null) {
            return pc9Var;
        }
        pc9 pc9Var2 = new pc9();
        sparseArray.put(i, pc9Var2);
        return pc9Var2;
    }
}
