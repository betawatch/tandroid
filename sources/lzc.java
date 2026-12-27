// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lzc extends TLMethod {
    public TLRPC.InputChannel community;
    public boolean deleted;
    private int flags;
    public boolean hidden;
    public TLRPC.InputPeer peer;
    public boolean visible;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "communities.togglePeerLink";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1936576490);
        int flag = TLObject.setFlag(this.flags, 1, this.visible);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.hidden);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.deleted);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.community.serializeToStream(outputSerializedData);
        this.peer.serializeToStream(outputSerializedData);
    }
}
