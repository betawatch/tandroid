// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class efc extends fec {
    public ArrayList<q1d> completions = new ArrayList<>();
    public u1d todo;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageMediaToDo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.todo = (u1d) TLObject.TLdeserialize("todoList", 1236871718 != readInt32 ? null : new u1d(), inputSerializedData, readInt32, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.completions = Vector.deserialize(inputSerializedData, new tbc((byte) 3), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1974226924);
        outputSerializedData.writeInt32(this.flags);
        this.todo.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.completions);
        }
    }
}
