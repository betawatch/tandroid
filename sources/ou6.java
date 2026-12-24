// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ou6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public ou6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != ou6.class) {
            return false;
        }
        ou6 ou6Var = (ou6) obj;
        return TextUtils.equals(this.a, ou6Var.a) && this.b == ou6Var.b && this.c == ou6Var.c;
    }

    public final int hashCode() {
        return ((xu2.h(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
