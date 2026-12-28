// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mgc extends TLObject {
    public static final /* synthetic */ int a = 0;
    private int flags;
    public boolean premium_required_for_pm;
    public boolean premium_would_allow_invite;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "missingInvitee";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.premium_would_allow_invite = TLObject.hasFlag(readInt32, 1);
        this.premium_required_for_pm = TLObject.hasFlag(this.flags, 2);
        this.user_id = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1653379620);
        int flag = TLObject.setFlag(this.flags, 1, this.premium_would_allow_invite);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.premium_required_for_pm);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.user_id);
    }
}
