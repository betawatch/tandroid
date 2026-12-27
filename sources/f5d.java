// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f5d extends TLMethod {
    public long hash;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        pkc pkcVar;
        if (i == -1634752813) {
            pkcVar = new pkc();
        } else if (i != 750063767) {
            pkcVar = null;
        } else {
            okc okcVar = new okc();
            okcVar.packs = new ArrayList<>();
            okcVar.stickers = new ArrayList<>();
            pkcVar = okcVar;
        }
        return (nkc) TLObject.TLdeserialize("messages.FavedStickers", pkcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getFavedStickers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(82946729);
        outputSerializedData.writeInt64(this.hash);
    }
}
