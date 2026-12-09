// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i42 {
    public final int a;
    public final long b;

    public i42(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static i42 a(Object obj) {
        if (obj instanceof px2) {
            return new i42(2, ((px2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new i42(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i42.class != obj.getClass()) {
            return false;
        }
        i42 i42Var = (i42) obj;
        return this.b == i42Var.b && this.a == i42Var.a;
    }

    public final int hashCode() {
        return Objects.hash(js8.b(this.a), Long.valueOf(this.b));
    }
}
