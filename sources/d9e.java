// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d9e extends TLMethod {
    public h4c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        pld pldVar;
        if (-1231326505 != i) {
            pldVar = null;
        } else {
            pldVar = new pld();
            pldVar.admins = new ArrayList<>();
            pldVar.users = new ArrayList<>();
        }
        return (pld) TLObject.TLdeserialize("messages.chatAdminsWithInvites", pldVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getAdminsWithInvites";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(958457583);
        this.peer.serializeToStream(outputSerializedData);
    }
}
