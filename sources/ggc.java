// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ggc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public hgc data;
    private int flags;
    public boolean instant;
    public long pts;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEvent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject kgcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.instant = TLObject.hasFlag(readInt32, 1);
        this.pts = inputSerializedData.readInt64(z);
        int readInt322 = inputSerializedData.readInt32(z);
        switch (readInt322) {
            case -789430660:
                kgcVar = new kgc();
                break;
            case -324598041:
                kgcVar = new mgc();
                break;
            case 395493234:
                kgcVar = new lgc();
                break;
            case 606318265:
                kgcVar = new jgc();
                break;
            case 1444392330:
                kgcVar = new igc();
                break;
            default:
                kgcVar = null;
                break;
        }
        this.data = (hgc) TLObject.TLdeserialize("VideoMessageTrackEventData", kgcVar, inputSerializedData, readInt322, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1083010565);
        int flag = TLObject.setFlag(this.flags, 1, this.instant);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.pts);
        this.data.serializeToStream(outputSerializedData);
    }
}
