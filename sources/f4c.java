// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class f4c extends TLObject {
    public double _long;
    public int accuracy_radius;
    public int flags;
    public double lat;

    public static f4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (f4c) TLObject.TLdeserialize("InputGeoPoint", i != -457104426 ? i != 1210199983 ? null : new g4c((byte) 0) : new g4c((byte) 1), inputSerializedData, i, z);
    }
}
