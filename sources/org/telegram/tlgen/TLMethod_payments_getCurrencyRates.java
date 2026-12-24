package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class TLMethod_payments_getCurrencyRates extends TLMethod<TL_wallet.currencyRates> {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-749108248);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_wallet.currencyRates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.currencyRates.TLdeserialize(inputSerializedData, i, z);
    }
}
