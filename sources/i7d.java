// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i7d extends a2d {
    public bnc peer;
    public eyc status;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateStarsRevenueStatus";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.status = (eyc) TLObject.TLdeserialize("starsRevenueStatus", -21080943 != readInt32 ? null : new eyc(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1518030823);
        this.peer.serializeToStream(outputSerializedData);
        this.status.serializeToStream(outputSerializedData);
    }
}
