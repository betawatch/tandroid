// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iac extends hac {
    @Override // hac, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.via_giveaway = TLObject.hasFlag(readInt32, 1);
        this.unclaimed = TLObject.hasFlag(this.flags, 32);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.boost_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.days = inputSerializedData.readInt32(z) * 30;
        this.slug = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.currency = inputSerializedData.readString(z);
            this.amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.cryptoCurrency = inputSerializedData.readString(z);
            this.cryptoAmount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
