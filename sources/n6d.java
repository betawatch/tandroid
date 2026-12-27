// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n6d extends TLMethod {
    public long hash;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        xlc xlcVar;
        if (i == -1634752813) {
            xlcVar = new xlc();
        } else if (i != 750063767) {
            xlcVar = null;
        } else {
            wlc wlcVar = new wlc();
            wlcVar.packs = new ArrayList<>();
            wlcVar.stickers = new ArrayList<>();
            xlcVar = wlcVar;
        }
        return (vlc) TLObject.TLdeserialize("messages.FavedStickers", xlcVar, inputSerializedData, i, z);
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
