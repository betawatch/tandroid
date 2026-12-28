// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h5c extends TLObject {
    public String id;
    public String raw_id;
    public i5c response;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPasskeyCredentialPublicKey";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.raw_id = inputSerializedData.readString(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.response = (i5c) TLObject.TLdeserialize("InputPasskeyResponse", readInt32 != -1021329078 ? readInt32 != 1046713180 ? null : new k5c() : new j5c(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1009235855);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.raw_id);
        this.response.serializeToStream(outputSerializedData);
    }
}
