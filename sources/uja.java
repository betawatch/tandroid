// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class uja extends c1a {
    @Override // c1a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || ne2.B((TLRPC.Chat) tLObject);
    }
}
