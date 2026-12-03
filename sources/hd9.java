// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
