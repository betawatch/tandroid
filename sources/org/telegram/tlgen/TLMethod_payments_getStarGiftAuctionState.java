package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_payments_getStarGiftAuctionState extends TLMethod<TL_payments.TL_StarGiftAuctionState> {
    public TL_stars.InputStarGiftAuction auction;
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1553986774);
        this.auction.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.version);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_payments.TL_StarGiftAuctionState deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_payments.TL_StarGiftAuctionState.TLdeserialize(inputSerializedData, i, z);
    }
}
