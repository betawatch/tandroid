// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qq6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public qq6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != qq6.class) {
            return false;
        }
        qq6 qq6Var = (qq6) obj;
        return TextUtils.equals(this.a, qq6Var.a) && this.b == qq6Var.b && this.c == qq6Var.c;
    }

    public final int hashCode() {
        return ((wt2.j(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
