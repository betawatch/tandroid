// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ala extends j2a {
    @Override // j2a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || ne2.B((TLRPC.Chat) tLObject);
    }
}
