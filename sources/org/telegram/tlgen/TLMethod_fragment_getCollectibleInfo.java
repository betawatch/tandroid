package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_fragment_getCollectibleInfo extends TLMethod<TL_fragment.TL_collectibleInfo> {
    public TL_fragment.InputCollectible collectible;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1105295942);
        this.collectible.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_fragment.TL_collectibleInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_fragment.TL_collectibleInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
