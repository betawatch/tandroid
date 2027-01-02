// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class lmc extends kmc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "peerSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.report_spam = TLObject.hasFlag(readInt32, 1);
        this.add_contact = TLObject.hasFlag(this.flags, 2);
        this.block_contact = TLObject.hasFlag(this.flags, 4);
        this.share_contact = TLObject.hasFlag(this.flags, 8);
        this.need_contacts_exception = TLObject.hasFlag(this.flags, 16);
        this.report_geo = TLObject.hasFlag(this.flags, 32);
        this.autoarchived = TLObject.hasFlag(this.flags, 128);
        this.invite_members = TLObject.hasFlag(this.flags, 256);
        this.request_chat_broadcast = TLObject.hasFlag(this.flags, 1024);
        this.business_bot_paused = TLObject.hasFlag(this.flags, 2048);
        this.business_bot_can_reply = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.spam = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
        if (TLObject.hasFlag(this.flags, 64)) {
            this.geo_distance = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.request_chat_title = inputSerializedData.readString(z);
            this.request_chat_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.business_bot_id = inputSerializedData.readInt64(z);
            this.business_bot_manage_url = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.charge_paid_message_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.registration_month = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.phone_country = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.name_change_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.photo_change_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            this.bot_inviter_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.bot_owner_id = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(608290891);
        int flag = TLObject.setFlag(this.flags, 1, this.report_spam);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.add_contact);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.block_contact);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.share_contact);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.need_contacts_exception);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.report_geo);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 128, this.autoarchived);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 256, this.invite_members);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 1024, this.request_chat_broadcast);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 2048, this.business_bot_paused);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_12, this.business_bot_can_reply);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_21, this.spam);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 32768, this.registration_month != null);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 65536, this.phone_country != null);
        this.flags = flag14;
        outputSerializedData.writeInt32(flag14);
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.geo_distance);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeString(this.request_chat_title);
            outputSerializedData.writeInt32(this.request_chat_date);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            outputSerializedData.writeInt64(this.business_bot_id);
            outputSerializedData.writeString(this.business_bot_manage_url);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            outputSerializedData.writeInt64(this.charge_paid_message_stars);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeString(this.registration_month);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.phone_country);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt32(this.name_change_date);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            outputSerializedData.writeInt32(this.photo_change_date);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            outputSerializedData.writeInt64(this.bot_inviter_id);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            outputSerializedData.writeInt64(this.bot_owner_id);
        }
    }
}
