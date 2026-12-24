package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_toncenter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class TLMethod_toncenter_getStreamingUrl extends TLMethod<TL_toncenter.streamingUrl> {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-844143673);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_toncenter.streamingUrl deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_toncenter.streamingUrl.TLdeserialize(inputSerializedData, i, z);
    }
}
