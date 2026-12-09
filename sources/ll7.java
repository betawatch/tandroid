// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ll7 {
    public long a;
    public long b;

    public static ll7 a(long j, long j2) {
        ll7 ll7Var = new ll7();
        ll7Var.a = j;
        ll7Var.b = j2;
        return ll7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ll7.class == obj.getClass()) {
            ll7 ll7Var = (ll7) obj;
            if (this.a == ll7Var.a && this.b == ll7Var.b) {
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
