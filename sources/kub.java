// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kub extends jub {
    public byte[] nonce;

    @Override // jub, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        this.admin_id = inputSerializedData.readInt32(z);
        this.participant_id = inputSerializedData.readInt32(z);
        this.g_a = inputSerializedData.readByteArray(z);
        this.nonce = inputSerializedData.readByteArray(z);
    }

    @Override // jub, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-39213129);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32((int) this.admin_id);
        outputSerializedData.writeInt32((int) this.participant_id);
        outputSerializedData.writeByteArray(this.g_a);
        outputSerializedData.writeByteArray(this.nonce);
    }
}
