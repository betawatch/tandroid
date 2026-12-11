// default package

import java.util.Comparator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pc9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        qc9 qc9Var = (qc9) obj;
        qc9 qc9Var2 = (qc9) obj2;
        if (this.a >= 0) {
            boolean z = qc9Var.l;
            if (z != qc9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = qc9Var.P;
            if (z2 != qc9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = qc9Var.j) != (i4 = qc9Var2.j)) {
                return i3 - i4;
            }
            i = qc9Var.a.lastDrawnPosition;
            i2 = qc9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = qc9Var.l;
            if (z3 != qc9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = qc9Var.i;
            int i6 = qc9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = qc9Var.a.lastDrawnPosition;
            i2 = qc9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
