package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_payments_createStarGiftCollection extends TLMethod<TL_stars.TL_starGiftCollection> {
    public TLRPC.InputPeer peer;
    public ArrayList<TL_stars.InputSavedStarGift> stargift = new ArrayList<>();
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(524947079);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.stargift);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stars.TL_starGiftCollection deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.TL_starGiftCollection.TLdeserialize(inputSerializedData, i, z);
    }
}
