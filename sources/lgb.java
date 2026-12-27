// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lgb {
    public final long a;
    public final int b;

    public lgb(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static lgb a(int i, long j) {
        return new lgb(j, i);
    }

    public static lgb b(vh7 vh7Var) {
        if (vh7Var == null) {
            return null;
        }
        TLRPC.Message message = vh7Var.k;
        return (message == null || !(message.isThreadMessage || vh7Var.w3()) || vh7Var.k.fwd_from == null) ? new lgb(vh7.E0(vh7Var.k), vh7Var.i1()) : new lgb(vh7Var.d1(), vh7Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lgb) {
            lgb lgbVar = (lgb) obj;
            if (lgbVar.a == this.a && lgbVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
