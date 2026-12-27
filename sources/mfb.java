// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mfb {
    public final long a;
    public final int b;

    public mfb(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static mfb a(int i, long j) {
        return new mfb(j, i);
    }

    public static mfb b(hh7 hh7Var) {
        if (hh7Var == null) {
            return null;
        }
        TLRPC.Message message = hh7Var.k;
        return (message == null || !(message.isThreadMessage || hh7Var.w3()) || hh7Var.k.fwd_from == null) ? new mfb(hh7.E0(hh7Var.k), hh7Var.i1()) : new mfb(hh7Var.d1(), hh7Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mfb) {
            mfb mfbVar = (mfb) obj;
            if (mfbVar.a == this.a && mfbVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
