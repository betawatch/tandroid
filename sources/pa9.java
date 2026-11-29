// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pa9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((oa9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final oa9 b(int i) {
        SparseArray sparseArray = this.a;
        oa9 oa9Var = (oa9) sparseArray.get(i);
        if (oa9Var != null) {
            return oa9Var;
        }
        oa9 oa9Var2 = new oa9();
        sparseArray.put(i, oa9Var2);
        return oa9Var2;
    }
}
