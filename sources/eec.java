// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eec extends ibc {
    public boolean accepted;
    public boolean declined;
    public int expires_at;
    public TL_stars.StarGift gift;
    public TL_stars.StarsAmount price;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionStarGiftPurchaseOffer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.accepted = TLObject.hasFlag(readInt32, 1);
        this.declined = TLObject.hasFlag(this.flags, 2);
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.price = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.expires_at = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2000845012);
        int flag = TLObject.setFlag(this.flags, 1, this.accepted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.declined);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.gift.serializeToStream(outputSerializedData);
        this.price.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.expires_at);
    }
}
