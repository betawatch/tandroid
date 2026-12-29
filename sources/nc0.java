// default package

import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nc0 {
    public final jl2 a;
    public final HashMap b;

    public nc0(jl2 jl2Var, HashMap hashMap) {
        this.a = jl2Var;
        this.b = hashMap;
    }

    public final long a(ww8 ww8Var, long j, int i) {
        long f = j - this.a.f();
        oc0 oc0Var = (oc0) this.b.get(ww8Var);
        long j2 = oc0Var.a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i - 1) * j2 * Math.max(1.0d, 9.210340371976184d / Math.log((j2 > 1 ? j2 : 2L) * r12))), f), oc0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nc0)) {
            return false;
        }
        nc0 nc0Var = (nc0) obj;
        return this.a.equals(nc0Var.a) && this.b.equals(nc0Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
