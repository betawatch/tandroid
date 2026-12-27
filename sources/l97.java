// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l97 {
    public final fb7 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final k97 e;
    public final Bundle f;

    public l97(fb7 fb7Var, int i, int i2, boolean z, k97 k97Var, Bundle bundle) {
        this.a = fb7Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = k97Var;
        this.f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l97)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        l97 l97Var = (l97) obj;
        k97 k97Var = l97Var.e;
        k97 k97Var2 = this.e;
        return (k97Var2 == null && k97Var == null) ? this.a.equals(l97Var.a) : Objects.equals(k97Var2, k97Var);
    }

    public final int hashCode() {
        return Objects.hash(this.e, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        fb7 fb7Var = this.a;
        sb.append(fb7Var.a.a);
        sb.append(", uid=");
        return uwb.j(sb, fb7Var.a.c, "}");
    }
}
