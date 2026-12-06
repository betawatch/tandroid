// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lla extends u2a {
    @Override // u2a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || se2.B((TLRPC.Chat) tLObject);
    }
}
