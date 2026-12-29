// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e2d extends y1d {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatesCombined";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        byte b = 5;
        this.updates = Vector.deserialize(inputSerializedData, new wxc(b), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe(b), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.date = inputSerializedData.readInt32(z);
        this.seq_start = inputSerializedData.readInt32(z);
        this.seq = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1918567619);
        Vector.serialize(outputSerializedData, this.updates);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.seq_start);
        outputSerializedData.writeInt32(this.seq);
    }
}
