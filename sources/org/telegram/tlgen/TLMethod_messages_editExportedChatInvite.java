package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_messages_editExportedChatInvite extends TLMethod<TLRPC.messages_ExportedChatInvite> {
    public int expire_date;
    public int flags;
    public String link;
    public TLRPC.InputPeer peer;
    public boolean request_needed;
    public boolean revoked;
    public String title;
    public int usage_limit;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1110823051);
        int flag = TLObject.setFlag(this.flags, 4, this.revoked);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.title != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.link);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.expire_date);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.usage_limit);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeBool(this.request_needed);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.title);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.messages_ExportedChatInvite deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_ExportedChatInvite.TLdeserialize(inputSerializedData, i, z);
    }
}
