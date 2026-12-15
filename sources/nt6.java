// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        return ((zu2.h(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
