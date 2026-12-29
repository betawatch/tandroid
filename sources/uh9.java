// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uh9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((th9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final th9 b(int i) {
        SparseArray sparseArray = this.a;
        th9 th9Var = (th9) sparseArray.get(i);
        if (th9Var != null) {
            return th9Var;
        }
        th9 th9Var2 = new th9();
        sparseArray.put(i, th9Var2);
        return th9Var2;
    }
}
