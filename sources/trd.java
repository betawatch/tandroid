// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class trd extends TLMethod {
    public boolean apply_to_invites;
    public h2c channel;
    public boolean enabled;
    private int flags;
    public b9c guard_bot;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "channels.toggleJoinRequest";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(248260120);
        int flag = TLObject.setFlag(this.flags, 2, this.apply_to_invites);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.guard_bot != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.enabled);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.guard_bot.serializeToStream(outputSerializedData);
        }
    }
}
