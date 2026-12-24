package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getExportedChatInvites extends TLMethod<TLRPC.TL_messages_exportedChatInvites> {
    public TLRPC.InputUser admin_id;
    public int flags;
    public int limit;
    public int offset_date;
    public String offset_link;
    public TLRPC.InputPeer peer;
    public boolean revoked;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1565154314);
        int flag = TLObject.setFlag(this.flags, 8, this.revoked);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        this.admin_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.offset_date);
            outputSerializedData.writeString(this.offset_link);
        }
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_exportedChatInvites deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_exportedChatInvites.TLdeserialize(inputSerializedData, i, z);
    }
}
