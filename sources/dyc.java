// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dyc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public long amount;
    public String currency;
    public boolean extended;
    private int flags;
    public boolean loadingStorePrice;
    public boolean missingStorePrice;
    public long stars;
    public String store_product;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starsGiftOption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.extended = TLObject.hasFlag(readInt32, 2);
        this.stars = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.store_product = inputSerializedData.readString(z);
        }
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1577421297);
        int flag = TLObject.setFlag(this.flags, 2, this.extended);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.store_product != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.stars);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.store_product);
        }
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
    }
}
