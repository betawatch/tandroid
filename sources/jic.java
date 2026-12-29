// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class jic extends iic {
    public static final int constructor = 171155211;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageReactions";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.min = TLObject.hasFlag(readInt32, 1);
        this.can_see_list = TLObject.hasFlag(this.flags, 4);
        this.reactions_as_tags = TLObject.hasFlag(this.flags, 8);
        this.results = Vector.deserialize(inputSerializedData, new nfe((byte) 19), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.recent_reactions = Vector.deserialize(inputSerializedData, new nfe((byte) 20), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.top_reactors = Vector.deserialize(inputSerializedData, new xrb((byte) 19), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.min);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.can_see_list);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.reactions_as_tags);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        Vector.serialize(outputSerializedData, this.results);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.recent_reactions);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.top_reactors);
        }
    }
}
