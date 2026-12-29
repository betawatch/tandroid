// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class etd extends TLMethod {
    public TLRPC.TL_chatAdminRights admin_rights;
    public y4c channel;
    private int flags;
    public String rank;
    public sbc user_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return y1d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "channels.editAdmin";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1701270168);
        int flag = TLObject.setFlag(this.flags, 1, this.rank != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
        this.user_id.serializeToStream(outputSerializedData);
        this.admin_rights.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.rank);
        }
    }
}
