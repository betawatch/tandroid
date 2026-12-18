// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iz6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public iz6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != iz6.class) {
            return false;
        }
        iz6 iz6Var = (iz6) obj;
        return TextUtils.equals(this.a, iz6Var.a) && this.b == iz6Var.b && this.c == iz6Var.c;
    }

    public final int hashCode() {
        return ((xv2.k(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
