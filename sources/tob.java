// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tob extends tnb {
    public kxb new_invite;
    public kxb prev_invite;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionExportedInviteEdit";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-384910503);
        this.prev_invite.serializeToStream(outputSerializedData);
        this.new_invite.serializeToStream(outputSerializedData);
    }
}
