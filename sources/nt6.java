// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nt6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public nt6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != nt6.class) {
            return false;
        }
        nt6 nt6Var = (nt6) obj;
        return TextUtils.equals(this.a, nt6Var.a) && this.b == nt6Var.b && this.c == nt6Var.c;
    }

    public final int hashCode() {
        return ((du2.k(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
