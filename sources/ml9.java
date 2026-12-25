// default package

import java.util.Comparator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ml9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        nl9 nl9Var = (nl9) obj;
        nl9 nl9Var2 = (nl9) obj2;
        if (this.a >= 0) {
            boolean z = nl9Var.l;
            if (z != nl9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = nl9Var.P;
            if (z2 != nl9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = nl9Var.j) != (i4 = nl9Var2.j)) {
                return i3 - i4;
            }
            i = nl9Var.a.lastDrawnPosition;
            i2 = nl9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = nl9Var.l;
            if (z3 != nl9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = nl9Var.i;
            int i6 = nl9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = nl9Var.a.lastDrawnPosition;
            i2 = nl9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
