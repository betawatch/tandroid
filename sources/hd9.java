// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hd9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((gd9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final gd9 b(int i) {
        SparseArray sparseArray = this.a;
        gd9 gd9Var = (gd9) sparseArray.get(i);
        if (gd9Var != null) {
            return gd9Var;
        }
        gd9 gd9Var2 = new gd9();
        sparseArray.put(i, gd9Var2);
        return gd9Var2;
    }
}
