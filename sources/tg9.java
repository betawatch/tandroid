// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tg9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((sg9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final sg9 b(int i) {
        SparseArray sparseArray = this.a;
        sg9 sg9Var = (sg9) sparseArray.get(i);
        if (sg9Var != null) {
            return sg9Var;
        }
        sg9 sg9Var2 = new sg9();
        sparseArray.put(i, sg9Var2);
        return sg9Var2;
    }
}
