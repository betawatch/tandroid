// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ls7 {
    public long a;
    public long b;

    public static ls7 a(long j, long j2) {
        ls7 ls7Var = new ls7();
        ls7Var.a = j;
        ls7Var.b = j2;
        return ls7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ls7.class == obj.getClass()) {
            ls7 ls7Var = (ls7) obj;
            if (this.a == ls7Var.a && this.b == ls7Var.b) {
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
