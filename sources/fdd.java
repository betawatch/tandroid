// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fdd extends TLMethod {
    public boolean ascending;
    private int flags;
    public boolean inbound;
    public int limit;
    public String offset;
    public boolean outbound;
    public TLRPC.InputPeer peer;
    public String subscription_id;
    public boolean ton;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.StarsStatus.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getStarsTransactions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1775912279);
        int flag = TLObject.setFlag(this.flags, 1, this.inbound);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.outbound);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.ascending);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.ton);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.subscription_id != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.subscription_id);
        }
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
