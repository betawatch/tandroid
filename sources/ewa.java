// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ewa extends wca {
    @Override // wca
    public final boolean d(TLObject tLObject) {
        return !(tLObject instanceof TLRPC.Chat) || fh2.B((TLRPC.Chat) tLObject);
    }
}
