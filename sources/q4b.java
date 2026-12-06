// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q4b {
    public final long a;
    public final int b;

    public q4b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static q4b a(int i, long j) {
        return new q4b(j, i);
    }

    public static q4b b(k97 k97Var) {
        if (k97Var == null) {
            return null;
        }
        TLRPC.Message message = k97Var.k;
        return (message == null || !(message.isThreadMessage || k97Var.l3()) || k97Var.k.fwd_from == null) ? new q4b(k97.B0(k97Var.k), k97Var.f1()) : new q4b(k97Var.a1(), k97Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q4b) {
            q4b q4bVar = (q4b) obj;
            if (q4bVar.a == this.a && q4bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
