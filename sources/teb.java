// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class teb {
    public final long a;
    public final int b;

    public teb(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static teb a(int i, long j) {
        return new teb(j, i);
    }

    public static teb b(ug7 ug7Var) {
        if (ug7Var == null) {
            return null;
        }
        TLRPC.Message message = ug7Var.k;
        return (message == null || !(message.isThreadMessage || ug7Var.p3()) || ug7Var.k.fwd_from == null) ? new teb(ug7.B0(ug7Var.k), ug7Var.f1()) : new teb(ug7Var.a1(), ug7Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof teb) {
            teb tebVar = (teb) obj;
            if (tebVar.a == this.a && tebVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
