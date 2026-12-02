// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class gk7 {
    public final SparseArray a;
    public tz3 b;

    public gk7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(tz3 tz3Var, int i, int i2) {
        int a = tz3Var.a(i);
        SparseArray sparseArray = this.a;
        gk7 gk7Var = (gk7) sparseArray.get(a);
        if (gk7Var == null) {
            gk7Var = new gk7(1);
            sparseArray.put(tz3Var.a(i), gk7Var);
        }
        if (i2 > i) {
            gk7Var.a(tz3Var, i + 1, i2);
        } else {
            gk7Var.b = tz3Var;
        }
    }
}
