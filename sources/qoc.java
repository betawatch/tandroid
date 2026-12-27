// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qoc extends TLObject {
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
