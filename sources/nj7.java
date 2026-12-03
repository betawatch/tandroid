// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nj7 {
    public long a;
    public long b;

    public static nj7 a(long j, long j2) {
        nj7 nj7Var = new nj7();
        nj7Var.a = j;
        nj7Var.b = j2;
        return nj7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nj7.class == obj.getClass()) {
            nj7 nj7Var = (nj7) obj;
            if (this.a == nj7Var.a && this.b == nj7Var.b) {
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
