// default package

import java.util.Comparator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h89 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        i89 i89Var = (i89) obj;
        i89 i89Var2 = (i89) obj2;
        if (this.a >= 0) {
            boolean z = i89Var.l;
            if (z != i89Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = i89Var.P;
            if (z2 != i89Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = i89Var.j) != (i4 = i89Var2.j)) {
                return i3 - i4;
            }
            i = i89Var.a.lastDrawnPosition;
            i2 = i89Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = i89Var.l;
            if (z3 != i89Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = i89Var.i;
            int i6 = i89Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = i89Var.a.lastDrawnPosition;
            i2 = i89Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
