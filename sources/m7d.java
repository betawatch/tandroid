// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m7d extends e2d {
    public ylc peer;
    public hyc status;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateStarsRevenueStatus";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.status = (hyc) TLObject.TLdeserialize("starsRevenueStatus", -21080943 != readInt32 ? null : new hyc(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1518030823);
        this.peer.serializeToStream(outputSerializedData);
        this.status.serializeToStream(outputSerializedData);
    }
}
