// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class erc extends TLObject {
    public double current;
    public double previous;

    public static erc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (erc) TLObject.TLdeserialize("statsAbsValueAndPrev", -884757282 != i ? null : new erc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "statsAbsValueAndPrev";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.current = inputSerializedData.readDouble(z);
        this.previous = inputSerializedData.readDouble(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-884757282);
        outputSerializedData.writeDouble(this.current);
        outputSerializedData.writeDouble(this.previous);
    }
}
