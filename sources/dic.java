// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class dic extends cic {
    public static final int constructor = -1938180548;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messagePeerReaction";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.big = TLObject.hasFlag(readInt32, 1);
        this.unread = TLObject.hasFlag(this.flags, 2);
        this.my = TLObject.hasFlag(this.flags, 4);
        this.peer_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        this.reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.big);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.unread);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.my);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        this.reaction.serializeToStream(outputSerializedData);
    }
}
