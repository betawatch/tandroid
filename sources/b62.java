// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b62 {
    public final int a;
    public final long b;

    public b62(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static b62 a(Object obj) {
        if (obj instanceof e03) {
            return new b62(2, ((e03) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new b62(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b62.class != obj.getClass()) {
            return false;
        }
        b62 b62Var = (b62) obj;
        return this.b == b62Var.b && this.a == b62Var.a;
    }

    public final int hashCode() {
        return Objects.hash(k09.b(this.a), Long.valueOf(this.b));
    }
}
