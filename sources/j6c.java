// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j6c extends TLObject {
    private int flags;
    public boolean part;
    public boolean rtl;
    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();
    public ArrayList<TLRPC.Photo> photos = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static j6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (j6c) TLObject.TLdeserialize("richMessage", -1158439541 != i ? null : new j6c(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "richMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.rtl = TLObject.hasFlag(readInt32, 1);
        this.part = TLObject.hasFlag(this.flags, 2);
        byte b = 24;
        this.blocks = Vector.deserialize(inputSerializedData, new sjd(b), z);
        this.photos = Vector.deserialize(inputSerializedData, new qjd((byte) 28), z);
        this.documents = Vector.deserialize(inputSerializedData, new qid(b), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1158439541);
        int flag = TLObject.setFlag(this.flags, 1, this.rtl);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.part);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.blocks);
        Vector.serialize(outputSerializedData, this.photos);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
