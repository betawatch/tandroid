// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kkc extends oic {
    public boolean bordered;
    public boolean compact;
    private int flags;
    public ArrayList<elc> rows = new ArrayList<>();
    public boolean striped;
    public qrc title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockTable";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.bordered = TLObject.hasFlag(readInt32, 1);
        this.striped = TLObject.hasFlag(this.flags, 2);
        this.compact = TLObject.hasFlag(this.flags, 4);
        this.title = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.rows = Vector.deserialize(inputSerializedData, new tbc((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1085412734);
        int flag = TLObject.setFlag(this.flags, 1, this.bordered);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.striped);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.compact);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.title.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rows);
    }
}
