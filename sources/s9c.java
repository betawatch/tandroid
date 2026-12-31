// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class s9c extends TLObject {
    public int flags;
    public double h;
    public double radius;
    public double rotation;
    public double w;
    public double x;
    public double y;

    public static s9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (s9c) TLObject.TLdeserialize("MediaAreaCoordinates", i != -808853502 ? i != 64088654 ? null : new u9c() : new t9c(), inputSerializedData, i, z);
    }
}
