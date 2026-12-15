// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kt6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public kt6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != kt6.class) {
            return false;
        }
        kt6 kt6Var = (kt6) obj;
        return TextUtils.equals(this.a, kt6Var.a) && this.b == kt6Var.b && this.c == kt6Var.c;
    }

    public final int hashCode() {
        return ((zu2.h(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
