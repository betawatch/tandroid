// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rsd extends TLMethod {
    public sbc bot;
    public TLRPC.TL_textWithEntities custom_description;
    public boolean enabled;
    private int flags;
    public g8c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new akd((byte) 13));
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
