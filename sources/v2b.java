// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v2b {
    public final long a;
    public final int b;

    public v2b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static v2b a(int i, long j) {
        return new v2b(j, i);
    }

    public static v2b b(t87 t87Var) {
        if (t87Var == null) {
            return null;
        }
        TLRPC.Message message = t87Var.k;
        return (message == null || !(message.isThreadMessage || t87Var.k3()) || t87Var.k.fwd_from == null) ? new v2b(t87.B0(t87Var.k), t87Var.e1()) : new v2b(t87Var.Z0(), t87Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v2b) {
            v2b v2bVar = (v2b) obj;
            if (v2bVar.a == this.a && v2bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
