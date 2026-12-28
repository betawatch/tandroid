// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class phd extends ohd {
    public int count;
    private int flags;
    public boolean has_more;
    public String state;
    public wrc stealth_mode;
    public ArrayList<nic> peer_stories = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.allStories";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_more = TLObject.hasFlag(readInt32, 1);
        this.count = inputSerializedData.readInt32(z);
        this.state = inputSerializedData.readString(z);
        this.peer_stories = Vector.deserialize(inputSerializedData, new dhd((byte) 3), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
        this.stealth_mode = wrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1862033025);
        int flag = TLObject.setFlag(this.flags, 1, this.has_more);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.count);
        outputSerializedData.writeString(this.state);
        Vector.serialize(outputSerializedData, this.peer_stories);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
        this.stealth_mode.serializeToStream(outputSerializedData);
    }
}
