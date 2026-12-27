// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dgd extends TLMethod {
    public TLRPC.InputGroupCall call;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        gpc gpcVar;
        if (-1658995418 != i) {
            gpcVar = null;
        } else {
            gpcVar = new gpc();
            gpcVar.top_donors = new ArrayList<>();
            gpcVar.chats = new ArrayList<>();
            gpcVar.users = new ArrayList<>();
        }
        return (gpc) TLObject.TLdeserialize("phone.groupCallStars", gpcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.getGroupCallStars";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1868784386);
        this.call.serializeToStream(outputSerializedData);
    }
}
