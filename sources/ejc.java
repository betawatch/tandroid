// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ejc extends oic {
    public ArrayList<oic> blocks = new ArrayList<>();
    private int flags;
    public boolean open;
    public qrc title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockDetails";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.open = TLObject.hasFlag(readInt32, 1);
        this.blocks = Vector.deserialize(inputSerializedData, new ffb((byte) 18), z);
        this.title = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1987480557);
        int flag = TLObject.setFlag(this.flags, 1, this.open);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.blocks);
        this.title.serializeToStream(outputSerializedData);
    }
}
