// default package

import java.util.Comparator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gm9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        hm9 hm9Var = (hm9) obj;
        hm9 hm9Var2 = (hm9) obj2;
        if (this.a >= 0) {
            boolean z = hm9Var.l;
            if (z != hm9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = hm9Var.P;
            if (z2 != hm9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = hm9Var.j) != (i4 = hm9Var2.j)) {
                return i3 - i4;
            }
            i = hm9Var.a.lastDrawnPosition;
            i2 = hm9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = hm9Var.l;
            if (z3 != hm9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = hm9Var.i;
            int i6 = hm9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = hm9Var.a.lastDrawnPosition;
            i2 = hm9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
