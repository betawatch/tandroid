// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uub extends TLObject {
    public static final /* synthetic */ int a = 0;
    public long admin_id;
    public int invites_count;
    public int revoked_invites_count;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatAdminWithInvites";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.admin_id = inputSerializedData.readInt64(z);
        this.invites_count = inputSerializedData.readInt32(z);
        this.revoked_invites_count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-219353309);
        outputSerializedData.writeInt64(this.admin_id);
        outputSerializedData.writeInt32(this.invites_count);
        outputSerializedData.writeInt32(this.revoked_invites_count);
    }
}
