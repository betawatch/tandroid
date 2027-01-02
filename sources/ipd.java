// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ipd extends gpd {
    @Override // gpd, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-9);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.posts_between = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.start_delay = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.between_delay = inputSerializedData.readInt32(z);
        }
        this.messages = Vector.deserialize(inputSerializedData, new kmd((byte) 9), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }
}
