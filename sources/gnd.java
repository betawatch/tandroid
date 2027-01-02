// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gnd extends TLObject {
    public int count;
    private int flags;
    public boolean order_by_create_date;
    public int pts;
    public ArrayList<Long> top_icons;
    public ArrayList<xvb> topics = new ArrayList<>();
    public ArrayList<a9c> messages = new ArrayList<>();
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.forumTopics";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.order_by_create_date = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.top_icons = Vector.deserializeLong(inputSerializedData, z);
        }
        this.count = inputSerializedData.readInt32(z);
        this.topics = Vector.deserialize(inputSerializedData, new lhd((byte) 29), z);
        this.messages = Vector.deserialize(inputSerializedData, new ffb((byte) 12), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
        this.pts = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1446089067);
        int flag = TLObject.setFlag(this.flags, 1, this.order_by_create_date);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.top_icons != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeLong(outputSerializedData, this.top_icons);
        }
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.topics);
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
        outputSerializedData.writeInt32(this.pts);
    }
}
