// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h4b {
    public final long a;
    public final int b;

    public h4b(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static h4b a(int i, long j) {
        return new h4b(j, i);
    }

    public static h4b b(e97 e97Var) {
        if (e97Var == null) {
            return null;
        }
        TLRPC.Message message = e97Var.k;
        return (message == null || !(message.isThreadMessage || e97Var.l3()) || e97Var.k.fwd_from == null) ? new h4b(e97.B0(e97Var.k), e97Var.f1()) : new h4b(e97Var.a1(), e97Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h4b) {
            h4b h4bVar = (h4b) obj;
            if (h4bVar.a == this.a && h4bVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
