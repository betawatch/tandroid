// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pkd extends nkd {
    @Override // nkd, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = (inputSerializedData.readInt32(z) & (-17)) | 8;
        this.flags = readInt32;
        this.proxy = TLObject.hasFlag(readInt32, 1);
        this.expires = inputSerializedData.readInt32(z);
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.psa_type = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.psa_message = inputSerializedData.readString(z);
        }
    }
}
