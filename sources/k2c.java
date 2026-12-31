// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k2c extends g2c {
    public qpc option;
    public h7c purpose;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputInvoicePremiumGiftCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.purpose = h7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.option = (qpc) TLObject.TLdeserialize("premiumGiftCodeOption", 629052971 != readInt32 ? null : new qpc(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1734841331);
        this.purpose.serializeToStream(outputSerializedData);
        this.option.serializeToStream(outputSerializedData);
    }
}
