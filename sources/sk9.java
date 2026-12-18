// default package

import java.util.Comparator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sk9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        tk9 tk9Var = (tk9) obj;
        tk9 tk9Var2 = (tk9) obj2;
        if (this.a >= 0) {
            boolean z = tk9Var.l;
            if (z != tk9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = tk9Var.P;
            if (z2 != tk9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = tk9Var.j) != (i4 = tk9Var2.j)) {
                return i3 - i4;
            }
            i = tk9Var.a.lastDrawnPosition;
            i2 = tk9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = tk9Var.l;
            if (z3 != tk9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = tk9Var.i;
            int i6 = tk9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = tk9Var.a.lastDrawnPosition;
            i2 = tk9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
