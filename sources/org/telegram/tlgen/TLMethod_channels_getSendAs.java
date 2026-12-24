package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class TLMethod_channels_getSendAs extends TLMethod<TLRPC.TL_channels_sendAsPeers> {
    private int flags;
    public boolean for_live_stories;
    public boolean for_paid_reactions;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-410672065);
        int flag = TLObject.setFlag(this.flags, 1, this.for_paid_reactions);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.for_live_stories);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_channels_sendAsPeers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_channels_sendAsPeers.TLdeserialize(inputSerializedData, i, z);
    }
}
