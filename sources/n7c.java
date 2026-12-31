// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n7c extends h7c {
    public long amount;
    public String currency;
    public long stars;
    public w7c user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStorePaymentStarsGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = w7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.stars = inputSerializedData.readInt64(z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(494149367);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.stars);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
    }
}
