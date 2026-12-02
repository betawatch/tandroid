// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rq6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public rq6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != rq6.class) {
            return false;
        }
        rq6 rq6Var = (rq6) obj;
        return TextUtils.equals(this.a, rq6Var.a) && this.b == rq6Var.b && this.c == rq6Var.c;
    }

    public final int hashCode() {
        return ((wt2.j(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
