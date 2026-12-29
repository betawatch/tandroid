// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hfc extends aec {
    public String transaction_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionGiftTon";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
        this.cryptoCurrency = inputSerializedData.readString(z);
        this.cryptoAmount = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.transaction_id = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1465661799);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeString(this.cryptoCurrency);
        outputSerializedData.writeInt64(this.cryptoAmount);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.transaction_id);
        }
    }
}
