// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nzc extends rvc {
    public byte[] data;
    public long phone_call_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePhoneCallSignalingData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.phone_call_id = inputSerializedData.readInt64(z);
        this.data = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(643940105);
        outputSerializedData.writeInt64(this.phone_call_id);
        outputSerializedData.writeByteArray(this.data);
    }
}
