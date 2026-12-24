// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class opa extends m6a {
    @Override // m6a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || bf2.B((TLRPC.Chat) tLObject);
    }
}
