// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class uja extends c1a {
    @Override // c1a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || oe2.B((TLRPC.Chat) tLObject);
    }
}
