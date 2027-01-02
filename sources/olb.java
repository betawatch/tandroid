// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class olb extends nlb {
    public static final int constructor = -993731264;
    public int available_min_id;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "channelFull";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_view_participants = TLObject.hasFlag(readInt32, 8);
        this.can_set_username = TLObject.hasFlag(this.flags, 64);
        this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
        this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
        this.can_set_location = TLObject.hasFlag(this.flags, 65536);
        this.has_scheduled = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
        this.can_view_stats = TLObject.hasFlag(this.flags, TLObject.FLAG_20);
        this.blocked = TLObject.hasFlag(this.flags, TLObject.FLAG_22);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.can_delete_channel = TLObject.hasFlag(readInt322, 1);
        this.antispam = TLObject.hasFlag(this.flags2, 2);
        this.participants_hidden = TLObject.hasFlag(this.flags2, 4);
        this.translations_disabled = TLObject.hasFlag(this.flags2, 8);
        this.stories_pinned_available = TLObject.hasFlag(this.flags2, 32);
        this.view_forum_as_messages = TLObject.hasFlag(this.flags2, 64);
        this.restricted_sponsored = TLObject.hasFlag(this.flags2, 2048);
        this.can_view_revenue = TLObject.hasFlag(this.flags2, TLObject.FLAG_12);
        this.paid_media_allowed = TLObject.hasFlag(this.flags2, TLObject.FLAG_14);
        this.can_view_stars_revenue = TLObject.hasFlag(this.flags2, 32768);
        this.paid_reactions_available = TLObject.hasFlag(this.flags2, 65536);
        this.stargifts_available = TLObject.hasFlag(this.flags2, TLObject.FLAG_19);
        this.paid_messages_available = TLObject.hasFlag(this.flags2, TLObject.FLAG_20);
        this.has_welcome_messages = TLObject.hasFlag(this.flags2, 16777216);
        this.id = inputSerializedData.readInt64(z);
        this.about = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.participants_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.admins_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.kicked_count = inputSerializedData.readInt32(z);
            this.banned_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.online_count = inputSerializedData.readInt32(z);
        }
        this.read_inbox_max_id = inputSerializedData.readInt32(z);
        this.read_outbox_max_id = inputSerializedData.readInt32(z);
        this.unread_count = inputSerializedData.readInt32(z);
        this.chat_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            this.exported_invite = cvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.bot_info = Vector.deserialize(inputSerializedData, new fce((byte) 14), z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.migrated_from_chat_id = inputSerializedData.readInt64(z);
            this.migrated_from_max_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.stickerset = uzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.available_min_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.linked_chat_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.location = ykb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.slowmode_seconds = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.slowmode_next_send_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.stats_dc = inputSerializedData.readInt32(z);
        }
        this.pts = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            this.call = j0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.pending_suggestions = Vector.deserializeString(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 67108864)) {
            this.groupcall_default_join_as = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_27)) {
            this.theme_emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_28)) {
            this.requests_pending = inputSerializedData.readInt32(z);
            this.recent_requesters = Vector.deserializeLong(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_29)) {
            this.default_send_as = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
            this.available_reactions = fob.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_13)) {
            this.reactions_limit = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.stories = nmc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.wallpaper = mbd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.boosts_applied = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.boosts_unrestrict = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            this.emojiset = uzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 131072)) {
            this.bot_verification = phb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.stargifts_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_21)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_22)) {
            this.main_tab = upc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_23)) {
            this.guard_bot_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 33554432)) {
            this.share_theme = nvc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.can_set_stickers);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 1024, this.hidden_prehistory);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 65536, this.can_set_location);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, TLObject.FLAG_19, this.has_scheduled);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_20, this.can_view_stats);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_22, this.blocked);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_23, this.exported_invite != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 256, this.stickerset != null);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 32768, this.location != null);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_21, this.call != null);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 67108864, this.groupcall_default_join_as != null);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, TLObject.FLAG_27, this.theme_emoticon != null);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, TLObject.FLAG_29, this.default_send_as != null);
        this.flags = flag15;
        outputSerializedData.writeInt32(flag15);
        int flag16 = TLObject.setFlag(this.flags2, 1, this.can_delete_channel);
        this.flags2 = flag16;
        int flag17 = TLObject.setFlag(flag16, 2, this.antispam);
        this.flags2 = flag17;
        int flag18 = TLObject.setFlag(flag17, 4, this.participants_hidden);
        this.flags2 = flag18;
        int flag19 = TLObject.setFlag(flag18, 8, this.translations_disabled);
        this.flags2 = flag19;
        int flag20 = TLObject.setFlag(flag19, 32, this.stories_pinned_available);
        this.flags2 = flag20;
        int flag21 = TLObject.setFlag(flag20, 64, this.view_forum_as_messages);
        this.flags2 = flag21;
        int flag22 = TLObject.setFlag(flag21, 2048, this.restricted_sponsored);
        this.flags2 = flag22;
        int flag23 = TLObject.setFlag(flag22, TLObject.FLAG_12, this.can_view_revenue);
        this.flags2 = flag23;
        int flag24 = TLObject.setFlag(flag23, TLObject.FLAG_14, this.paid_media_allowed);
        this.flags2 = flag24;
        int flag25 = TLObject.setFlag(flag24, 32768, this.can_view_stars_revenue);
        this.flags2 = flag25;
        int flag26 = TLObject.setFlag(flag25, 65536, this.paid_reactions_available);
        this.flags2 = flag26;
        int flag27 = TLObject.setFlag(flag26, TLObject.FLAG_19, this.stargifts_available);
        this.flags2 = flag27;
        int flag28 = TLObject.setFlag(flag27, TLObject.FLAG_20, this.paid_messages_available);
        this.flags2 = flag28;
        int flag29 = TLObject.setFlag(flag28, 16777216, this.has_welcome_messages);
        this.flags2 = flag29;
        int flag30 = TLObject.setFlag(flag29, 16, this.stories != null);
        this.flags2 = flag30;
        int flag31 = TLObject.setFlag(flag30, 1024, this.emojiset != null);
        this.flags2 = flag31;
        int flag32 = TLObject.setFlag(flag31, 131072, this.bot_verification != null);
        this.flags2 = flag32;
        int flag33 = TLObject.setFlag(flag32, TLObject.FLAG_22, this.main_tab != null);
        this.flags2 = flag33;
        int flag34 = TLObject.setFlag(flag33, 33554432, this.share_theme != null);
        this.flags2 = flag34;
        outputSerializedData.writeInt32(flag34);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeString(this.about);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.participants_count);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.admins_count);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.kicked_count);
            outputSerializedData.writeInt32(this.banned_count);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            outputSerializedData.writeInt32(this.online_count);
        }
        outputSerializedData.writeInt32(this.read_inbox_max_id);
        outputSerializedData.writeInt32(this.read_outbox_max_id);
        outputSerializedData.writeInt32(this.unread_count);
        this.chat_photo.serializeToStream(outputSerializedData);
        this.notify_settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            this.exported_invite.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.bot_info);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.migrated_from_chat_id);
            outputSerializedData.writeInt32(this.migrated_from_max_id);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.pinned_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.stickerset.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeInt32(this.available_min_id);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            outputSerializedData.writeInt64(this.linked_chat_id);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.location.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt32(this.slowmode_seconds);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            outputSerializedData.writeInt32(this.slowmode_next_send_date);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            outputSerializedData.writeInt32(this.stats_dc);
        }
        outputSerializedData.writeInt32(this.pts);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            this.call.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            Vector.serializeString(outputSerializedData, this.pending_suggestions);
        }
        if (TLObject.hasFlag(this.flags, 67108864)) {
            this.groupcall_default_join_as.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_27)) {
            outputSerializedData.writeString(this.theme_emoticon);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_28)) {
            outputSerializedData.writeInt32(this.requests_pending);
            Vector.serializeLong(outputSerializedData, this.recent_requesters);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_29)) {
            this.default_send_as.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
            this.available_reactions.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_13)) {
            outputSerializedData.writeInt32(this.reactions_limit);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.stories.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.wallpaper.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            outputSerializedData.writeInt32(this.boosts_applied);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            outputSerializedData.writeInt32(this.boosts_unrestrict);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            this.emojiset.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 131072)) {
            this.bot_verification.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            outputSerializedData.writeInt32(this.stargifts_count);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_21)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_22)) {
            outputSerializedData.writeInt32(this.main_tab.constructor);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_23)) {
            outputSerializedData.writeInt64(this.guard_bot_id);
        }
        if (TLObject.hasFlag(this.flags2, 33554432)) {
            this.share_theme.serializeToStream(outputSerializedData);
        }
    }
}
