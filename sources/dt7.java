// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dt7 {
    public long a;
    public long b;

    public static dt7 a(long j, long j2) {
        dt7 dt7Var = new dt7();
        dt7Var.a = j;
        dt7Var.b = j2;
        return dt7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dt7.class == obj.getClass()) {
            dt7 dt7Var = (dt7) obj;
            if (this.a == dt7Var.a && this.b == dt7Var.b) {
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
