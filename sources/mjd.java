// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mjd extends TLObject {
    public ArrayList<bxb> chats;
    public int count;
    public String next_offset;
    public ArrayList<u3c> participants;
    public ArrayList<k2d> users;
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.groupParticipants";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.participants = Vector.deserialize(inputSerializedData, new wxc((byte) 1), z);
        this.next_offset = inputSerializedData.readString(z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-193506890);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.participants);
        outputSerializedData.writeString(this.next_offset);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
        outputSerializedData.writeInt32(this.version);
    }
}
