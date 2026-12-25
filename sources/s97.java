// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s97 {
    public final mb7 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final r97 e;
    public final Bundle f;

    public s97(mb7 mb7Var, int i, int i2, boolean z, r97 r97Var, Bundle bundle) {
        this.a = mb7Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = r97Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s97)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        s97 s97Var = (s97) obj;
        r97 r97Var = s97Var.e;
        r97 r97Var2 = this.e;
        return (r97Var2 == null && r97Var == null) ? this.a.equals(s97Var.a) : Objects.equals(r97Var2, r97Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        mb7 mb7Var = this.a;
        sb.append(mb7Var.a.a);
        sb.append(", uid=");
        return bxb.j(sb, mb7Var.a.c, "}");
    }
}
