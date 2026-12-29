// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rvd extends TLMethod {
    public y4c community;
    public boolean deleted;
    private int flags;
    public boolean hidden;
    public g8c peer;
    public boolean visible;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new akd((byte) 13));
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
