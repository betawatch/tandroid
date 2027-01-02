// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class d1d extends c1d {
    int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "storyViews";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_viewers = TLObject.hasFlag(readInt32, 2);
        this.views_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.forwards_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reactions = Vector.deserialize(inputSerializedData, new fce((byte) 21), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reactions_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.top_reactors = Vector.deserialize(inputSerializedData, new tbc((byte) 5), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.paid_unlocks_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.recent_viewers = Vector.deserializeLong(inputSerializedData, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1348157045);
        int flag = TLObject.setFlag(this.flags, 2, this.has_viewers);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.views_count);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.forwards_count);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.reactions);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.reactions_count);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            Vector.serialize(outputSerializedData, this.top_reactors);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.paid_unlocks_count);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeLong(outputSerializedData, this.recent_viewers);
        }
    }
}
