// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class by6 {
    public final vz6 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final ay6 e;
    public final Bundle f;

    public by6(vz6 vz6Var, int i, int i2, boolean z, ay6 ay6Var, Bundle bundle) {
        this.a = vz6Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = ay6Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof by6)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        by6 by6Var = (by6) obj;
        ay6 ay6Var = by6Var.e;
        ay6 ay6Var2 = this.e;
        return (ay6Var2 == null && ay6Var == null) ? this.a.equals(by6Var.a) : Objects.equals(ay6Var2, ay6Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        vz6 vz6Var = this.a;
        sb.append(vz6Var.a.a);
        sb.append(", uid=");
        return ck9.l(sb, vz6Var.a.c, "}");
    }
}
