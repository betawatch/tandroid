// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m2c extends k2c {
    public byte[] attestation_object;
    public vpb client_data;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPasskeyResponseRegister";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.client_data = vpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.attestation_object = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1046713180);
        this.client_data.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.attestation_object);
    }
}
