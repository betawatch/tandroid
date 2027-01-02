// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class mob extends jlb {
    public static final int constructor = 2060538432;
    public int subscription_until_date;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "channel";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.creator = TLObject.hasFlag(readInt32, 1);
        this.left = TLObject.hasFlag(this.flags, 4);
        this.broadcast = TLObject.hasFlag(this.flags, 32);
        this.verified = TLObject.hasFlag(this.flags, 128);
        this.megagroup = TLObject.hasFlag(this.flags, 256);
        this.restricted = TLObject.hasFlag(this.flags, 512);
        this.signatures = TLObject.hasFlag(this.flags, 2048);
        this.min = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.scam = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
        this.has_link = TLObject.hasFlag(this.flags, TLObject.FLAG_20);
        this.has_geo = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
        this.slowmode_enabled = TLObject.hasFlag(this.flags, TLObject.FLAG_22);
        this.call_active = TLObject.hasFlag(this.flags, TLObject.FLAG_23);
        this.call_not_empty = TLObject.hasFlag(this.flags, 16777216);
        this.fake = TLObject.hasFlag(this.flags, 33554432);
        this.gigagroup = TLObject.hasFlag(this.flags, 67108864);
        this.noforwards = TLObject.hasFlag(this.flags, TLObject.FLAG_27);
        this.join_to_send = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
        this.join_request = TLObject.hasFlag(this.flags, TLObject.FLAG_29);
        this.forum = TLObject.hasFlag(this.flags, TLObject.FLAG_30);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.stories_hidden = TLObject.hasFlag(readInt322, 2);
        this.stories_hidden_min = TLObject.hasFlag(this.flags2, 4);
        this.stories_unavailable = TLObject.hasFlag(this.flags2, 8);
        this.signature_profiles = TLObject.hasFlag(this.flags2, TLObject.FLAG_12);
        this.autotranslation = TLObject.hasFlag(this.flags2, 32768);
        this.broadcast_messages_allowed = TLObject.hasFlag(this.flags2, 65536);
        this.monoforum = TLObject.hasFlag(this.flags2, 131072);
        this.forum_tabs = TLObject.hasFlag(this.flags2, TLObject.FLAG_19);
        this.in_news = TLObject.hasFlag(this.flags2, TLObject.FLAG_21);
        this.forum_sidebar = TLObject.hasFlag(this.flags2, TLObject.FLAG_23);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.access_hash = inputSerializedData.readInt64(z);
        }
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 64)) {
            this.username = inputSerializedData.readString(z);
        }
        this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.restriction_reason = Vector.deserialize(inputSerializedData, new fce((byte) 15), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.banned_rights = mlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights = mlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.participants_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.usernames = Vector.deserialize(inputSerializedData, new fce((byte) 16), z);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.stories_max_id = pqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.color = amc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.profile_color = amc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.emoji_status = xtb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            this.level = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.subscription_until_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_13)) {
            this.bot_verification_icon = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_14)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.linked_monoforum_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_20)) {
            this.linked_community_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_22)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.creator);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.left);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.broadcast);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.verified);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 256, this.megagroup);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 512, this.restricted);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 2048, this.signatures);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_12, this.min);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_19, this.scam);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_20, this.has_link);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_21, this.has_geo);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_22, this.slowmode_enabled);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_23, this.call_active);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 16777216, this.call_not_empty);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 33554432, this.fake);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, 67108864, this.gigagroup);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, TLObject.FLAG_27, this.noforwards);
        this.flags = flag17;
        int flag18 = TLObject.setFlag(flag17, TLObject.FLAG_28, this.join_to_send);
        this.flags = flag18;
        int flag19 = TLObject.setFlag(flag18, TLObject.FLAG_29, this.join_request);
        this.flags = flag19;
        int flag20 = TLObject.setFlag(flag19, TLObject.FLAG_30, this.forum);
        this.flags = flag20;
        int flag21 = TLObject.setFlag(flag20, 64, this.username != null);
        this.flags = flag21;
        int flag22 = TLObject.setFlag(flag21, TLObject.FLAG_14, this.admin_rights != null);
        this.flags = flag22;
        int flag23 = TLObject.setFlag(flag22, 32768, this.banned_rights != null);
        this.flags = flag23;
        int flag24 = TLObject.setFlag(flag23, 262144, this.default_banned_rights != null);
        this.flags = flag24;
        outputSerializedData.writeInt32(flag24);
        int flag25 = TLObject.setFlag(this.flags2, 2, this.stories_hidden);
        this.flags2 = flag25;
        int flag26 = TLObject.setFlag(flag25, 4, this.stories_hidden_min);
        this.flags2 = flag26;
        int flag27 = TLObject.setFlag(flag26, 8, this.stories_unavailable);
        this.flags2 = flag27;
        int flag28 = TLObject.setFlag(flag27, TLObject.FLAG_12, this.signature_profiles);
        this.flags2 = flag28;
        int flag29 = TLObject.setFlag(flag28, 32768, this.autotranslation);
        this.flags2 = flag29;
        int flag30 = TLObject.setFlag(flag29, 65536, this.broadcast_messages_allowed);
        this.flags2 = flag30;
        int flag31 = TLObject.setFlag(flag30, 131072, this.monoforum);
        this.flags2 = flag31;
        int flag32 = TLObject.setFlag(flag31, TLObject.FLAG_19, this.forum_tabs);
        this.flags2 = flag32;
        int flag33 = TLObject.setFlag(flag32, TLObject.FLAG_21, this.in_news);
        this.flags2 = flag33;
        int flag34 = TLObject.setFlag(flag33, TLObject.FLAG_23, this.forum_sidebar);
        this.flags2 = flag34;
        int flag35 = TLObject.setFlag(flag34, 16, this.stories_max_id != null);
        this.flags2 = flag35;
        int flag36 = TLObject.setFlag(flag35, 128, this.color != null);
        this.flags2 = flag36;
        int flag37 = TLObject.setFlag(flag36, 256, this.profile_color != null);
        this.flags2 = flag37;
        int flag38 = TLObject.setFlag(flag37, 512, this.emoji_status != null);
        this.flags2 = flag38;
        outputSerializedData.writeInt32(flag38);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            outputSerializedData.writeInt64(this.access_hash);
        }
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.username);
        }
        this.photo.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 512)) {
            Vector.serialize(outputSerializedData, this.restriction_reason);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.banned_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt32(this.participants_count);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            Vector.serialize(outputSerializedData, this.usernames);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.stories_max_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.profile_color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.emoji_status.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            outputSerializedData.writeInt32(this.level);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            outputSerializedData.writeInt32(this.subscription_until_date);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_13)) {
            outputSerializedData.writeInt64(this.bot_verification_icon);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_14)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            outputSerializedData.writeInt64(this.linked_monoforum_id);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_20)) {
            outputSerializedData.writeInt64(this.linked_community_id);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_22)) {
            outputSerializedData.writeInt32(this.pinned_msg_id);
        }
    }
}
