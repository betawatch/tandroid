// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ag9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((zf9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final zf9 b(int i) {
        SparseArray sparseArray = this.a;
        zf9 zf9Var = (zf9) sparseArray.get(i);
        if (zf9Var != null) {
            return zf9Var;
        }
        zf9 zf9Var2 = new zf9();
        sparseArray.put(i, zf9Var2);
        return zf9Var2;
    }
}
