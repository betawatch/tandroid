// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i7c extends h7c {
    public long amount;
    public String currency;
    private int flags;
    public String phone_code_hash;
    public String phone_number;
    public int premium_days;
    public boolean restore;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStorePaymentAuthCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.restore = TLObject.hasFlag(readInt32, 1);
        this.phone_number = inputSerializedData.readString(z);
        this.phone_code_hash = inputSerializedData.readString(z);
        this.premium_days = inputSerializedData.readInt32(z);
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1069645911);
        int flag = TLObject.setFlag(this.flags, 1, this.restore);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.phone_number);
        outputSerializedData.writeString(this.phone_code_hash);
        outputSerializedData.writeInt32(this.premium_days);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
    }
}
