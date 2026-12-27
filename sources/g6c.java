// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g6c extends f6c {
    private int flags;
    public byte[] option;
    public boolean optional;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "reportResultAddComment";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.optional = TLObject.hasFlag(readInt32, 1);
        this.option = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1862904881);
        int flag = TLObject.setFlag(this.flags, 1, this.optional);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeByteArray(this.option);
    }
}
