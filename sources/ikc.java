// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ikc extends gkc {
    public int boosts;
    public int date;
    public long stars;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "prepaidStarsGiveaway";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.stars = inputSerializedData.readInt64(z);
        this.quantity = inputSerializedData.readInt32(z);
        this.boosts = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1700956192);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.stars);
        outputSerializedData.writeInt32(this.quantity);
        outputSerializedData.writeInt32(this.boosts);
        outputSerializedData.writeInt32(this.date);
    }
}
