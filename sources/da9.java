// default package

import java.util.Comparator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class da9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        ea9 ea9Var = (ea9) obj;
        ea9 ea9Var2 = (ea9) obj2;
        if (this.a >= 0) {
            boolean z = ea9Var.l;
            if (z != ea9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = ea9Var.P;
            if (z2 != ea9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = ea9Var.j) != (i4 = ea9Var2.j)) {
                return i3 - i4;
            }
            i = ea9Var.a.lastDrawnPosition;
            i2 = ea9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = ea9Var.l;
            if (z3 != ea9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = ea9Var.i;
            int i6 = ea9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = ea9Var.a.lastDrawnPosition;
            i2 = ea9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
