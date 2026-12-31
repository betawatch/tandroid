// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jc9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((ic9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final ic9 b(int i) {
        SparseArray sparseArray = this.a;
        ic9 ic9Var = (ic9) sparseArray.get(i);
        if (ic9Var != null) {
            return ic9Var;
        }
        ic9 ic9Var2 = new ic9();
        sparseArray.put(i, ic9Var2);
        return ic9Var2;
    }
}
