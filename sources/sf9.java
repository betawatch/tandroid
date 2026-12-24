// default package

import java.util.Comparator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sf9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        tf9 tf9Var = (tf9) obj;
        tf9 tf9Var2 = (tf9) obj2;
        if (this.a >= 0) {
            boolean z = tf9Var.l;
            if (z != tf9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = tf9Var.P;
            if (z2 != tf9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = tf9Var.j) != (i4 = tf9Var2.j)) {
                return i3 - i4;
            }
            i = tf9Var.a.lastDrawnPosition;
            i2 = tf9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = tf9Var.l;
            if (z3 != tf9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = tf9Var.i;
            int i6 = tf9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = tf9Var.a.lastDrawnPosition;
            i2 = tf9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
