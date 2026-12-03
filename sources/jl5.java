// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jl5 {
    public final cr4 a;
    public final String b;
    public final String c;

    public jl5(cr4 cr4Var, String str, String str2) {
        br4 a = cr4Var.a();
        a.a = null;
        a.l = null;
        this.a = new cr4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl5)) {
            return false;
        }
        jl5 jl5Var = (jl5) obj;
        return this.a.equals(jl5Var.a) && Objects.equals(this.b, jl5Var.b) && Objects.equals(this.c, jl5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
