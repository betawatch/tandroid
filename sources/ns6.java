// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ns6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public ns6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != ns6.class) {
            return false;
        }
        ns6 ns6Var = (ns6) obj;
        return TextUtils.equals(this.a, ns6Var.a) && this.b == ns6Var.b && this.c == ns6Var.c;
    }

    public final int hashCode() {
        return ((ku2.i(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
