// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class u07 {
    public final o27 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final t07 e;
    public final Bundle f;

    public u07(o27 o27Var, int i, int i2, boolean z, t07 t07Var, Bundle bundle) {
        this.a = o27Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = t07Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u07)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        u07 u07Var = (u07) obj;
        t07 t07Var = u07Var.e;
        t07 t07Var2 = this.e;
        return (t07Var2 == null && t07Var == null) ? this.a.equals(u07Var.a) : Objects.equals(t07Var2, t07Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        o27 o27Var = this.a;
        sb.append(o27Var.a.a);
        sb.append(", uid=");
        return dn9.l(sb, o27Var.a.c, "}");
    }
}
