// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lub extends jub {
    public final /* synthetic */ byte a;

    public /* synthetic */ lub(byte b) {
        this.a = b;
    }

    @Override // jub, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.id = inputSerializedData.readInt32(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.date = inputSerializedData.readInt32(z);
                this.admin_id = inputSerializedData.readInt32(z);
                this.participant_id = inputSerializedData.readInt32(z);
                this.g_a = inputSerializedData.readByteArray(z);
                break;
            default:
                int readInt32 = inputSerializedData.readInt32(z);
                this.flags = readInt32;
                if (TLObject.hasFlag(readInt32, 1)) {
                    this.folder_id = inputSerializedData.readInt32(z);
                }
                this.id = inputSerializedData.readInt32(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.date = inputSerializedData.readInt32(z);
                this.admin_id = inputSerializedData.readInt32(z);
                this.participant_id = inputSerializedData.readInt32(z);
                this.g_a = inputSerializedData.readByteArray(z);
                break;
        }
    }

    @Override // jub, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-931638658);
                outputSerializedData.writeInt32(this.id);
                outputSerializedData.writeInt64(this.access_hash);
                outputSerializedData.writeInt32(this.date);
                outputSerializedData.writeInt32((int) this.admin_id);
                outputSerializedData.writeInt32((int) this.participant_id);
                outputSerializedData.writeByteArray(this.g_a);
                break;
            default:
                outputSerializedData.writeInt32(1651608194);
                outputSerializedData.writeInt32(this.flags);
                if (TLObject.hasFlag(this.flags, 1)) {
                    outputSerializedData.writeInt32(this.folder_id);
                }
                outputSerializedData.writeInt32(this.id);
                outputSerializedData.writeInt64(this.access_hash);
                outputSerializedData.writeInt32(this.date);
                outputSerializedData.writeInt32((int) this.admin_id);
                outputSerializedData.writeInt32((int) this.participant_id);
                outputSerializedData.writeByteArray(this.g_a);
                break;
        }
    }
}
