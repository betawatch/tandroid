// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l5b {
    public final long a;
    public final int b;

    public l5b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static l5b a(int i, long j) {
        return new l5b(j, i);
    }

    public static l5b b(pa7 pa7Var) {
        if (pa7Var == null) {
            return null;
        }
        TLRPC.Message message = pa7Var.k;
        return (message == null || !(message.isThreadMessage || pa7Var.l3()) || pa7Var.k.fwd_from == null) ? new l5b(pa7.B0(pa7Var.k), pa7Var.f1()) : new l5b(pa7Var.a1(), pa7Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l5b) {
            l5b l5bVar = (l5b) obj;
            if (l5bVar.a == this.a && l5bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
