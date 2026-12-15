// default package

import java.util.Comparator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ud9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        vd9 vd9Var = (vd9) obj;
        vd9 vd9Var2 = (vd9) obj2;
        if (this.a >= 0) {
            boolean z = vd9Var.l;
            if (z != vd9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = vd9Var.P;
            if (z2 != vd9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = vd9Var.j) != (i4 = vd9Var2.j)) {
                return i3 - i4;
            }
            i = vd9Var.a.lastDrawnPosition;
            i2 = vd9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = vd9Var.l;
            if (z3 != vd9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = vd9Var.i;
            int i6 = vd9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = vd9Var.a.lastDrawnPosition;
            i2 = vd9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
