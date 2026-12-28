// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pl5 {
    public final long a;
    public final int b;

    public pl5(TLRPC.Message message) {
        long E0 = xa7.E0(message);
        int i = message.id;
        this.a = E0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pl5.class == obj.getClass()) {
            pl5 pl5Var = (pl5) obj;
            if (this.a == pl5Var.a && this.b == pl5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
