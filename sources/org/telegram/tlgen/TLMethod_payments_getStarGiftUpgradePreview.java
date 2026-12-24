package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public class TLMethod_payments_getStarGiftUpgradePreview extends TLMethod<TL_stars.starGiftUpgradePreview> {
    public long gift_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1667580751);
        outputSerializedData.writeInt64(this.gift_id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stars.starGiftUpgradePreview deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.starGiftUpgradePreview.TLdeserialize(inputSerializedData, i, z);
    }
}
