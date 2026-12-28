// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class afd extends yed {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.paymentFormStarGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.form_id = inputSerializedData.readInt64(z);
        this.invoice = u9c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1272590367);
        outputSerializedData.writeInt64(this.form_id);
        this.invoice.serializeToStream(outputSerializedData);
    }
}
