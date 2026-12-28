// default package

import java.util.Comparator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fd9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        gd9 gd9Var = (gd9) obj;
        gd9 gd9Var2 = (gd9) obj2;
        if (this.a >= 0) {
            boolean z = gd9Var.l;
            if (z != gd9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = gd9Var.P;
            if (z2 != gd9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = gd9Var.j) != (i4 = gd9Var2.j)) {
                return i3 - i4;
            }
            i = gd9Var.a.lastDrawnPosition;
            i2 = gd9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = gd9Var.l;
            if (z3 != gd9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = gd9Var.i;
            int i6 = gd9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = gd9Var.a.lastDrawnPosition;
            i2 = gd9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
