package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class TLMethod_messages_getFactCheck extends TLMethod<Vector<TLRPC.TL_factCheck>> {
    public ArrayList<Integer> msg_id = new ArrayList<>();
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLMethod
    public Vector<TLRPC.TL_factCheck> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new i1c((byte) 3));
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1177696786);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.msg_id);
    }
}
