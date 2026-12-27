// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class inc extends TLObject {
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
