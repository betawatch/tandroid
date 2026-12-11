// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e42 {
    public final int a;
    public final long b;

    public e42(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static e42 a(Object obj) {
        if (obj instanceof mx2) {
            return new e42(2, ((mx2) obj).a);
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
        return Objects.hash(zr8.b(this.a), Long.valueOf(this.b));
    }
}
