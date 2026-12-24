package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
