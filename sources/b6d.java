// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b6d extends e2d {
    private int flags;
    public int folder_id;
    public ArrayList<urb> order;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePinnedDialogs";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 2)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.order = Vector.deserialize(inputSerializedData, new j0d((byte) 5), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-99664734);
        int flag = TLObject.setFlag(this.flags, 1, this.order != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.order);
        }
    }
}
