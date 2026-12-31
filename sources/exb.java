// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class exb extends cxb {
    public long random_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "encryptedMessageService";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.random_id = inputSerializedData.readInt64(z);
        this.chat_id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.bytes = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(594758406);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeInt32(this.chat_id);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeByteArray(this.bytes);
    }
}
