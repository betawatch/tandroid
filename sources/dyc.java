// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dyc extends rvc {
    public y6c call;
    public byte[] encrypted_message;
    public ukc from_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCallEncryptedMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = y6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.encrypted_message = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-917002394);
        this.call.serializeToStream(outputSerializedData);
        this.from_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.encrypted_message);
    }
}
