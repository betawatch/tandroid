// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class owc extends rvc {
    public TLRPC.TL_chatBannedRights default_banned_rights;
    public ukc peer;
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChatDefaultBannedRights";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.default_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1421875280);
        this.peer.serializeToStream(outputSerializedData);
        this.default_banned_rights.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.version);
    }
}
