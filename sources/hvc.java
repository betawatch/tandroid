// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hvc extends TLObject {
    private int flags;
    public ArrayList<gvc> list = new ArrayList<>();
    public boolean others_can_append;
    public boolean others_can_complete;
    public TLRPC.TL_textWithEntities title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "todoList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.others_can_append = TLObject.hasFlag(readInt32, 1);
        this.others_can_complete = TLObject.hasFlag(this.flags, 2);
        this.title = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.list = Vector.deserialize(inputSerializedData, new xrb((byte) 18), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1236871718);
        int flag = TLObject.setFlag(this.flags, 1, this.others_can_append);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.others_can_complete);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.title.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.list);
    }
}
