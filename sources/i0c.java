// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum i0c implements TLEnum {
    a(1527845466),
    b(-1012849566),
    c(-69724536),
    d(-1212997976),
    e(1834973166);

    private final int constructor;

    i0c(int i) {
        this.constructor = i;
    }

    public static i0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        i0c i0cVar;
        switch (i) {
            case -1212997976:
                i0cVar = d;
                break;
            case -1012849566:
                i0cVar = b;
                break;
            case -69724536:
                i0cVar = c;
                break;
            case 1527845466:
                i0cVar = a;
                break;
            case 1834973166:
                i0cVar = e;
                break;
            default:
                i0cVar = null;
                break;
        }
        if (i0cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "BaseTheme", i, z);
        }
        return i0cVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
