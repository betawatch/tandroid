// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p1d extends l1d {
    public j1d shape;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEventDataShape";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        j1d j1dVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -613324265:
                j1dVar = j1d.b;
                break;
            case -405400550:
                j1dVar = j1d.d;
                break;
            case -350921608:
                j1dVar = j1d.a;
                break;
            case 1065266307:
                j1dVar = j1d.c;
                break;
            default:
                j1dVar = null;
                break;
        }
        if (j1dVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "VideoMessageShape", readInt32, z);
        }
        this.shape = j1dVar;
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(395493234);
        this.shape.serializeToStream(outputSerializedData);
    }
}
