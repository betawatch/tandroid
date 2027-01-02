// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class omd extends TLObject {
    public ArrayList<jlb> chats;
    private int flags;
    public int max_id;
    public ArrayList<a9c> messages;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int unread_count;
    public ArrayList<w8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.discussionMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.messages = Vector.deserialize(inputSerializedData, new ffb((byte) 12), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.max_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
        }
        this.unread_count = inputSerializedData.readInt32(z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1506535550);
        outputSerializedData.writeInt32(this.flags);
        Vector.serialize(outputSerializedData, this.messages);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.max_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.read_inbox_max_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.read_outbox_max_id);
        }
        outputSerializedData.writeInt32(this.unread_count);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
