// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class th7 {
    public long a;
    public long b;

    public static th7 a(long j, long j2) {
        th7 th7Var = new th7();
        th7Var.a = j;
        th7Var.b = j2;
        return th7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && th7.class == obj.getClass()) {
            th7 th7Var = (th7) obj;
            if (this.a == th7Var.a && this.b == th7Var.b) {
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
