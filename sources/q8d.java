// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q8d extends k8d {
    public int seq_start;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatesCombined";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = Vector.deserialize(inputSerializedData, new j0d((byte) 7), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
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
