// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jqd extends hqd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.paymentFormStarGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.form_id = inputSerializedData.readInt64(z);
        this.invoice = p8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1272590367);
        outputSerializedData.writeInt64(this.form_id);
        this.invoice.serializeToStream(outputSerializedData);
    }
}
