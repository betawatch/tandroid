// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l07 {
    public final h27 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final k07 e;
    public final Bundle f;

    public l07(h27 h27Var, int i, int i2, boolean z, k07 k07Var, Bundle bundle) {
        this.a = h27Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = k07Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l07)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        l07 l07Var = (l07) obj;
        k07 k07Var = l07Var.e;
        k07 k07Var2 = this.e;
        return (k07Var2 == null && k07Var == null) ? this.a.equals(l07Var.a) : Objects.equals(k07Var2, k07Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        h27 h27Var = this.a;
        sb.append(h27Var.a.a);
        sb.append(", uid=");
        return loa.l(sb, h27Var.a.c, "}");
    }
}
