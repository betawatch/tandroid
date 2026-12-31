// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class lyb extends TLObject {
    public double _long;
    public long access_hash;
    public int accuracy_radius;
    public double lat;

    public static lyb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject nybVar;
        switch (i) {
            case -1297942941:
                nybVar = new nyb();
                break;
            case 43446532:
                nybVar = new pyb((byte) 0);
                break;
            case 286776671:
                nybVar = new oyb();
                break;
            case 541710092:
                nybVar = new pyb((byte) 1);
                break;
            default:
                nybVar = null;
                break;
        }
        return (lyb) TLObject.TLdeserialize("GeoPoint", nybVar, inputSerializedData, i, z);
    }
}
