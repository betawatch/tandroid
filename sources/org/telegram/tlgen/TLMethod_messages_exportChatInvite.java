package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_messages_exportChatInvite extends TLMethod<TLRPC.TL_chatInviteExported> {
    public int expire_date;
    public int flags;
    public boolean legacy_revoke_permanent;
    public TLRPC.InputPeer peer;
    public boolean request_needed;
    public TL_stars.TL_starsSubscriptionPricing subscription_pricing;
    public String title;
    public int usage_limit;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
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

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_chatInviteExported deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, i, z);
    }
}
