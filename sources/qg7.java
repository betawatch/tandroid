// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qg7 {
    public long a;
    public long b;

    public static qg7 a(long j, long j2) {
        qg7 qg7Var = new qg7();
        qg7Var.a = j;
        qg7Var.b = j2;
        return qg7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qg7.class == obj.getClass()) {
            qg7 qg7Var = (qg7) obj;
            if (this.a == qg7Var.a && this.b == qg7Var.b) {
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
