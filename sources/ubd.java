// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ubd extends pbd {
    public String counterparty_address;
    public long fine;
    public int flags;
    public String offer_address;
    public long price;
    public long refund_amount;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletOnchainGiftActionOfferCancel";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.offer_address = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.counterparty_address = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.price = inputSerializedData.readInt64(z);
        }
        this.refund_amount = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fine = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1707653005);
        int flag = TLObject.setFlag(this.flags, 1, this.counterparty_address != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.offer_address);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.counterparty_address);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.price);
        }
        outputSerializedData.writeInt64(this.refund_amount);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.fine);
        }
    }
}
