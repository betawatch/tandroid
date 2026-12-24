package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getAttachedStickers extends TLMethod<Vector<TLRPC.StickerSetCovered>> {
    public TLRPC.InputStickeredMedia media;

    @Override // org.telegram.tgnet.TLMethod
    public Vector<TLRPC.StickerSetCovered> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new t1c((byte) 11));
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-866424884);
        this.media.serializeToStream(outputSerializedData);
    }
}
