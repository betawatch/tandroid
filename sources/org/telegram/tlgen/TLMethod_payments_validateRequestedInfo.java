package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_payments_validateRequestedInfo extends TLMethod<TLRPC.TL_payments_validatedRequestedInfo> {
    private int flags;
    public TLRPC.TL_paymentRequestedInfo info;
    public TLRPC.InputInvoice invoice;
    public boolean save;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1228345045);
        int flag = TLObject.setFlag(this.flags, 1, this.save);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.invoice.serializeToStream(outputSerializedData);
        this.info.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_payments_validatedRequestedInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_payments_validatedRequestedInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
