// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i5c extends TLObject {
    public String id;
    public String provider_charge_id;

    public static i5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (i5c) TLObject.TLdeserialize("paymentCharge", -368917890 != i ? null : new i5c(), inputSerializedData, i, z);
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
