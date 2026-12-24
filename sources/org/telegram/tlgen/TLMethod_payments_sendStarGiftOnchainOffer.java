package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_payments_sendStarGiftOnchainOffer extends TLMethod<TL_stars.TL_payments_starGiftOnchainOfferTx> {
    public long amount;
    public int duration;
    public long random_id;
    public String slug;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1250062274);
        outputSerializedData.writeString(this.slug);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeInt32(this.duration);
        outputSerializedData.writeInt64(this.random_id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stars.TL_payments_starGiftOnchainOfferTx deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.TL_payments_starGiftOnchainOfferTx.TLdeserialize(inputSerializedData, i, z);
    }
}
