// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class r7c extends TLObject {
    private int flags;
    public boolean part;
    public boolean rtl;
    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();
    public ArrayList<TLRPC.Photo> photos = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static r7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (r7c) TLObject.TLdeserialize("richMessage", -1158439541 != i ? null : new r7c(), inputSerializedData, i, z);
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
        this.blocks = Vector.deserialize(inputSerializedData, new cld(b), z);
        this.photos = Vector.deserialize(inputSerializedData, new ald((byte) 28), z);
        this.documents = Vector.deserialize(inputSerializedData, new akd(b), z);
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
