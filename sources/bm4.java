// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bm4 extends la {
    public CharSequence c;
    public ni7 d;
    public ayb e;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bm4)) {
            return false;
        }
        bm4 bm4Var = (bm4) obj;
        int i = bm4Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if ((i2 == 0 || i2 == 4 || i2 == 3 || i2 == 6) && !TextUtils.equals(this.c, bm4Var.c)) {
            return false;
        }
        int i3 = this.a;
        if (i3 == 2) {
            ni7 ni7Var = this.d;
            boolean z = ni7Var == null;
            ni7 ni7Var2 = bm4Var.d;
            if (z != (ni7Var2 == null)) {
                return false;
            }
            if (ni7Var != null && ni7Var.a != ni7Var2.a) {
                return false;
            }
        }
        if (i3 == 5) {
            ayb aybVar = this.e;
            boolean z2 = aybVar == null;
            ayb aybVar2 = bm4Var.e;
            if (z2 != (aybVar2 == null)) {
                return false;
            }
            if (aybVar != null && aybVar.filter.id != aybVar2.filter.id) {
                return false;
            }
        }
        return true;
    }
}
