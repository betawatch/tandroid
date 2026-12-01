// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b2b {
    public final long a;
    public final int b;

    public b2b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static b2b a(int i, long j) {
        return new b2b(j, i);
    }

    public static b2b b(a87 a87Var) {
        if (a87Var == null) {
            return null;
        }
        TLRPC.Message message = a87Var.k;
        return (message == null || !(message.isThreadMessage || a87Var.k3()) || a87Var.k.fwd_from == null) ? new b2b(a87.B0(a87Var.k), a87Var.e1()) : new b2b(a87Var.Z0(), a87Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b2b) {
            b2b b2bVar = (b2b) obj;
            if (b2bVar.a == this.a && b2bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
