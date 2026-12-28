// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rzb extends qzb {
    public long random_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "encryptedMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.random_id = inputSerializedData.readInt64(z);
        this.chat_id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.bytes = inputSerializedData.readByteArray(z);
        this.file = mzb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-317144808);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeInt32(this.chat_id);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeByteArray(this.bytes);
        this.file.serializeToStream(outputSerializedData);
    }
}
