// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class li7 {
    public final SparseArray a;
    public by3 b;

    public li7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(by3 by3Var, int i, int i2) {
        int a = by3Var.a(i);
        SparseArray sparseArray = this.a;
        li7 li7Var = (li7) sparseArray.get(a);
        if (li7Var == null) {
            li7Var = new li7(1);
            sparseArray.put(by3Var.a(i), li7Var);
        }
        if (i2 > i) {
            li7Var.a(by3Var, i + 1, i2);
        } else {
            li7Var.b = by3Var;
        }
    }
}
