// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class m2d extends l2d {
    public static final int constructor = 315061421;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "userFull";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.blocked = TLObject.hasFlag(readInt32, 1);
        this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
        this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
        this.can_pin_message = TLObject.hasFlag(this.flags, 128);
        this.has_scheduled = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.video_calls_available = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.voice_messages_forbidden = TLObject.hasFlag(this.flags, TLObject.FLAG_20);
        this.translations_disabled = TLObject.hasFlag(this.flags, TLObject.FLAG_23);
        this.stories_pinned_available = TLObject.hasFlag(this.flags, 67108864);
        this.blocked_my_stories_from = TLObject.hasFlag(this.flags, TLObject.FLAG_27);
        this.wallpaper_overridden = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
        this.contact_require_premium = TLObject.hasFlag(this.flags, TLObject.FLAG_29);
        this.read_dates_private = TLObject.hasFlag(this.flags, TLObject.FLAG_30);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.sponsored_enabled = TLObject.hasFlag(readInt322, 128);
        this.can_view_revenue = TLObject.hasFlag(this.flags2, 512);
        this.bot_can_manage_emoji_status = TLObject.hasFlag(this.flags2, 1024);
        this.display_gifts_button = TLObject.hasFlag(this.flags2, 65536);
        this.noforwards_my_enabled = TLObject.hasFlag(this.flags2, TLObject.FLAG_23);
        this.noforwards_peer_enabled = TLObject.hasFlag(this.flags2, 16777216);
        this.unofficial_security_risk = TLObject.hasFlag(this.flags2, 67108864);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.about = inputSerializedData.readString(z);
        }
        this.settings = clc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            this.personal_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.profile_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.fallback_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.notify_settings = zkc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.bot_info = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
        this.common_chats_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.theme = czb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.private_forward_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.bot_group_admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.bot_broadcast_admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            this.wallpaper = m4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.stories = flc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.business_work_hours = kub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 2)) {
            this.business_location = hub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 4)) {
            this.business_greeting_message = fub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 8)) {
            this.business_away_message = ytb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.business_intro = gub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.birthday = osb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 64)) {
            this.personal_channel_id = inputSerializedData.readInt64(z);
            this.personal_channel_message = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.stargifts_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.starref_program = ctc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_12)) {
            this.bot_verification = wtb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_14)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 32768)) {
            this.disallowed_stargifts = t0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 131072)) {
            this.stars_rating = gtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.stars_my_pending_rating = gtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars_my_pending_rating_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_20)) {
            this.main_tab = pnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_21)) {
            this.saved_music = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_22)) {
            this.note = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 33554432)) {
            this.bot_manager_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_19)) {
            this.wallet_card = TL_wallet.card.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_27)) {
            this.share_theme = hrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_28)) {
            int readInt323 = inputSerializedData.readInt32(z);
            this.bot_profile_widget = (vtb) TLObject.TLdeserialize("botProfileWidget", 2082111522 != readInt323 ? null : new vtb(), inputSerializedData, readInt323, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.blocked);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.phone_calls_available);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.phone_calls_private);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.can_pin_message);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_12, this.has_scheduled);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, TLObject.FLAG_13, this.video_calls_available);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_20, this.voice_messages_forbidden);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_23, this.translations_disabled);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 67108864, this.stories_pinned_available);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_27, this.blocked_my_stories_from);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_28, this.wallpaper_overridden);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_29, this.contact_require_premium);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_30, this.read_dates_private);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 32768, this.theme != null);
        this.flags = flag14;
        outputSerializedData.writeInt32(flag14);
        int flag15 = TLObject.setFlag(this.flags2, 128, this.sponsored_enabled);
        this.flags2 = flag15;
        int flag16 = TLObject.setFlag(flag15, 512, this.can_view_revenue);
        this.flags2 = flag16;
        int flag17 = TLObject.setFlag(flag16, 1024, this.bot_can_manage_emoji_status);
        this.flags2 = flag17;
        int flag18 = TLObject.setFlag(flag17, 65536, this.display_gifts_button);
        this.flags2 = flag18;
        int flag19 = TLObject.setFlag(flag18, TLObject.FLAG_23, this.noforwards_my_enabled);
        this.flags2 = flag19;
        int flag20 = TLObject.setFlag(flag19, 16777216, this.noforwards_peer_enabled);
        this.flags2 = flag20;
        int flag21 = TLObject.setFlag(flag20, 67108864, this.unofficial_security_risk);
        this.flags2 = flag21;
        int flag22 = TLObject.setFlag(flag21, 131072, this.stars_rating != null);
        this.flags2 = flag22;
        int flag23 = TLObject.setFlag(flag22, 262144, this.stars_my_pending_rating != null);
        this.flags2 = flag23;
        int flag24 = TLObject.setFlag(flag23, TLObject.FLAG_20, this.main_tab != null);
        this.flags2 = flag24;
        int flag25 = TLObject.setFlag(flag24, TLObject.FLAG_19, this.wallet_card != null);
        this.flags2 = flag25;
        int flag26 = TLObject.setFlag(flag25, TLObject.FLAG_27, this.share_theme != null);
        this.flags2 = flag26;
        int flag27 = TLObject.setFlag(flag26, TLObject.FLAG_28, this.bot_profile_widget != null);
        this.flags2 = flag27;
        outputSerializedData.writeInt32(flag27);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.about);
        }
        this.settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            this.personal_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.profile_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.fallback_photo.serializeToStream(outputSerializedData);
        }
        this.notify_settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.bot_info.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.pinned_msg_id);
        }
        outputSerializedData.writeInt32(this.common_chats_count);
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.theme.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.private_forward_name);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.bot_group_admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.bot_broadcast_admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            this.wallpaper.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.stories.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.business_work_hours.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 2)) {
            this.business_location.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 4)) {
            this.business_greeting_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 8)) {
            this.business_away_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.business_intro.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.birthday.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 64)) {
            outputSerializedData.writeInt64(this.personal_channel_id);
            outputSerializedData.writeInt32(this.personal_channel_message);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            outputSerializedData.writeInt32(this.stargifts_count);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.starref_program.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_12)) {
            this.bot_verification.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_14)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars);
        }
        if (TLObject.hasFlag(this.flags2, 32768)) {
            this.disallowed_stargifts.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 131072)) {
            this.stars_rating.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.stars_my_pending_rating.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.stars_my_pending_rating_date);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_20)) {
            this.main_tab.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_21)) {
            this.saved_music.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_22)) {
            this.note.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 33554432)) {
            outputSerializedData.writeInt64(this.bot_manager_id);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_19)) {
            this.wallet_card.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_27)) {
            this.share_theme.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_28)) {
            this.bot_profile_widget.serializeToStream(outputSerializedData);
        }
    }
}
