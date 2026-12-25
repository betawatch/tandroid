package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_payments_sendStarsForm extends TLMethod<TLRPC.payments_PaymentResult> {
    public long form_id;
    public TLRPC.InputInvoice invoice;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2040056084);
        outputSerializedData.writeInt64(this.form_id);
        this.invoice.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.payments_PaymentResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.payments_PaymentResult.TLdeserialize(inputSerializedData, i, z);
    }
}
