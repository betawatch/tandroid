package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class TLMethod_messages_getPeerDialogs extends TLMethod<TLRPC.TL_messages_peerDialogs> {
    public ArrayList<TLRPC.InputDialogPeer> peers = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-462373635);
        Vector.serialize(outputSerializedData, this.peers);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_peerDialogs deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_peerDialogs.TLdeserialize(inputSerializedData, i, z);
    }
}
