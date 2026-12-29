// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class k3c extends TLObject {
    public double _long;
    public long access_hash;
    public int accuracy_radius;
    public double lat;

    public static k3c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject l3cVar;
        switch (i) {
            case l3c.constructor /* -1297942941 */:
                l3cVar = new l3c();
                break;
            case 43446532:
                l3cVar = new n3c();
                break;
            case 286776671:
                l3cVar = new m3c();
                break;
            case TLRPC.TL_geoPoint_layer81.constructor /* 541710092 */:
                l3cVar = new TLRPC.TL_geoPoint_layer81();
                break;
            default:
                l3cVar = null;
                break;
        }
        return (k3c) TLObject.TLdeserialize("GeoPoint", l3cVar, inputSerializedData, i, z);
    }
}
