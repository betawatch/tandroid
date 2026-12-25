// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ps7 {
    public long a;
    public long b;

    public static ps7 a(long j, long j2) {
        ps7 ps7Var = new ps7();
        ps7Var.a = j;
        ps7Var.b = j2;
        return ps7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ps7.class == obj.getClass()) {
            ps7 ps7Var = (ps7) obj;
            if (this.a == ps7Var.a && this.b == ps7Var.b) {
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
