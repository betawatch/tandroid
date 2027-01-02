// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class iad extends w8d {
    public static final int constructor = -1313289085;
    public boolean attach_menu_enabled;
    public boolean bot_guestchat;
    public String lang_code;
    public boolean restricted;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "user";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.self = TLObject.hasFlag(readInt32, 1024);
        this.contact = TLObject.hasFlag(this.flags, 2048);
        this.mutual_contact = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.deleted = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.bot = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
        this.bot_chat_history = TLObject.hasFlag(this.flags, 32768);
        this.bot_nochats = TLObject.hasFlag(this.flags, 65536);
        this.verified = TLObject.hasFlag(this.flags, 131072);
        this.restricted = TLObject.hasFlag(this.flags, 262144);
        this.min = TLObject.hasFlag(this.flags, TLObject.FLAG_20);
        this.bot_inline_geo = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
        this.support = TLObject.hasFlag(this.flags, TLObject.FLAG_23);
        this.scam = TLObject.hasFlag(this.flags, 16777216);
        this.apply_min_photo = TLObject.hasFlag(this.flags, 33554432);
        this.fake = TLObject.hasFlag(this.flags, 67108864);
        this.bot_attach_menu = TLObject.hasFlag(this.flags, TLObject.FLAG_27);
        this.premium = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
        this.attach_menu_enabled = TLObject.hasFlag(this.flags, TLObject.FLAG_29);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.bot_can_edit = TLObject.hasFlag(readInt322, 2);
        this.close_friend = TLObject.hasFlag(this.flags2, 4);
        this.stories_hidden = TLObject.hasFlag(this.flags2, 8);
        byte b = 16;
        this.stories_unavailable = TLObject.hasFlag(this.flags2, 16);
        this.contact_require_premium = TLObject.hasFlag(this.flags2, 1024);
        this.bot_business = TLObject.hasFlag(this.flags2, 2048);
        this.bot_has_main_app = TLObject.hasFlag(this.flags2, TLObject.FLAG_13);
        this.bot_forum_view = TLObject.hasFlag(this.flags2, 65536);
        this.bot_forum_can_manage_topics = TLObject.hasFlag(this.flags2, 131072);
        this.bot_can_manage_bots = TLObject.hasFlag(this.flags2, 262144);
        this.bot_guestchat = TLObject.hasFlag(this.flags2, TLObject.FLAG_19);
        this.bot_guard = TLObject.hasFlag(this.flags2, TLObject.FLAG_20);
        this.bot_forum_sidebar = TLObject.hasFlag(this.flags2, TLObject.FLAG_22);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.access_hash = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.first_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.last_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.username = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.phone = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.photo = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.status = x9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.bot_info_version = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.restriction_reason = Vector.deserialize(inputSerializedData, new fce((byte) 15), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            this.bot_inline_placeholder = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.lang_code = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
            this.emoji_status = xtb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.usernames = Vector.deserialize(inputSerializedData, new fce(b), z);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.stories_max_id = pqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.color = amc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.profile_color = amc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_12)) {
            this.bot_active_users = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_14)) {
            this.bot_verification_icon = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 32768)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_21)) {
            this.linked_community_id = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1024, this.self);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2048, this.contact);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, TLObject.FLAG_12, this.mutual_contact);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_13, this.deleted);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_14, this.bot);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32768, this.bot_chat_history);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 65536, this.bot_nochats);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 131072, this.verified);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 262144, this.restricted);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_20, this.min);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_21, this.bot_inline_geo);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_23, this.support);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 16777216, this.scam);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 33554432, this.apply_min_photo);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 67108864, this.fake);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, TLObject.FLAG_27, this.bot_attach_menu);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, TLObject.FLAG_28, this.premium);
        this.flags = flag17;
        int flag18 = TLObject.setFlag(flag17, TLObject.FLAG_29, this.attach_menu_enabled);
        this.flags = flag18;
        int flag19 = TLObject.setFlag(flag18, 2, this.first_name != null);
        this.flags = flag19;
        int flag20 = TLObject.setFlag(flag19, 4, this.last_name != null);
        this.flags = flag20;
        int flag21 = TLObject.setFlag(flag20, 8, this.username != null);
        this.flags = flag21;
        int flag22 = TLObject.setFlag(flag21, 16, this.phone != null);
        this.flags = flag22;
        int flag23 = TLObject.setFlag(flag22, 32, this.photo != null);
        this.flags = flag23;
        int flag24 = TLObject.setFlag(flag23, 64, this.status != null);
        this.flags = flag24;
        int flag25 = TLObject.setFlag(flag24, TLObject.FLAG_19, this.bot_inline_placeholder != null);
        this.flags = flag25;
        int flag26 = TLObject.setFlag(flag25, TLObject.FLAG_22, this.lang_code != null);
        this.flags = flag26;
        int flag27 = TLObject.setFlag(flag26, TLObject.FLAG_30, this.emoji_status != null);
        this.flags = flag27;
        outputSerializedData.writeInt32(flag27);
        int flag28 = TLObject.setFlag(this.flags2, 2, this.bot_can_edit);
        this.flags2 = flag28;
        int flag29 = TLObject.setFlag(flag28, 4, this.close_friend);
        this.flags2 = flag29;
        int flag30 = TLObject.setFlag(flag29, 8, this.stories_hidden);
        this.flags2 = flag30;
        int flag31 = TLObject.setFlag(flag30, 16, this.stories_unavailable);
        this.flags2 = flag31;
        int flag32 = TLObject.setFlag(flag31, 1024, this.contact_require_premium);
        this.flags2 = flag32;
        int flag33 = TLObject.setFlag(flag32, 2048, this.bot_business);
        this.flags2 = flag33;
        int flag34 = TLObject.setFlag(flag33, TLObject.FLAG_13, this.bot_has_main_app);
        this.flags2 = flag34;
        int flag35 = TLObject.setFlag(flag34, 65536, this.bot_forum_view);
        this.flags2 = flag35;
        int flag36 = TLObject.setFlag(flag35, 131072, this.bot_forum_can_manage_topics);
        this.flags2 = flag36;
        int flag37 = TLObject.setFlag(flag36, 262144, this.bot_can_manage_bots);
        this.flags2 = flag37;
        int flag38 = TLObject.setFlag(flag37, TLObject.FLAG_19, this.bot_guestchat);
        this.flags2 = flag38;
        int flag39 = TLObject.setFlag(flag38, TLObject.FLAG_20, this.bot_guard);
        this.flags2 = flag39;
        int flag40 = TLObject.setFlag(flag39, TLObject.FLAG_22, this.bot_forum_sidebar);
        this.flags2 = flag40;
        int flag41 = TLObject.setFlag(flag40, 32, this.stories_max_id != null);
        this.flags2 = flag41;
        int flag42 = TLObject.setFlag(flag41, 256, this.color != null);
        this.flags2 = flag42;
        int flag43 = TLObject.setFlag(flag42, 512, this.profile_color != null);
        this.flags2 = flag43;
        outputSerializedData.writeInt32(flag43);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.access_hash);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.first_name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.last_name);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.username);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.phone);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.status.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            outputSerializedData.writeInt32(this.bot_info_version);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            Vector.serialize(outputSerializedData, this.restriction_reason);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            outputSerializedData.writeString(this.bot_inline_placeholder);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            outputSerializedData.writeString(this.lang_code);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
            this.emoji_status.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            Vector.serialize(outputSerializedData, this.usernames);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.stories_max_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.profile_color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_12)) {
            outputSerializedData.writeInt32(this.bot_active_users);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_14)) {
            outputSerializedData.writeInt64(this.bot_verification_icon);
        }
        if (TLObject.hasFlag(this.flags2, 32768)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_21)) {
            outputSerializedData.writeInt64(this.linked_community_id);
        }
    }
}
