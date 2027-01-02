// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class gpd extends fpd {
    public int between_delay;
    public int start_delay;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.sponsoredMessages";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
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
        byte b = 8;
        if (TLObject.hasFlag(this.flags, 8)) {
            this.first_after_posts = inputSerializedData.readInt32(z);
        }
        this.messages = Vector.deserialize(inputSerializedData, new kmd((byte) 9), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d(b), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1700475233);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.posts_between);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.start_delay);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.between_delay);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.first_after_posts);
        }
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
