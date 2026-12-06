// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e42 {
    public final int a;
    public final long b;

    public e42(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static e42 a(Object obj) {
        if (obj instanceof kx2) {
            return new e42(2, ((kx2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new e42(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e42.class != obj.getClass()) {
            return false;
        }
        e42 e42Var = (e42) obj;
        return this.b == e42Var.b && this.a == e42Var.a;
    }

    public final int hashCode() {
        return Objects.hash(er8.b(this.a), Long.valueOf(this.b));
    }
}
