// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ro6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public ro6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != ro6.class) {
            return false;
        }
        ro6 ro6Var = (ro6) obj;
        return TextUtils.equals(this.a, ro6Var.a) && this.b == ro6Var.b && this.c == ro6Var.c;
    }

    public final int hashCode() {
        return ((ht2.j(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
