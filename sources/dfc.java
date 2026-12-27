// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dfc extends zec {
    public xec shape;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEventDataShape";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        xec xecVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -613324265:
                xecVar = xec.b;
                break;
            case -405400550:
                xecVar = xec.d;
                break;
            case -350921608:
                xecVar = xec.a;
                break;
            case 1065266307:
                xecVar = xec.c;
                break;
            default:
                xecVar = null;
                break;
        }
        if (xecVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "VideoMessageShape", readInt32, z);
        }
        this.shape = xecVar;
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(395493234);
        this.shape.serializeToStream(outputSerializedData);
    }
}
