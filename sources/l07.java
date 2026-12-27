// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l07 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public l07(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != l07.class) {
            return false;
        }
        l07 l07Var = (l07) obj;
        return TextUtils.equals(this.a, l07Var.a) && this.b == l07Var.b && this.c == l07Var.c;
    }

    public final int hashCode() {
        return ((sw2.k(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
