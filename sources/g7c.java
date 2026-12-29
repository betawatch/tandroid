// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g7c extends c7c {
    public umc option;
    public dbc purpose;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputInvoicePremiumGiftCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.purpose = dbc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.option = (umc) TLObject.TLdeserialize("premiumGiftCodeOption", 629052971 != readInt32 ? null : new umc(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1734841331);
        this.purpose.serializeToStream(outputSerializedData);
        this.option.serializeToStream(outputSerializedData);
    }
}
