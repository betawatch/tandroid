package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_payments_updateStarGiftOnchainPrice extends TLMethod<TL_stars.StarGiftOnchainSalePayload> {
    public long amount;
    public String slug;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1035934769);
        outputSerializedData.writeString(this.slug);
        outputSerializedData.writeInt64(this.amount);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stars.StarGiftOnchainSalePayload deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.StarGiftOnchainSalePayload.TLdeserialize(inputSerializedData, i, z);
    }
}
