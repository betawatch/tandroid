// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class up4 extends na {
    public CharSequence c;
    public cp7 d;
    public g1c e;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof up4)) {
            return false;
        }
        up4 up4Var = (up4) obj;
        int i = up4Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if ((i2 == 0 || i2 == 4 || i2 == 3 || i2 == 6) && !TextUtils.equals(this.c, up4Var.c)) {
            return false;
        }
        int i3 = this.a;
        if (i3 == 2) {
            cp7 cp7Var = this.d;
            boolean z = cp7Var == null;
            cp7 cp7Var2 = up4Var.d;
            if (z != (cp7Var2 == null)) {
                return false;
            }
            if (cp7Var != null && cp7Var.a != cp7Var2.a) {
                return false;
            }
        }
        if (i3 == 5) {
            g1c g1cVar = this.e;
            boolean z2 = g1cVar == null;
            g1c g1cVar2 = up4Var.e;
            if (z2 != (g1cVar2 == null)) {
                return false;
            }
            if (g1cVar != null && g1cVar.filter.id != g1cVar2.filter.id) {
                return false;
            }
        }
        return true;
    }
}
