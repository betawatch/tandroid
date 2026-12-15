// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bm7 {
    public long a;
    public long b;

    public static bm7 a(long j, long j2) {
        bm7 bm7Var = new bm7();
        bm7Var.a = j;
        bm7Var.b = j2;
        return bm7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bm7.class == obj.getClass()) {
            bm7 bm7Var = (bm7) obj;
            if (this.a == bm7Var.a && this.b == bm7Var.b) {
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
