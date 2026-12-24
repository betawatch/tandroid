package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
