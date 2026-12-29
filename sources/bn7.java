// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bn7 {
    public long a;
    public long b;

    public static bn7 a(long j, long j2) {
        bn7 bn7Var = new bn7();
        bn7Var.a = j;
        bn7Var.b = j2;
        return bn7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bn7.class == obj.getClass()) {
            bn7 bn7Var = (bn7) obj;
            if (this.a == bn7Var.a && this.b == bn7Var.b) {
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
