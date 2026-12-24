package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
