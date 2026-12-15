// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lna extends m4a {
    @Override // m4a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || bf2.B((TLRPC.Chat) tLObject);
    }
}
