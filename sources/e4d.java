// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e4d extends TLObject {
    public static final /* synthetic */ int a = 0;
    public f4d data;
    private int flags;
    public boolean instant;
    public long pts;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEvent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject i4dVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.instant = TLObject.hasFlag(readInt32, 1);
        this.pts = inputSerializedData.readInt64(z);
        int readInt322 = inputSerializedData.readInt32(z);
        switch (readInt322) {
            case -789430660:
                i4dVar = new i4d();
                break;
            case -324598041:
                i4dVar = new k4d();
                break;
            case 395493234:
                i4dVar = new j4d();
                break;
            case 606318265:
                i4dVar = new h4d();
                break;
            case 1444392330:
                i4dVar = new g4d();
                break;
            default:
                i4dVar = null;
                break;
        }
        this.data = (f4d) TLObject.TLdeserialize("VideoMessageTrackEventData", i4dVar, inputSerializedData, readInt322, z);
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
