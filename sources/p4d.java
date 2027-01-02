// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p4d extends e2d {
    public j0c call;
    public byte[] encrypted_message;
    public ylc from_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCallEncryptedMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = j0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
