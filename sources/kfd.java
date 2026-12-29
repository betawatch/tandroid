// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class kfd extends ifd {
    public static final int constructor = 494135274;
    public ArrayList<TLRPC.TL_forumTopic> topics = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messages.messages";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.messages = Vector.deserialize(inputSerializedData, new nfe((byte) 22), z);
        this.topics = Vector.deserialize(inputSerializedData, new u9d((byte) 27), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.topics);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
