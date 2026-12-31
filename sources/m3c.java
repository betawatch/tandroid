// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m3c extends v2c {
    public q1d todo;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaTodo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.todo = (q1d) TLObject.TLdeserialize("todoList", 1236871718 != readInt32 ? null : new q1d(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1614454818);
        this.todo.serializeToStream(outputSerializedData);
    }
}
