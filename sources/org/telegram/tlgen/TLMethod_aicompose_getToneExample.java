package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_aicompose_getToneExample extends TLMethod<TL_aicompose.aiComposeToneExample> {
    public int num;
    public TL_aicompose.InputAiComposeTone tone;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-776688876);
        this.tone.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.num);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_aicompose.aiComposeToneExample deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_aicompose.aiComposeToneExample.TLdeserialize(inputSerializedData, i, z);
    }
}
