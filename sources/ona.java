// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ona extends p4a {
    @Override // p4a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || bf2.B((TLRPC.Chat) tLObject);
    }
}
