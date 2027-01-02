// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class occ extends b9c {
    public ArrayList<t1d> list;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionTodoAppendTasks";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.list = Vector.deserialize(inputSerializedData, new tbc((byte) 1), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-940721021);
        Vector.serialize(outputSerializedData, this.list);
    }
}
