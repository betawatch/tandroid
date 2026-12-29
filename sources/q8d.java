// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q8d extends m8d {
    private int flags;
    public byte[] play_integrity_nonce;
    public long play_integrity_project_id;
    public int push_timeout;
    public String receipt;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.sentCodeTypeFirebaseSms";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.nonce = inputSerializedData.readByteArray(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.play_integrity_project_id = inputSerializedData.readInt64(z);
            this.play_integrity_nonce = inputSerializedData.readByteArray(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.receipt = inputSerializedData.readString(z);
            this.push_timeout = inputSerializedData.readInt32(z);
        }
        this.length = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(10475318);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.nonce);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.play_integrity_project_id);
            outputSerializedData.writeByteArray(this.play_integrity_nonce);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.receipt);
            outputSerializedData.writeInt32(this.push_timeout);
        }
        outputSerializedData.writeInt32(this.length);
    }
}
