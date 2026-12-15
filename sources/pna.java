// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pna extends q4a {
    @Override // q4a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || bf2.B((TLRPC.Chat) tLObject);
    }
}
