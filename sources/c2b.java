// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class c2b {
    public final long a;
    public final int b;

    public c2b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static c2b a(int i, long j) {
        return new c2b(j, i);
    }

    public static c2b b(z77 z77Var) {
        if (z77Var == null) {
            return null;
        }
        TLRPC.Message message = z77Var.k;
        return (message == null || !(message.isThreadMessage || z77Var.k3()) || z77Var.k.fwd_from == null) ? new c2b(z77.B0(z77Var.k), z77Var.e1()) : new c2b(z77Var.Z0(), z77Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c2b) {
            c2b c2bVar = (c2b) obj;
            if (c2bVar.a == this.a && c2bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
