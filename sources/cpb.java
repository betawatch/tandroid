// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class cpb extends jlb {
    public static final int constructor = 1103884886;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "chat";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.creator = TLObject.hasFlag(readInt32, 1);
        this.left = TLObject.hasFlag(this.flags, 4);
        this.deactivated = TLObject.hasFlag(this.flags, 32);
        this.call_active = TLObject.hasFlag(this.flags, TLObject.FLAG_23);
        this.call_not_empty = TLObject.hasFlag(this.flags, 16777216);
        this.noforwards = TLObject.hasFlag(this.flags, 33554432);
        this.id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.participants_count = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.version = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 64)) {
            this.migrated_to = hyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights = mlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.creator);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.left);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.deactivated);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_23, this.call_active);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16777216, this.call_not_empty);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 33554432, this.noforwards);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 64, this.migrated_to != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_14, this.admin_rights != null);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 262144, this.default_banned_rights != null);
        this.flags = flag9;
        outputSerializedData.writeInt32(flag9);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeString(this.title);
        this.photo.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.participants_count);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.version);
        if (TLObject.hasFlag(this.flags, 64)) {
            this.migrated_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights.serializeToStream(outputSerializedData);
        }
    }
}
