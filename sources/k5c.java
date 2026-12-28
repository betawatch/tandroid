// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k5c extends i5c {
    public byte[] attestation_object;
    public vxb client_data;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPasskeyResponseRegister";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.client_data = vxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.attestation_object = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1046713180);
        this.client_data.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.attestation_object);
    }
}
