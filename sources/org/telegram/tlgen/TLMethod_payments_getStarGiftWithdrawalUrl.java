package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class TLMethod_payments_getStarGiftWithdrawalUrl extends TLMethod<TL_stars.starGiftWithdrawalUrl> {
    private int flags;
    public TL_stars.InputSavedStarGift stargift;
    public byte[] tmp_password;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-926252677);
        outputSerializedData.writeInt32(this.flags);
        this.stargift.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.tmp_password);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stars.starGiftWithdrawalUrl deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.starGiftWithdrawalUrl.TLdeserialize(inputSerializedData, i, z);
    }
}
