// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class prc extends TLObject {
    private int flags;
    public boolean part;
    public boolean rtl;
    public ArrayList<oic> blocks = new ArrayList<>();
    public ArrayList<TLRPC.Photo> photos = new ArrayList<>();
    public ArrayList<dsb> documents = new ArrayList<>();

    public static prc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (prc) TLObject.TLdeserialize("richMessage", -1158439541 != i ? null : new prc(), inputSerializedData, i, z);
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
        this.blocks = Vector.deserialize(inputSerializedData, new ffb((byte) 18), z);
        this.photos = Vector.deserialize(inputSerializedData, new tbc((byte) 12), z);
        this.documents = Vector.deserialize(inputSerializedData, new fce((byte) 19), z);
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
