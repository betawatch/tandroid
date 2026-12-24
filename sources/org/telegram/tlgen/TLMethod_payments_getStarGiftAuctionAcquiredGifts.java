package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_payments_getStarGiftAuctionAcquiredGifts extends TLMethod<TL_payments.TL_StarGiftAuctionAcquiredGifts> {
    public long gift_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1805831148);
        outputSerializedData.writeInt64(this.gift_id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_payments.TL_StarGiftAuctionAcquiredGifts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_payments.TL_StarGiftAuctionAcquiredGifts.TLdeserialize(inputSerializedData, i, z);
    }
}
