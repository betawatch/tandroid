// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dtc extends ctc {
    public final /* synthetic */ byte b;

    public /* synthetic */ dtc(byte b) {
        this.b = b;
    }

    @Override // ctc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.b) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-2088961);
                this.flags = readInt32;
                this.name_hidden = TLObject.hasFlag(readInt32, 1);
                this.unsaved = TLObject.hasFlag(this.flags, 32);
                this.refunded = TLObject.hasFlag(this.flags, 512);
                this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
                this.pinned_to_top = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.date = inputSerializedData.readInt32(z);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.msg_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2048)) {
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.convert_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                    break;
                }
                break;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-2064385);
                this.flags = readInt322;
                this.name_hidden = TLObject.hasFlag(readInt322, 1);
                this.unsaved = TLObject.hasFlag(this.flags, 32);
                this.refunded = TLObject.hasFlag(this.flags, 512);
                this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
                this.pinned_to_top = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.date = inputSerializedData.readInt32(z);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.msg_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2048)) {
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.convert_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                    this.can_transfer_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                    this.can_resell_at = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            case 2:
                int readInt323 = inputSerializedData.readInt32(z) & (-2031617);
                this.flags = readInt323;
                this.name_hidden = TLObject.hasFlag(readInt323, 1);
                this.unsaved = TLObject.hasFlag(this.flags, 32);
                this.refunded = TLObject.hasFlag(this.flags, 512);
                this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
                this.pinned_to_top = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.date = inputSerializedData.readInt32(z);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.msg_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2048)) {
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.convert_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                    this.can_transfer_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                    this.can_resell_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 32768)) {
                    this.collection_id = Vector.deserializeInt(inputSerializedData, z);
                    break;
                }
                break;
            case 3:
                int readInt324 = inputSerializedData.readInt32(z) & (-1835009);
                this.flags = readInt324;
                this.name_hidden = TLObject.hasFlag(readInt324, 1);
                this.unsaved = TLObject.hasFlag(this.flags, 32);
                this.refunded = TLObject.hasFlag(this.flags, 512);
                this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
                this.pinned_to_top = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
                this.upgrade_separate = TLObject.hasFlag(this.flags, 131072);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.date = inputSerializedData.readInt32(z);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.msg_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2048)) {
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.convert_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                    this.can_transfer_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                    this.can_resell_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 32768)) {
                    this.collection_id = Vector.deserializeInt(inputSerializedData, z);
                }
                if (TLObject.hasFlag(this.flags, 65536)) {
                    this.prepaid_upgrade_hash = inputSerializedData.readString(z);
                    break;
                }
                break;
            case 4:
                int readInt325 = inputSerializedData.readInt32(z) & (-1572865);
                this.flags = readInt325;
                this.name_hidden = TLObject.hasFlag(readInt325, 1);
                this.unsaved = TLObject.hasFlag(this.flags, 32);
                this.refunded = TLObject.hasFlag(this.flags, 512);
                this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
                this.pinned_to_top = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
                this.upgrade_separate = TLObject.hasFlag(this.flags, 131072);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.date = inputSerializedData.readInt32(z);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.msg_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2048)) {
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.convert_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                    this.can_transfer_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                    this.can_resell_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 32768)) {
                    this.collection_id = Vector.deserializeInt(inputSerializedData, z);
                }
                if (TLObject.hasFlag(this.flags, 65536)) {
                    this.prepaid_upgrade_hash = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 262144)) {
                    this.drop_original_details_stars = inputSerializedData.readInt64(z);
                    break;
                }
                break;
            default:
                int readInt326 = inputSerializedData.readInt32(z) & (-1048577);
                this.flags = readInt326;
                this.name_hidden = TLObject.hasFlag(readInt326, 1);
                this.unsaved = TLObject.hasFlag(this.flags, 32);
                this.refunded = TLObject.hasFlag(this.flags, 512);
                this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
                this.pinned_to_top = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
                this.upgrade_separate = TLObject.hasFlag(this.flags, 131072);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.date = inputSerializedData.readInt32(z);
                this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.msg_id = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2048)) {
                    this.saved_id = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.convert_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.upgrade_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.can_export_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.transfer_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                    this.can_transfer_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                    this.can_resell_at = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 32768)) {
                    this.collection_id = Vector.deserializeInt(inputSerializedData, z);
                }
                if (TLObject.hasFlag(this.flags, 65536)) {
                    this.prepaid_upgrade_hash = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 262144)) {
                    this.drop_original_details_stars = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
                    this.gift_num = inputSerializedData.readInt32(z);
                    break;
                }
                break;
        }
    }
}
