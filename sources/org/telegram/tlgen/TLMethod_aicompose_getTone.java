package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_aicompose_getTone extends TLMethod<TL_aicompose.Tones> {
    public TL_aicompose.InputAiComposeTone tone;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1293370877);
        this.tone.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_aicompose.Tones deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_aicompose.Tones.TLdeserialize(inputSerializedData, i, z);
    }
}
