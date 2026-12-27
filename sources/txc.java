// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class txc extends TLMethod {
    public TLRPC.InputUser bot;
    public TLRPC.TL_textWithEntities custom_description;
    public boolean enabled;
    private int flags;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "bots.setCustomVerification";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-191600809);
        int flag = TLObject.setFlag(this.flags, 2, this.enabled);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.bot != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.custom_description != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.bot.serializeToStream(outputSerializedData);
        }
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.custom_description.serializeToStream(outputSerializedData);
        }
    }
}
