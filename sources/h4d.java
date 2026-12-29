// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h4d extends f4d {
    public boolean bottom;
    private int flags;
    public boolean left;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEventDataPipCorner";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.left = TLObject.hasFlag(readInt32, 1);
        this.bottom = TLObject.hasFlag(this.flags, 2);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(606318265);
        int flag = TLObject.setFlag(this.flags, 1, this.left);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.bottom);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }
}
