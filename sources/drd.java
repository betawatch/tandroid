// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class drd extends TLObject {
    public long amount;
    public String nft_address;
    public byte[] payload;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftDepositPayload";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.nft_address = inputSerializedData.readString(z);
        this.payload = inputSerializedData.readByteArray(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1918612715);
        outputSerializedData.writeString(this.nft_address);
        outputSerializedData.writeByteArray(this.payload);
        outputSerializedData.writeInt64(this.amount);
    }
}
