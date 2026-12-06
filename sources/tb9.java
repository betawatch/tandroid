// default package

import java.util.Comparator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tb9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        ub9 ub9Var = (ub9) obj;
        ub9 ub9Var2 = (ub9) obj2;
        if (this.a >= 0) {
            boolean z = ub9Var.l;
            if (z != ub9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = ub9Var.P;
            if (z2 != ub9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = ub9Var.j) != (i4 = ub9Var2.j)) {
                return i3 - i4;
            }
            i = ub9Var.a.lastDrawnPosition;
            i2 = ub9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = ub9Var.l;
            if (z3 != ub9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = ub9Var.i;
            int i6 = ub9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = ub9Var.a.lastDrawnPosition;
            i2 = ub9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
