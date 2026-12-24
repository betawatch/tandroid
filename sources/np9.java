// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class np9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((mp9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final mp9 b(int i) {
        SparseArray sparseArray = this.a;
        mp9 mp9Var = (mp9) sparseArray.get(i);
        if (mp9Var != null) {
            return mp9Var;
        }
        mp9 mp9Var2 = new mp9();
        sparseArray.put(i, mp9Var2);
        return mp9Var2;
    }
}
