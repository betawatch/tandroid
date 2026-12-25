package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
