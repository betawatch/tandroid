package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_stories_togglePinned extends TLMethod<Vector<Vector.Int>> {
    public ArrayList<Integer> id = new ArrayList<>();
    public TLRPC.InputPeer peer;
    public boolean pinned;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1703566865);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
        outputSerializedData.writeBool(this.pinned);
    }

    @Override // org.telegram.tgnet.TLMethod
    public Vector<Vector.Int> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserializeInt(inputSerializedData, i, z);
    }
}
