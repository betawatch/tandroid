// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nrc extends TLObject {
    public double part;
    public double total;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "statsPercentValue";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.part = inputSerializedData.readDouble(z);
        this.total = inputSerializedData.readDouble(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-875679776);
        outputSerializedData.writeDouble(this.part);
        outputSerializedData.writeDouble(this.total);
    }
}
