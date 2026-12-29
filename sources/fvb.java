// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fvb extends mub {
    public TLRPC.TL_chatBannedRights new_banned_rights;
    public TLRPC.TL_chatBannedRights prev_banned_rights;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionDefaultBannedRights";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(771095562);
        this.prev_banned_rights.serializeToStream(outputSerializedData);
        this.new_banned_rights.serializeToStream(outputSerializedData);
    }
}
