// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class a2c extends TLObject {
    public double _long;
    public int accuracy_radius;
    public int flags;
    public double lat;

    public static a2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (a2c) TLObject.TLdeserialize("InputGeoPoint", i != -457104426 ? i != 1210199983 ? null : new b2c((byte) 0) : new b2c((byte) 1), inputSerializedData, i, z);
    }
}
