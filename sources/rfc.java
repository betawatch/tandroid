// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class rfc extends aec {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionInviteToGroupCall";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = y6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1345295095);
        this.call.serializeToStream(outputSerializedData);
        Vector.serializeLong(outputSerializedData, this.users);
    }
}
