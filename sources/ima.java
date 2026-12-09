// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ima extends p3a {
    @Override // p3a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || we2.B((TLRPC.Chat) tLObject);
    }
}
