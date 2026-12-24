// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d62 {
    public final int a;
    public final long b;

    public d62(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static d62 a(Object obj) {
        if (obj instanceof g03) {
            return new d62(2, ((g03) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new d62(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d62.class != obj.getClass()) {
            return false;
        }
        d62 d62Var = (d62) obj;
        return this.b == d62Var.b && this.a == d62Var.a;
    }

    public final int hashCode() {
        return Objects.hash(j19.b(this.a), Long.valueOf(this.b));
    }
}
