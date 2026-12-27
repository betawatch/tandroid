// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class afc extends zec {
    private int flags;
    public boolean pip;
    public boolean swapped;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEventDataLayout";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.swapped = TLObject.hasFlag(readInt32, 1);
        this.pip = TLObject.hasFlag(this.flags, 2);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1444392330);
        int flag = TLObject.setFlag(this.flags, 1, this.swapped);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.pip);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }
}
