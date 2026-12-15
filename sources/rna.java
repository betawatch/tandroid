// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rna extends s4a {
    @Override // s4a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || bf2.B((TLRPC.Chat) tLObject);
    }
}
