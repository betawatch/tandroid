package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
