// default package

import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fc0 {
    public final cn2 a;
    public final HashMap b;

    public fc0(cn2 cn2Var, HashMap hashMap) {
        this.a = cn2Var;
        this.b = hashMap;
    }

    public final long a(i29 i29Var, long j, int i) {
        long u = j - this.a.u();
        gc0 gc0Var = (gc0) this.b.get(i29Var);
        long j2 = gc0Var.a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i - 1) * j2 * Math.max(1.0d, 9.210340371976184d / Math.log((j2 > 1 ? j2 : 2L) * r12))), u), gc0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fc0)) {
            return false;
        }
        fc0 fc0Var = (fc0) obj;
        return this.a.equals(fc0Var.a) && this.b.equals(fc0Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
