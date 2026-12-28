// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cg9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((bg9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final bg9 b(int i) {
        SparseArray sparseArray = this.a;
        bg9 bg9Var = (bg9) sparseArray.get(i);
        if (bg9Var != null) {
            return bg9Var;
        }
        bg9 bg9Var2 = new bg9();
        sparseArray.put(i, bg9Var2);
        return bg9Var2;
    }
}
