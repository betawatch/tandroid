// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
