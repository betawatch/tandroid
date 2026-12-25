package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_messages_getSavedReactionTags extends TLMethod<TLRPC.messages_SavedReactionTags> {
    private int flags;
    public long hash;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(909631579);
        int flag = TLObject.setFlag(this.flags, 1, this.peer != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.messages_SavedReactionTags deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_SavedReactionTags.TLdeserialize(inputSerializedData, i, z);
    }
}
