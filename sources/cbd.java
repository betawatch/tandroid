// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cbd extends abd {
    public long amount;
    public String nft_address;
    public byte[] payload;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "fragment.assignUsernameResultWallet";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.nft_address = inputSerializedData.readString(z);
        this.payload = inputSerializedData.readByteArray(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-150084943);
        outputSerializedData.writeString(this.nft_address);
        outputSerializedData.writeByteArray(this.payload);
        outputSerializedData.writeInt64(this.amount);
    }
}
