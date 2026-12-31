// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class sgc extends rgc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messagePeerReaction";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.big = TLObject.hasFlag(readInt32, 1);
        this.unread = TLObject.hasFlag(this.flags, 2);
        this.my = TLObject.hasFlag(this.flags, 4);
        this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        this.reaction = qqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1938180548);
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
