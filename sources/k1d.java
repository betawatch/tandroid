// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k1d extends TLObject {
    public static final /* synthetic */ int a = 0;
    public l1d data;
    private int flags;
    public boolean instant;
    public long pts;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEvent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject o1dVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.instant = TLObject.hasFlag(readInt32, 1);
        this.pts = inputSerializedData.readInt64(z);
        int readInt322 = inputSerializedData.readInt32(z);
        switch (readInt322) {
            case -789430660:
                o1dVar = new o1d();
                break;
            case -324598041:
                o1dVar = new q1d();
                break;
            case 395493234:
                o1dVar = new p1d();
                break;
            case 606318265:
                o1dVar = new n1d();
                break;
            case 1444392330:
                o1dVar = new m1d();
                break;
            default:
                o1dVar = null;
                break;
        }
        this.data = (l1d) TLObject.TLdeserialize("VideoMessageTrackEventData", o1dVar, inputSerializedData, readInt322, z);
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
