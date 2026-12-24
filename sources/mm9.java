// default package

import java.util.Comparator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mm9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        nm9 nm9Var = (nm9) obj;
        nm9 nm9Var2 = (nm9) obj2;
        if (this.a >= 0) {
            boolean z = nm9Var.l;
            if (z != nm9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = nm9Var.P;
            if (z2 != nm9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = nm9Var.j) != (i4 = nm9Var2.j)) {
                return i3 - i4;
            }
            i = nm9Var.a.lastDrawnPosition;
            i2 = nm9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = nm9Var.l;
            if (z3 != nm9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = nm9Var.i;
            int i6 = nm9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = nm9Var.a.lastDrawnPosition;
            i2 = nm9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
