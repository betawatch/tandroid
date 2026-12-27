// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ujc extends tjc {
    public ArrayList<TLRPC.Chat> chats;
    private int flags;
    public h3c max_position;
    public ArrayList<TLRPC.Message> messages;
    public h3c min_position;
    public h3c read_max_position;
    public i3c settings;
    public ArrayList<TLRPC.User> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "feed.feedMessages";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.settings = i3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.max_position = h3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.min_position = h3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.read_max_position = h3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.messages = Vector.deserialize(inputSerializedData, new ald((byte) 14), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1250931436);
        int flag = TLObject.setFlag(this.flags, 1, this.max_position != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.min_position != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.read_max_position != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.max_position.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.min_position.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.read_max_position.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
