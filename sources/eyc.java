// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eyc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public long amount;
    public String currency;
    public boolean extended;
    private int flags;
    public boolean isDefault;
    public boolean loadingStorePrice;
    public boolean missingStorePrice;
    public long stars;
    public String store_product;
    public ArrayList<fyc> winners;
    public int yearly_boosts;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starsGiveawayOption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.extended = TLObject.hasFlag(readInt32, 1);
        this.isDefault = TLObject.hasFlag(this.flags, 2);
        this.stars = inputSerializedData.readInt64(z);
        this.yearly_boosts = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.store_product = inputSerializedData.readString(z);
        }
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
        this.winners = Vector.deserialize(inputSerializedData, new tbc((byte) 25), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1798404822);
        int flag = TLObject.setFlag(this.flags, 1, this.extended);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.isDefault);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.store_product != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt64(this.stars);
        outputSerializedData.writeInt32(this.yearly_boosts);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.store_product);
        }
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
        Vector.serialize(outputSerializedData, this.winners);
    }
}
