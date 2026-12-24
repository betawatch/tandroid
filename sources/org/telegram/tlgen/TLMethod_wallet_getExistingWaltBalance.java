package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public class TLMethod_wallet_getExistingWaltBalance extends TLMethod<TL_wallet.existingBalance> {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1763656544);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_wallet.existingBalance deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.existingBalance.TLdeserialize(inputSerializedData, i, z);
    }
}
