// default package

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class oj7 {
    public long a;
    public long b;

    public static oj7 a(long j, long j2) {
        oj7 oj7Var = new oj7();
        oj7Var.a = j;
        oj7Var.b = j2;
        return oj7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oj7.class == obj.getClass()) {
            oj7 oj7Var = (oj7) obj;
            if (this.a == oj7Var.a && this.b == oj7Var.b) {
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
