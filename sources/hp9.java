// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hp9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((gp9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final gp9 b(int i) {
        SparseArray sparseArray = this.a;
        gp9 gp9Var = (gp9) sparseArray.get(i);
        if (gp9Var != null) {
            return gp9Var;
        }
        gp9 gp9Var2 = new gp9();
        sparseArray.put(i, gp9Var2);
        return gp9Var2;
    }
}
