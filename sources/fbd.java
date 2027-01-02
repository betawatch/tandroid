// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fbd extends bbd {
    public zad shape;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageTrackEventDataShape";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        zad zadVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -613324265:
                zadVar = zad.b;
                break;
            case -405400550:
                zadVar = zad.d;
                break;
            case -350921608:
                zadVar = zad.a;
                break;
            case 1065266307:
                zadVar = zad.c;
                break;
            default:
                zadVar = null;
                break;
        }
        if (zadVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "VideoMessageShape", readInt32, z);
        }
        this.shape = zadVar;
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(395493234);
        outputSerializedData.writeInt32(this.shape.constructor);
    }
}
