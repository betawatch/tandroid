// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public enum e7c implements TLEnum {
    a(-1422681088),
    b(-1564412267),
    c(1296815210),
    d(-748329831),
    e(1925597525),
    f(-1624780178),
    h(-1181952362),
    n(-461960914);

    private final int constructor;

    e7c(int i) {
        this.constructor = i;
    }

    public static e7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        e7c e7cVar;
        switch (i) {
            case -1624780178:
                e7cVar = f;
                break;
            case -1564412267:
                e7cVar = b;
                break;
            case -1422681088:
                e7cVar = a;
                break;
            case -1181952362:
                e7cVar = h;
                break;
            case -748329831:
                e7cVar = d;
                break;
            case -461960914:
                e7cVar = n;
                break;
            case 1296815210:
                e7cVar = c;
                break;
            case 1925597525:
                e7cVar = e;
                break;
            default:
                e7cVar = null;
                break;
        }
        if (e7cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ProfileTab", i, z);
        }
        return e7cVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
