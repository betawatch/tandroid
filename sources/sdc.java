// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sdc extends x9c {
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
