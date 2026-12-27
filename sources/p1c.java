// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum p1c implements TLEnum {
    a(1527845466),
    b(-1012849566),
    c(-69724536),
    d(-1212997976),
    e(1834973166);

    private final int constructor;

    p1c(int i) {
        this.constructor = i;
    }

    public static p1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        p1c p1cVar;
        switch (i) {
            case -1212997976:
                p1cVar = d;
                break;
            case -1012849566:
                p1cVar = b;
                break;
            case -69724536:
                p1cVar = c;
                break;
            case 1527845466:
                p1cVar = a;
                break;
            case 1834973166:
                p1cVar = e;
                break;
            default:
                p1cVar = null;
                break;
        }
        if (p1cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "BaseTheme", i, z);
        }
        return p1cVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
