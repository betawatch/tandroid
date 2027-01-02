// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bmd extends zld {
    public int count;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.chatsSlice";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1663561404);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
