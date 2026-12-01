// default package

import java.util.Comparator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class j99 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        k99 k99Var = (k99) obj;
        k99 k99Var2 = (k99) obj2;
        if (this.a >= 0) {
            boolean z = k99Var.l;
            if (z != k99Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = k99Var.P;
            if (z2 != k99Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = k99Var.j) != (i4 = k99Var2.j)) {
                return i3 - i4;
            }
            i = k99Var.a.lastDrawnPosition;
            i2 = k99Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = k99Var.l;
            if (z3 != k99Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = k99Var.i;
            int i6 = k99Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = k99Var.a.lastDrawnPosition;
            i2 = k99Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
