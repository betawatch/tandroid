// default package

import java.util.Comparator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b79 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        c79 c79Var = (c79) obj;
        c79 c79Var2 = (c79) obj2;
        if (this.a >= 0) {
            boolean z = c79Var.l;
            if (z != c79Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = c79Var.P;
            if (z2 != c79Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = c79Var.j) != (i4 = c79Var2.j)) {
                return i3 - i4;
            }
            i = c79Var.a.lastDrawnPosition;
            i2 = c79Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = c79Var.l;
            if (z3 != c79Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = c79Var.i;
            int i6 = c79Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = c79Var.a.lastDrawnPosition;
            i2 = c79Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
