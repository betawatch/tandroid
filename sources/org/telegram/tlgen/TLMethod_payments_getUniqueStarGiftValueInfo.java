package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_payments_getUniqueStarGiftValueInfo extends TLMethod<TL_stars.UniqueStarGiftValueInfo> {
    public String slug;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1130737515);
        outputSerializedData.writeString(this.slug);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stars.UniqueStarGiftValueInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.UniqueStarGiftValueInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
