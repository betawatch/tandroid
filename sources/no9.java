// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class no9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((mo9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final mo9 b(int i) {
        SparseArray sparseArray = this.a;
        mo9 mo9Var = (mo9) sparseArray.get(i);
        if (mo9Var != null) {
            return mo9Var;
        }
        mo9 mo9Var2 = new mo9();
        sparseArray.put(i, mo9Var2);
        return mo9Var2;
    }
}
