// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rtd extends qtd {
    public ArrayList<fyb> topics;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updates.channelDifference";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.isFinal = TLObject.hasFlag(readInt32, 1);
        this.pts = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.timeout = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.topics = Vector.deserialize(inputSerializedData, new mid((byte) 18), z);
        }
        this.new_messages = Vector.deserialize(inputSerializedData, new nkb((byte) 11), z);
        this.other_updates = Vector.deserialize(inputSerializedData, new zgc((byte) 26), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-761405123);
        int flag = TLObject.setFlag(this.flags, 1, this.isFinal);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.topics != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.pts);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.timeout);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.topics);
        }
        Vector.serialize(outputSerializedData, this.new_messages);
        Vector.serialize(outputSerializedData, this.other_updates);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
