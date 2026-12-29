// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ldc extends TLObject {
    public int n;
    public double x;
    public double y;
    public double zoom;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "maskCoords";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.n = inputSerializedData.readInt32(z);
        this.x = inputSerializedData.readDouble(z);
        this.y = inputSerializedData.readDouble(z);
        this.zoom = inputSerializedData.readDouble(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1361650766);
        outputSerializedData.writeInt32(this.n);
        outputSerializedData.writeDouble(this.x);
        outputSerializedData.writeDouble(this.y);
        outputSerializedData.writeDouble(this.zoom);
    }
}
