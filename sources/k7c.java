// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k7c extends c7c {
    public long bid_amount;
    private int flags;
    public long gift_id;
    public boolean hide_name;
    public TLRPC.TL_textWithEntities message;
    public g8c peer;
    public boolean update_bid;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputInvoiceStarGiftAuctionBid";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.hide_name = TLObject.hasFlag(readInt32, 1);
        this.update_bid = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.gift_id = inputSerializedData.readInt64(z);
        this.bid_amount = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(516618768);
        int flag = TLObject.setFlag(this.flags, 1, this.hide_name);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.update_bid);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.peer != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.message != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.gift_id);
        outputSerializedData.writeInt64(this.bid_amount);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
