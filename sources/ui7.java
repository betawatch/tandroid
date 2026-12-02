// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ui7 {
    public long a;
    public long b;

    public static ui7 a(long j, long j2) {
        ui7 ui7Var = new ui7();
        ui7Var.a = j;
        ui7Var.b = j2;
        return ui7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ui7.class == obj.getClass()) {
            ui7 ui7Var = (ui7) obj;
            if (this.a == ui7Var.a && this.b == ui7Var.b) {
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
