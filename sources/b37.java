// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b37 {
    public final w47 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final a37 e;
    public final Bundle f;

    public b37(w47 w47Var, int i, int i2, boolean z, a37 a37Var, Bundle bundle) {
        this.a = w47Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = a37Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b37)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        b37 b37Var = (b37) obj;
        a37 a37Var = b37Var.e;
        a37 a37Var2 = this.e;
        return (a37Var2 == null && a37Var == null) ? this.a.equals(b37Var.a) : Objects.equals(a37Var2, a37Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        w47 w47Var = this.a;
        sb.append(w47Var.a.a);
        sb.append(", uid=");
        return qs9.k(sb, w47Var.a.c, "}");
    }
}
