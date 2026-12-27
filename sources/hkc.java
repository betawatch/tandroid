// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hkc extends TLObject {
    public ArrayList<TLRPC.DialogFilter> filters;
    private int flags;
    public boolean tags_enabled;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.dialogFilters";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.tags_enabled = TLObject.hasFlag(readInt32, 1);
        this.filters = Vector.deserialize(inputSerializedData, new xhc((byte) 11), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(718878489);
        int flag = TLObject.setFlag(this.flags, 1, this.tags_enabled);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.filters);
    }
}
