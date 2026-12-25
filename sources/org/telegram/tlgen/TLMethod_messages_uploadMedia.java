package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_messages_uploadMedia extends TLMethod<TLRPC.MessageMedia> {
    public String business_connection_id;
    private int flags;
    public TLRPC.InputMedia media;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(345405816);
        int flag = TLObject.setFlag(this.flags, 1, this.business_connection_id != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.business_connection_id);
        }
        this.peer.serializeToStream(outputSerializedData);
        this.media.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.MessageMedia deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageMedia.TLdeserialize(inputSerializedData, i, z);
    }
}
