// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pcc extends b9c {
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
