// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uhd extends TLObject {
    public ArrayList<tub> chats;
    public int count;
    private int flags;
    public ArrayList<Integer> pinned_to_top;
    public ArrayList<TL_stories.StoryItem> stories;
    public ArrayList<qzc> users;

    public static uhd a(InputSerializedData inputSerializedData, int i, boolean z) {
        uhd uhdVar;
        if (1673780490 != i) {
            uhdVar = null;
        } else {
            uhdVar = new uhd();
            uhdVar.stories = new ArrayList<>();
            uhdVar.pinned_to_top = new ArrayList<>();
            uhdVar.chats = new ArrayList<>();
            uhdVar.users = new ArrayList<>();
        }
        return (uhd) TLObject.TLdeserialize("stories.stories", uhdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.stories";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
        this.stories = Vector.deserialize(inputSerializedData, new vce((byte) 19), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.pinned_to_top = Vector.deserializeInt(inputSerializedData, z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1673780490);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.stories);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.pinned_to_top);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
