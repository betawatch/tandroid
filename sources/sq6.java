// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class sq6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public sq6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != sq6.class) {
            return false;
        }
        sq6 sq6Var = (sq6) obj;
        return TextUtils.equals(this.a, sq6Var.a) && this.b == sq6Var.b && this.c == sq6Var.c;
    }

    public final int hashCode() {
        return ((zt2.i(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
