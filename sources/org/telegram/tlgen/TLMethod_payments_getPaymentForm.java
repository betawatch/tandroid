package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class TLMethod_payments_getPaymentForm extends TLMethod<TLRPC.PaymentForm> {
    private int flags;
    public TLRPC.InputInvoice invoice;
    public TLRPC.TL_dataJSON theme_params;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(924093883);
        int flag = TLObject.setFlag(this.flags, 1, this.theme_params != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.invoice.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.PaymentForm deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.PaymentForm.TLdeserialize(inputSerializedData, i, z);
    }
}
