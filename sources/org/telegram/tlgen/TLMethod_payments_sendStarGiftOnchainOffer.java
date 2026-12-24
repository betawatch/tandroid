package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
