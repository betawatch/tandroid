// default package

import java.util.Comparator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hl9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        il9 il9Var = (il9) obj;
        il9 il9Var2 = (il9) obj2;
        if (this.a >= 0) {
            boolean z = il9Var.l;
            if (z != il9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = il9Var.P;
            if (z2 != il9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = il9Var.j) != (i4 = il9Var2.j)) {
                return i3 - i4;
            }
            i = il9Var.a.lastDrawnPosition;
            i2 = il9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = il9Var.l;
            if (z3 != il9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = il9Var.i;
            int i6 = il9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = il9Var.a.lastDrawnPosition;
            i2 = il9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
