// default package

import java.util.Comparator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l99 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        m99 m99Var = (m99) obj;
        m99 m99Var2 = (m99) obj2;
        if (this.a >= 0) {
            boolean z = m99Var.l;
            if (z != m99Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = m99Var.P;
            if (z2 != m99Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = m99Var.j) != (i4 = m99Var2.j)) {
                return i3 - i4;
            }
            i = m99Var.a.lastDrawnPosition;
            i2 = m99Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = m99Var.l;
            if (z3 != m99Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = m99Var.i;
            int i6 = m99Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = m99Var.a.lastDrawnPosition;
            i2 = m99Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
