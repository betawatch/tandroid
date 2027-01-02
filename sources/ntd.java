// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ntd extends TLObject {
    public ArrayList<jlb> chats;
    public int count;
    private int flags;
    public ArrayList<Integer> pinned_to_top;
    public ArrayList<i0d> stories;
    public ArrayList<w8d> users;

    public static ntd a(InputSerializedData inputSerializedData, int i, boolean z) {
        ntd ntdVar;
        if (1673780490 != i) {
            ntdVar = null;
        } else {
            ntdVar = new ntd();
            ntdVar.stories = new ArrayList<>();
            ntdVar.pinned_to_top = new ArrayList<>();
            ntdVar.chats = new ArrayList<>();
            ntdVar.users = new ArrayList<>();
        }
        return (ntd) TLObject.TLdeserialize("stories.stories", ntdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.stories";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
        this.stories = Vector.deserialize(inputSerializedData, new tbc((byte) 13), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.pinned_to_top = Vector.deserializeInt(inputSerializedData, z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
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
