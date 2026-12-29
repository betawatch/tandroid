// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p9d extends n9d {
    public ArrayList<ukc> already_peers;
    public ArrayList<bxb> chats;
    public int filter_id;
    public ArrayList<ukc> missing_peers;
    public ArrayList<k2d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatlists.chatlistInviteAlready";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.filter_id = inputSerializedData.readInt32(z);
        byte b = 26;
        this.missing_peers = Vector.deserialize(inputSerializedData, new r67(b), z);
        this.already_peers = Vector.deserialize(inputSerializedData, new r67(b), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-91752871);
        outputSerializedData.writeInt32(this.filter_id);
        Vector.serialize(outputSerializedData, this.missing_peers);
        Vector.serialize(outputSerializedData, this.already_peers);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
