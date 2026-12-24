// default package

import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dn7 {
    public long a;
    public long b;

    public static dn7 a(long j, long j2) {
        dn7 dn7Var = new dn7();
        dn7Var.a = j;
        dn7Var.b = j2;
        return dn7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dn7.class == obj.getClass()) {
            dn7 dn7Var = (dn7) obj;
            if (this.a == dn7Var.a && this.b == dn7Var.b) {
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
