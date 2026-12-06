// default package

import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ob0 {
    public final jl2 a;
    public final HashMap b;

    public ob0(jl2 jl2Var, HashMap hashMap) {
        this.a = jl2Var;
        this.b = hashMap;
    }

    public final long a(mt8 mt8Var, long j, int i) {
        long d = j - this.a.d();
        pb0 pb0Var = (pb0) this.b.get(mt8Var);
        long j2 = pb0Var.a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i - 1) * j2 * Math.max(1.0d, 9.210340371976184d / Math.log((j2 > 1 ? j2 : 2L) * r12))), d), pb0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ob0)) {
            return false;
        }
        ob0 ob0Var = (ob0) obj;
        return this.a.equals(ob0Var.a) && this.b.equals(ob0Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
