// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ndc extends TLObject {
    public int flags;
    public double h;
    public double radius;
    public double rotation;
    public double w;
    public double x;
    public double y;

    public static ndc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ndc) TLObject.TLdeserialize("MediaAreaCoordinates", i != -808853502 ? i != 64088654 ? null : new pdc() : new odc(), inputSerializedData, i, z);
    }
}
