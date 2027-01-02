// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class icc extends ccc {
    public final /* synthetic */ byte a;

    public /* synthetic */ icc(byte b) {
        this.a = b;
    }

    @Override // ccc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = (inputSerializedData.readInt32(z) & (-1048353)) | 16;
                this.flags = readInt32;
                this.name_hidden = TLObject.hasFlag(readInt32, 1);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.converted = TLObject.hasFlag(this.flags, 8);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.convert_stars = inputSerializedData.readInt64(z);
                break;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-1048353);
                this.flags = readInt322;
                this.name_hidden = TLObject.hasFlag(readInt322, 1);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.converted = TLObject.hasFlag(this.flags, 8);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.convert_stars = inputSerializedData.readInt64(z);
                    break;
                }
                break;
            case 2:
                int readInt323 = inputSerializedData.readInt32(z) & (-1046529);
                this.flags = readInt323;
                this.name_hidden = TLObject.hasFlag(readInt323, 1);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.converted = TLObject.hasFlag(this.flags, 8);
                this.upgraded = TLObject.hasFlag(this.flags, 32);
                this.refunded = TLObject.hasFlag(this.flags, 512);
                this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.convert_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.upgrade_msg_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                    break;
                }
                break;
            case 3:
                int readInt324 = inputSerializedData.readInt32(z) & (-917505);
                this.flags = readInt324;
                this.name_hidden = TLObject.hasFlag(readInt324, 1);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.converted = TLObject.hasFlag(this.flags, 8);
                this.upgraded = TLObject.hasFlag(this.flags, 32);
                this.refunded = TLObject.hasFlag(this.flags, 512);
                this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
                this.prepaid_upgrade = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
                this.upgrade_separate = TLObject.hasFlag(this.flags, 65536);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.convert_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.upgrade_msg_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 2048)) {
                    this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
                    this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                    this.prepaid_upgrade_hash = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 32768)) {
                    this.gift_msg_id = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            default:
                int readInt325 = inputSerializedData.readInt32(z) & (-524289);
                this.flags = readInt325;
                this.name_hidden = TLObject.hasFlag(readInt325, 1);
                this.saved = TLObject.hasFlag(this.flags, 4);
                this.converted = TLObject.hasFlag(this.flags, 8);
                this.upgraded = TLObject.hasFlag(this.flags, 32);
                this.refunded = TLObject.hasFlag(this.flags, 512);
                this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
                this.prepaid_upgrade = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
                this.upgrade_separate = TLObject.hasFlag(this.flags, 65536);
                this.auction_acquired = TLObject.hasFlag(this.flags, 131072);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.convert_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.upgrade_msg_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 2048)) {
                    this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
                    this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                    this.prepaid_upgrade_hash = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 32768)) {
                    this.gift_msg_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 262144)) {
                    this.to_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    break;
                }
                break;
        }
    }
}
