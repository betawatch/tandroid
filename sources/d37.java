// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d37 {
    public final y47 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final c37 e;
    public final Bundle f;

    public d37(y47 y47Var, int i, int i2, boolean z, c37 c37Var, Bundle bundle) {
        this.a = y47Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = c37Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d37)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        d37 d37Var = (d37) obj;
        c37 c37Var = d37Var.e;
        c37 c37Var2 = this.e;
        return (c37Var2 == null && c37Var == null) ? this.a.equals(d37Var.a) : Objects.equals(c37Var2, c37Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        y47 y47Var = this.a;
        sb.append(y47Var.a.a);
        sb.append(", uid=");
        return ss9.k(sb, y47Var.a.c, "}");
    }
}
