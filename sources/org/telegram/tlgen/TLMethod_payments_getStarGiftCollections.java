package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_payments_getStarGiftCollections extends TLMethod<TL_stars.StarGiftCollections> {
    public long hash;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1743023651);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stars.StarGiftCollections deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.StarGiftCollections.TLdeserialize(inputSerializedData, i, z);
    }
}
