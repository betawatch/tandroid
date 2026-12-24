package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getChatInviteImporters extends TLMethod<TLRPC.TL_messages_chatInviteImporters> {
    private int flags;
    public int limit;
    public String link;
    public int offset_date;
    public TLRPC.InputUser offset_user;
    public TLRPC.InputPeer peer;
    public String q;
    public boolean requested;
    public boolean subscription_expired;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-553329330);
        int flag = TLObject.setFlag(this.flags, 1, this.requested);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.subscription_expired);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.link != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.q != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.link);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.q);
        }
        outputSerializedData.writeInt32(this.offset_date);
        this.offset_user.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_chatInviteImporters deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_chatInviteImporters.TLdeserialize(inputSerializedData, i, z);
    }
}
