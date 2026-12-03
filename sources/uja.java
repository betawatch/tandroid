// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class uja extends c1a {
    @Override // c1a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || oe2.B((TLRPC.Chat) tLObject);
    }
}
