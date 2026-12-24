// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t07 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public t07(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != t07.class) {
            return false;
        }
        t07 t07Var = (t07) obj;
        return TextUtils.equals(this.a, t07Var.a) && this.b == t07Var.b && this.c == t07Var.c;
    }

    public final int hashCode() {
        return ((ax2.k(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
