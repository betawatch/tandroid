// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u2b {
    public final long a;
    public final int b;

    public u2b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static u2b a(int i, long j) {
        return new u2b(j, i);
    }

    public static u2b b(s87 s87Var) {
        if (s87Var == null) {
            return null;
        }
        TLRPC.Message message = s87Var.k;
        return (message == null || !(message.isThreadMessage || s87Var.k3()) || s87Var.k.fwd_from == null) ? new u2b(s87.B0(s87Var.k), s87Var.e1()) : new u2b(s87Var.Z0(), s87Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u2b) {
            u2b u2bVar = (u2b) obj;
            if (u2bVar.a == this.a && u2bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
