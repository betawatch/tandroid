// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j5c extends i5c {
    public byte[] authenticator_data;
    public vxb client_data;
    public byte[] signature;
    public String user_handle;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPasskeyResponseLogin";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.client_data = vxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.authenticator_data = inputSerializedData.readByteArray(z);
        this.signature = inputSerializedData.readByteArray(z);
        this.user_handle = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1021329078);
        this.client_data.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.authenticator_data);
        outputSerializedData.writeByteArray(this.signature);
        outputSerializedData.writeString(this.user_handle);
    }
}
