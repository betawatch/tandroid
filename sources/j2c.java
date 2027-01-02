// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j2c extends TLObject {
    public String id;
    public String raw_id;
    public k2c response;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPasskeyCredentialPublicKey";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.raw_id = inputSerializedData.readString(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.response = (k2c) TLObject.TLdeserialize("InputPasskeyResponse", readInt32 != -1021329078 ? readInt32 != 1046713180 ? null : new m2c() : new l2c(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1009235855);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.raw_id);
        this.response.serializeToStream(outputSerializedData);
    }
}
