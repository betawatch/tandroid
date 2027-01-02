// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ulc extends TLObject {
    public String id;
    public String provider_charge_id;

    public static ulc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ulc) TLObject.TLdeserialize("paymentCharge", -368917890 != i ? null : new ulc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "paymentCharge";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.provider_charge_id = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-368917890);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.provider_charge_id);
    }
}
