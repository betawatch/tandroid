// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class svb extends mub {
    public long approved_by;
    public o2c invite;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionParticipantJoinByRequest";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invite = o2c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.approved_by = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1347021750);
        this.invite.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.approved_by);
    }
}
