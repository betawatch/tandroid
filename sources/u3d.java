// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u3d extends TLMethod {
    public int expire_date;
    public int flags;
    public boolean legacy_revoke_permanent;
    public TLRPC.InputPeer peer;
    public boolean request_needed;
    public a8c subscription_pricing;
    public String title;
    public int usage_limit;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.exportChatInvite";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1537876336);
        int flag = TLObject.setFlag(this.flags, 4, this.legacy_revoke_permanent);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.request_needed);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.title != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.subscription_pricing != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.expire_date);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.usage_limit);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.subscription_pricing.serializeToStream(outputSerializedData);
        }
    }
}
