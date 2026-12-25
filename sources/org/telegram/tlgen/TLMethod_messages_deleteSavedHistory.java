package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_messages_deleteSavedHistory extends TLMethod<TLRPC.TL_messages_affectedHistory> {
    private int flags;
    public int max_date;
    public int max_id;
    public int min_date;
    public TLRPC.InputPeer parent_peer;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1304758367);
        int flag = TLObject.setFlag(this.flags, 1, this.parent_peer != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.parent_peer.serializeToStream(outputSerializedData);
        }
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.max_id);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.min_date);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.max_date);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_affectedHistory deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_affectedHistory.TLdeserialize(inputSerializedData, i, z);
    }
}
