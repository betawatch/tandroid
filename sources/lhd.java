// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lhd {
    public final hp a;
    public final xb4 b;

    public /* synthetic */ lhd(hp hpVar, xb4 xb4Var) {
        this.a = hpVar;
        this.b = xb4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lhd)) {
            return false;
        }
        lhd lhdVar = (lhd) obj;
        return h6f.a(this.a, lhdVar.a) && h6f.a(this.b, lhdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        xt4 xt4Var = new xt4(this);
        xt4Var.e(this.a, "key");
        xt4Var.e(this.b, "feature");
        return xt4Var.toString();
    }
}
