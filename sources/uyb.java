// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class uyb extends tyb {
    public static final int constructor = 1018991608;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "chatParticipants";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
        this.participants = Vector.deserialize(inputSerializedData, new nfe((byte) 6), z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeInt64(this.chat_id);
        Vector.serialize(outputSerializedData, this.participants);
        outputSerializedData.writeInt32(this.version);
    }
}
