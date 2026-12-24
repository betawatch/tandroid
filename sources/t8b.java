// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t8b {
    public final long a;
    public final int b;

    public t8b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static t8b a(int i, long j) {
        return new t8b(j, i);
    }

    public static t8b b(fc7 fc7Var) {
        if (fc7Var == null) {
            return null;
        }
        TLRPC.Message message = fc7Var.k;
        return (message == null || !(message.isThreadMessage || fc7Var.u3()) || fc7Var.k.fwd_from == null) ? new t8b(fc7.E0(fc7Var.k), fc7Var.i1()) : new t8b(fc7Var.d1(), fc7Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t8b) {
            t8b t8bVar = (t8b) obj;
            if (t8bVar.a == this.a && t8bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
