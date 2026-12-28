// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kzc extends ezc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatesCombined";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        byte b = 6;
        this.updates = Vector.deserialize(inputSerializedData, new vsc(b), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe(b), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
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
