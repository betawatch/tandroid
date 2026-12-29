// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mvb extends mub {
    public o2c new_invite;
    public o2c prev_invite;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionExportedInviteEdit";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_invite = o2c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_invite = o2c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-384910503);
        this.prev_invite.serializeToStream(outputSerializedData);
        this.new_invite.serializeToStream(outputSerializedData);
    }
}
