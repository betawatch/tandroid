// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r89 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((q89) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final q89 b(int i) {
        SparseArray sparseArray = this.a;
        q89 q89Var = (q89) sparseArray.get(i);
        if (q89Var != null) {
            return q89Var;
        }
        q89 q89Var2 = new q89();
        sparseArray.put(i, q89Var2);
        return q89Var2;
    }
}
