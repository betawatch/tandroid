// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ohe extends TLMethod {
    private int flags;
    public g2c invoice;
    public nub theme_params;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (hqd) TLObject.TLdeserialize("payments.PaymentForm", i != -1610250415 ? i != -1272590367 ? i != 2079764828 ? null : new kqd() : new jqd() : new iqd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getPaymentForm";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(924093883);
        int flag = TLObject.setFlag(this.flags, 1, this.theme_params != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.invoice.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
    }
}
