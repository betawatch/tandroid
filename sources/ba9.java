// default package

import java.util.Comparator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ba9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        ca9 ca9Var = (ca9) obj;
        ca9 ca9Var2 = (ca9) obj2;
        if (this.a >= 0) {
            boolean z = ca9Var.l;
            if (z != ca9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = ca9Var.P;
            if (z2 != ca9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = ca9Var.j) != (i4 = ca9Var2.j)) {
                return i3 - i4;
            }
            i = ca9Var.a.lastDrawnPosition;
            i2 = ca9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = ca9Var.l;
            if (z3 != ca9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = ca9Var.i;
            int i6 = ca9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = ca9Var.a.lastDrawnPosition;
            i2 = ca9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
