// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class me9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((le9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final le9 b(int i) {
        SparseArray sparseArray = this.a;
        le9 le9Var = (le9) sparseArray.get(i);
        if (le9Var != null) {
            return le9Var;
        }
        le9 le9Var2 = new le9();
        sparseArray.put(i, le9Var2);
        return le9Var2;
    }
}
