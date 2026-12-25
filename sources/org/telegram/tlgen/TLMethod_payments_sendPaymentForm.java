package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_payments_sendPaymentForm extends TLMethod<TLRPC.payments_PaymentResult> {
    public TLRPC.InputPaymentCredentials credentials;
    public int flags;
    public long form_id;
    public TLRPC.InputInvoice invoice;
    public String requested_info_id;
    public String shipping_option_id;
    public long tip_amount;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(755192367);
        int flag = TLObject.setFlag(this.flags, 1, this.requested_info_id != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.shipping_option_id != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.form_id);
        this.invoice.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.requested_info_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.shipping_option_id);
        }
        this.credentials.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.tip_amount);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.payments_PaymentResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.payments_PaymentResult.TLdeserialize(inputSerializedData, i, z);
    }
}
