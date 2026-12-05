// default package

import java.util.Comparator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kb9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        lb9 lb9Var = (lb9) obj;
        lb9 lb9Var2 = (lb9) obj2;
        if (this.a >= 0) {
            boolean z = lb9Var.l;
            if (z != lb9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = lb9Var.P;
            if (z2 != lb9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = lb9Var.j) != (i4 = lb9Var2.j)) {
                return i3 - i4;
            }
            i = lb9Var.a.lastDrawnPosition;
            i2 = lb9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = lb9Var.l;
            if (z3 != lb9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = lb9Var.i;
            int i6 = lb9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = lb9Var.a.lastDrawnPosition;
            i2 = lb9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
