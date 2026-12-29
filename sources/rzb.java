// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rzb extends bxb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "community";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.creator = TLObject.hasFlag(readInt32, 1);
        this.left = TLObject.hasFlag(this.flags, 4);
        this.min = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.collapsed_in_dialogs = TLObject.hasFlag(readInt322, TLObject.FLAG_20);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.access_hash = inputSerializedData.readInt64(z);
        }
        this.title = inputSerializedData.readString(z);
        this.photo = TLRPC.ChatPhoto.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1710221652);
        int flag = TLObject.setFlag(this.flags, 1, this.creator);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.left);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, TLObject.FLAG_12, this.min);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_14, this.admin_rights != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 262144, this.default_banned_rights != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        int flag6 = TLObject.setFlag(this.flags2, TLObject.FLAG_20, this.collapsed_in_dialogs);
        this.flags2 = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            outputSerializedData.writeInt64(this.access_hash);
        }
        outputSerializedData.writeString(this.title);
        this.photo.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights.serializeToStream(outputSerializedData);
        }
    }
}
