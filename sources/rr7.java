// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rr7 {
    public long a;
    public long b;

    public static rr7 a(long j, long j2) {
        rr7 rr7Var = new rr7();
        rr7Var.a = j;
        rr7Var.b = j2;
        return rr7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rr7.class == obj.getClass()) {
            rr7 rr7Var = (rr7) obj;
            if (this.a == rr7Var.a && this.b == rr7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b));
    }

    public final String toString() {
        return "TopicKey{dialogId=" + this.a + ", topicId=" + this.b + '}';
    }
}
