// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uu6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public uu6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != uu6.class) {
            return false;
        }
        uu6 uu6Var = (uu6) obj;
        return TextUtils.equals(this.a, uu6Var.a) && this.b == uu6Var.b && this.c == uu6Var.c;
    }

    public final int hashCode() {
        return ((eu2.k(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
