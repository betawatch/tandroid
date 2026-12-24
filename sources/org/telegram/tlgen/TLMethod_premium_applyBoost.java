package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_premium_applyBoost extends TLMethod<TL_stories.TL_premium_myBoosts> {
    public int flags;
    public TLRPC.InputPeer peer;
    public ArrayList<Integer> slots = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1803396934);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.slots);
        }
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stories.TL_premium_myBoosts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_premium_myBoosts.TLdeserialize(inputSerializedData, i, z);
    }
}
