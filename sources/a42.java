// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class a42 {
    public final int a;
    public final long b;

    public a42(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static a42 a(Object obj) {
        if (obj instanceof gx2) {
            return new a42(2, ((gx2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new a42(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a42.class != obj.getClass()) {
            return false;
        }
        a42 a42Var = (a42) obj;
        return this.b == a42Var.b && this.a == a42Var.a;
    }

    public final int hashCode() {
        return Objects.hash(op8.b(this.a), Long.valueOf(this.b));
    }
}
