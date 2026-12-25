package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_payments_getGiveawayInfo extends TLMethod<TLRPC.payments_GiveawayInfo> {
    public int msg_id;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-198994907);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.payments_GiveawayInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.payments_GiveawayInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
