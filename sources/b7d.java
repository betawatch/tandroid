// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class b7d extends TLObject {
    public ArrayList<tub> chats;
    private int flags;
    public String next_offset;
    public ArrayList<nxb> requests;
    public int total_count;
    public ArrayList<qzc> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "communities.peerLinkRequests";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.total_count = inputSerializedData.readInt32(z);
        this.requests = Vector.deserialize(inputSerializedData, new y6d((byte) 1), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(574926765);
        int flag = TLObject.setFlag(this.flags, 1, this.next_offset != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.total_count);
        Vector.serialize(outputSerializedData, this.requests);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.next_offset);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
