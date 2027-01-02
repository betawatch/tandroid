// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h4c extends g4c {
    public int flags;
    public boolean noautolink;
    public boolean rtl;
    public ArrayList<oic> blocks = new ArrayList<>();
    public ArrayList<g3c> photos = new ArrayList<>();
    public ArrayList<hzb> documents = new ArrayList<>();
    public ArrayList<g6c> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputRichMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.rtl = TLObject.hasFlag(readInt32, 1);
        this.noautolink = TLObject.hasFlag(this.flags, 2);
        this.blocks = Vector.deserialize(inputSerializedData, new ffb((byte) 18), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photos = Vector.deserialize(inputSerializedData, new ffb((byte) 19), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.documents = Vector.deserialize(inputSerializedData, new ffb((byte) 17), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.users = Vector.deserialize(inputSerializedData, new ffb((byte) 15), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-456898052);
        int flag = TLObject.setFlag(this.flags, 1, this.rtl);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.noautolink);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.blocks);
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.photos);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.documents);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.users);
        }
    }
}
