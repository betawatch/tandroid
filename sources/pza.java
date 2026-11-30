// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pza {
    public final long a;
    public final int b;

    public pza(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static pza a(int i, long j) {
        return new pza(j, i);
    }

    public static pza b(y57 y57Var) {
        if (y57Var == null) {
            return null;
        }
        TLRPC.Message message = y57Var.k;
        return (message == null || !(message.isThreadMessage || y57Var.k3()) || y57Var.k.fwd_from == null) ? new pza(y57.B0(y57Var.k), y57Var.e1()) : new pza(y57Var.Z0(), y57Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pza) {
            pza pzaVar = (pza) obj;
            if (pzaVar.a == this.a && pzaVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
