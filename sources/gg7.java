// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gg7 {
    public long a;
    public long b;

    public static gg7 a(long j, long j2) {
        gg7 gg7Var = new gg7();
        gg7Var.a = j;
        gg7Var.b = j2;
        return gg7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gg7.class == obj.getClass()) {
            gg7 gg7Var = (gg7) obj;
            if (this.a == gg7Var.a && this.b == gg7Var.b) {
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
