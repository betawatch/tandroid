// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qb0 extends w33 {
    public final Context a;
    public final jl2 b;
    public final jl2 c;
    public final String d;

    public qb0(Context context, jl2 jl2Var, jl2 jl2Var2, String str) {
        if (context == null) {
            i3g.j("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (jl2Var == null) {
            i3g.j("Null wallClock");
            throw null;
        }
        this.b = jl2Var;
        if (jl2Var2 == null) {
            i3g.j("Null monotonicClock");
            throw null;
        }
        this.c = jl2Var2;
        if (str != null) {
            this.d = str;
        } else {
            i3g.j("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w33) {
            qb0 qb0Var = (qb0) ((w33) obj);
            if (this.a.equals(qb0Var.a) && this.b.equals(qb0Var.b) && this.c.equals(qb0Var.c) && this.d.equals(qb0Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return h50.k(sb, this.d, "}");
    }
}
