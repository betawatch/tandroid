package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getSponsoredMessages extends TLMethod<TLRPC.messages_SponsoredMessages> {
    public int flags;
    public int msg_id;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1030547536);
        outputSerializedData.writeInt32(this.flags);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.msg_id);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.messages_SponsoredMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_SponsoredMessages.TLdeserialize(inputSerializedData, i, z);
    }
}
