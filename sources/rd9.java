// default package

import java.util.Comparator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rd9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        sd9 sd9Var = (sd9) obj;
        sd9 sd9Var2 = (sd9) obj2;
        if (this.a >= 0) {
            boolean z = sd9Var.l;
            if (z != sd9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = sd9Var.P;
            if (z2 != sd9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = sd9Var.j) != (i4 = sd9Var2.j)) {
                return i3 - i4;
            }
            i = sd9Var.a.lastDrawnPosition;
            i2 = sd9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = sd9Var.l;
            if (z3 != sd9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = sd9Var.i;
            int i6 = sd9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = sd9Var.a.lastDrawnPosition;
            i2 = sd9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
