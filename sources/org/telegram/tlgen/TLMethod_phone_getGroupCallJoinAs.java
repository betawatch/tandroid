package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_phone_getGroupCallJoinAs extends TLMethod<TL_phone.joinAsPeers> {
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-277077702);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_phone.joinAsPeers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.joinAsPeers.TLdeserialize(inputSerializedData, i, z);
    }
}
