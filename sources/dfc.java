// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dfc extends aec {
    public int distance;
    public ukc from_id;
    public ukc to_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionGeoProximityReached";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.to_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
