// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ova extends ica {
    @Override // ica
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || dg2.B((TLRPC.Chat) tLObject);
    }
}
