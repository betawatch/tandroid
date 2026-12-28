// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lcc extends ibc {
    public int distance;
    public cic from_id;
    public cic to_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionGeoProximityReached";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.from_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.to_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.distance = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1730095465);
        this.from_id.serializeToStream(outputSerializedData);
        this.to_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.distance);
    }
}
