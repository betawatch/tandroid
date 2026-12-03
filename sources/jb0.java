// default package

import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jb0 {
    public final fl2 a;
    public final HashMap b;

    public jb0(fl2 fl2Var, HashMap hashMap) {
        this.a = fl2Var;
        this.b = hashMap;
    }

    public final long a(wr8 wr8Var, long j, int i) {
        long e = j - this.a.e();
        kb0 kb0Var = (kb0) this.b.get(wr8Var);
        long j2 = kb0Var.a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i - 1) * j2 * Math.max(1.0d, 9.210340371976184d / Math.log((j2 > 1 ? j2 : 2L) * r12))), e), kb0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jb0)) {
            return false;
        }
        jb0 jb0Var = (jb0) obj;
        return this.a.equals(jb0Var.a) && this.b.equals(jb0Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
