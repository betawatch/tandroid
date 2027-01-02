// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ey6 {
    public final zz6 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final dy6 e;
    public final Bundle f;

    public ey6(zz6 zz6Var, int i, int i2, boolean z, dy6 dy6Var, Bundle bundle) {
        this.a = zz6Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = dy6Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ey6)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        ey6 ey6Var = (ey6) obj;
        dy6 dy6Var = ey6Var.e;
        dy6 dy6Var2 = this.e;
        return (dy6Var2 == null && dy6Var == null) ? this.a.equals(ey6Var.a) : Objects.equals(dy6Var2, dy6Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        zz6 zz6Var = this.a;
        sb.append(zz6Var.a.a);
        sb.append(", uid=");
        return dja.k(sb, zz6Var.a.c, "}");
    }
}
