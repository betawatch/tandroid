// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uja extends c1a {
    @Override // c1a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || ne2.B((TLRPC.Chat) tLObject);
    }
}
