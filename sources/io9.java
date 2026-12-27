// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class io9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((ho9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final ho9 b(int i) {
        SparseArray sparseArray = this.a;
        ho9 ho9Var = (ho9) sparseArray.get(i);
        if (ho9Var != null) {
            return ho9Var;
        }
        ho9 ho9Var2 = new ho9();
        sparseArray.put(i, ho9Var2);
        return ho9Var2;
    }
}
