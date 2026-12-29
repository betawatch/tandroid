// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tgd extends rgd {
    @Override // rgd, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-9);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.posts_between = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.start_delay = inputSerializedData.readInt32(z);
        }
        byte b = 4;
        if (TLObject.hasFlag(this.flags, 4)) {
            this.between_delay = inputSerializedData.readInt32(z);
        }
        this.messages = Vector.deserialize(inputSerializedData, new bgd(b), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }
}
