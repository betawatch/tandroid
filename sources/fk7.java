// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fk7 {
    public long a;
    public long b;

    public static fk7 a(long j, long j2) {
        fk7 fk7Var = new fk7();
        fk7Var.a = j;
        fk7Var.b = j2;
        return fk7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fk7.class == obj.getClass()) {
            fk7 fk7Var = (fk7) obj;
            if (this.a == fk7Var.a && this.b == fk7Var.b) {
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
