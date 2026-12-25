// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class sfb {
    public final long a;
    public final int b;

    public sfb(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static sfb a(int i, long j) {
        return new sfb(j, i);
    }

    public static sfb b(qh7 qh7Var) {
        if (qh7Var == null) {
            return null;
        }
        TLRPC.Message message = qh7Var.k;
        return (message == null || !(message.isThreadMessage || qh7Var.w3()) || qh7Var.k.fwd_from == null) ? new sfb(qh7.E0(qh7Var.k), qh7Var.i1()) : new sfb(qh7Var.d1(), qh7Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sfb) {
            sfb sfbVar = (sfb) obj;
            if (sfbVar.a == this.a && sfbVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
