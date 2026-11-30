// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sga extends cy9 {
    @Override // cy9
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || fd2.B((TLRPC.Chat) tLObject);
    }
}
