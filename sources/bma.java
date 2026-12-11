// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bma extends g3a {
    @Override // g3a
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || ve2.B((TLRPC.Chat) tLObject);
    }
}
