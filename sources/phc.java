// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class phc extends aec {
    public ArrayList<Integer> completed;
    public ArrayList<Integer> incompleted;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionTodoCompletions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.completed = Vector.deserializeInt(inputSerializedData, z);
        this.incompleted = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-864265079);
        Vector.serializeInt(outputSerializedData, this.completed);
        Vector.serializeInt(outputSerializedData, this.incompleted);
    }
}
