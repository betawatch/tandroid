// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tja extends b1a {
    @Override // b1a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || ne2.B((TLRPC.Chat) tLObject);
    }
}
