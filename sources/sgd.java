// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sgd extends TLObject {
    public ArrayList<tub> chats;
    public int count;
    public String next_offset;
    public ArrayList<d1c> participants;
    public ArrayList<qzc> users;
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.groupParticipants";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.participants = Vector.deserialize(inputSerializedData, new vsc((byte) 2), z);
        this.next_offset = inputSerializedData.readString(z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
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
