// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jrd extends TLObject {
    public long execution_allowance;
    public int expires_at;
    public long fine;
    private int flags;
    public long forward_amount;
    public lrd gasless_message;
    public lrd message;
    public String offer_address;
    public long offer_id;
    public long rent_budget;

    public static jrd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (jrd) TLObject.TLdeserialize("payments.starGiftOnchainOfferTx", -27885105 != i ? null : new jrd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftOnchainOfferTx";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.offer_id = inputSerializedData.readInt64(z);
        this.offer_address = inputSerializedData.readString(z);
        this.expires_at = inputSerializedData.readInt32(z);
        this.message = lrd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.gasless_message = lrd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.rent_budget = inputSerializedData.readInt64(z);
            this.execution_allowance = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.forward_amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.fine = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-27885105);
        int flag = TLObject.setFlag(this.flags, 8, this.gasless_message != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.offer_id);
        outputSerializedData.writeString(this.offer_address);
        outputSerializedData.writeInt32(this.expires_at);
        this.message.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.gasless_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.rent_budget);
            outputSerializedData.writeInt64(this.execution_allowance);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.forward_amount);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.fine);
        }
    }
}
