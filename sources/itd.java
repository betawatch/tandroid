// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class itd extends htd {
    public int count;
    private int flags;
    public boolean has_more;
    public String state;
    public f0d stealth_mode;
    public ArrayList<nmc> peer_stories = new ArrayList<>();
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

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
        this.peer_stories = Vector.deserialize(inputSerializedData, new isd((byte) 11), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
        this.stealth_mode = f0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
