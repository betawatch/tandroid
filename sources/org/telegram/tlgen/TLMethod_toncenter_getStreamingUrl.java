package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_toncenter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
