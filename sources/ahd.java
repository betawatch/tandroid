// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ahd extends TLMethod {
    public TLRPC.InputGroupCall call;
    private int flags;
    public Boolean join_muted;
    public Boolean messages_enabled;
    public boolean reset_invite_hash;
    public Long send_paid_messages_stars;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.toggleGroupCallSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1757179150);
        int flag = TLObject.setFlag(this.flags, 2, this.reset_invite_hash);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.join_muted != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.messages_enabled != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.send_paid_messages_stars != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.call.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.join_muted.booleanValue());
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeBool(this.messages_enabled.booleanValue());
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars.longValue());
        }
    }
}
