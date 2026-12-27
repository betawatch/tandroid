// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k6d extends TLMethod {
    public TLRPC.InputUser admin_id;
    public int flags;
    public int limit;
    public int offset_date;
    public String offset_link;
    public TLRPC.InputPeer peer;
    public boolean revoked;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ulc ulcVar;
        if (-1111085620 != i) {
            ulcVar = null;
        } else {
            ulcVar = new ulc();
            ulcVar.invites = new ArrayList<>();
            ulcVar.users = new ArrayList<>();
        }
        return (ulc) TLObject.TLdeserialize("messages.exportedChatInvites", ulcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getExportedChatInvites";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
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
}
