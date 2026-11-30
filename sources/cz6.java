// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cz6 {
    public final w07 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final bz6 e;
    public final Bundle f;

    public cz6(w07 w07Var, int i, int i2, boolean z, bz6 bz6Var, Bundle bundle) {
        this.a = w07Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = bz6Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cz6)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        cz6 cz6Var = (cz6) obj;
        bz6 bz6Var = cz6Var.e;
        bz6 bz6Var2 = this.e;
        return (bz6Var2 == null && bz6Var == null) ? this.a.equals(cz6Var.a) : Objects.equals(bz6Var2, bz6Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        w07 w07Var = this.a;
        sb.append(w07Var.a.a);
        sb.append(", uid=");
        return jl9.k(sb, w07Var.a.c, "}");
    }
}
