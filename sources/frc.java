// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class frc extends erc {
    public int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "requestPeerTypeBroadcast";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.creator = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.has_username = Boolean.valueOf(inputSerializedData.readBool(z));
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.user_admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.bot_admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(865857388);
        int flag = TLObject.setFlag(this.flags, 1, this.creator);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.has_username != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.user_admin_rights != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.bot_admin_rights != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeBool(this.has_username.booleanValue());
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.user_admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.bot_admin_rights.serializeToStream(outputSerializedData);
        }
    }
}
