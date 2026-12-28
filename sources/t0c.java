// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class t0c extends TLObject {
    public double _long;
    public long access_hash;
    public int accuracy_radius;
    public double lat;

    public static t0c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject u0cVar;
        switch (i) {
            case u0c.constructor /* -1297942941 */:
                u0cVar = new u0c();
                break;
            case 43446532:
                u0cVar = new w0c();
                break;
            case 286776671:
                u0cVar = new v0c();
                break;
            case TLRPC.TL_geoPoint_layer81.constructor /* 541710092 */:
                u0cVar = new TLRPC.TL_geoPoint_layer81();
                break;
            default:
                u0cVar = null;
                break;
        }
        return (t0c) TLObject.TLdeserialize("GeoPoint", u0cVar, inputSerializedData, i, z);
    }
}
