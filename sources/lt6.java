// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lt6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public lt6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != lt6.class) {
            return false;
        }
        lt6 lt6Var = (lt6) obj;
        return TextUtils.equals(this.a, lt6Var.a) && this.b == lt6Var.b && this.c == lt6Var.c;
    }

    public final int hashCode() {
        return ((zu2.h(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
