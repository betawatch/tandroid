// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rf9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((qf9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final qf9 b(int i) {
        SparseArray sparseArray = this.a;
        qf9 qf9Var = (qf9) sparseArray.get(i);
        if (qf9Var != null) {
            return qf9Var;
        }
        qf9 qf9Var2 = new qf9();
        sparseArray.put(i, qf9Var2);
        return qf9Var2;
    }
}
