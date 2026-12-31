// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kgc extends mfc {
    public ArrayList<m1d> completions = new ArrayList<>();
    public q1d todo;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageMediaToDo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.todo = (q1d) TLObject.TLdeserialize("todoList", 1236871718 != readInt32 ? null : new q1d(), inputSerializedData, readInt32, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.completions = Vector.deserialize(inputSerializedData, new nkb((byte) 28), z);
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
