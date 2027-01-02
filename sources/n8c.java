// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class n8c extends TLObject {
    public int flags;
    public double h;
    public double radius;
    public double rotation;
    public double w;
    public double x;
    public double y;

    public static n8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (n8c) TLObject.TLdeserialize("MediaAreaCoordinates", i != -808853502 ? i != 64088654 ? null : new p8c() : new o8c(), inputSerializedData, i, z);
    }
}
