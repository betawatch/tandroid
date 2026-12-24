// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class exa extends wda {
    @Override // wda
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || hh2.B((TLRPC.Chat) tLObject);
    }
}
