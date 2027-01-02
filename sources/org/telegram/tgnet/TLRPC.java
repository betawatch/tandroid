package org.telegram.tgnet;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class TLRPC {
    public static final int LAYER = 240;
    public static final int MESSAGE_FLAG_EDITED = 32768;
    public static final int MESSAGE_FLAG_FWD = 4;
    public static final int MESSAGE_FLAG_HAS_BOT_ID = 2048;
    public static final int MESSAGE_FLAG_HAS_ENTITIES = 128;
    public static final int MESSAGE_FLAG_HAS_FROM_ID = 256;
    public static final int MESSAGE_FLAG_HAS_MARKUP = 64;
    public static final int MESSAGE_FLAG_HAS_MEDIA = 512;
    public static final int MESSAGE_FLAG_HAS_VIEWS = 1024;
    public static final int MESSAGE_FLAG_REPLY = 8;

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static abstract class Audio extends TLObject {
        public long access_hash;
        public int date;
        public int dc_id;
        public int duration;
        public long id;
        public byte[] iv;
        public byte[] key;
        public String mime_type;
        public int size;
        public long user_id;

        public static Audio TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_audio_old2;
            switch (i) {
                case TL_audio_old2.constructor /* -945003370 */:
                    tL_audio_old2 = new TL_audio_old2();
                    break;
                case TL_audio_layer45.constructor /* -102543275 */:
                    tL_audio_old2 = new TL_audio_layer45();
                    break;
                case TL_audio_old.constructor /* 1114908135 */:
                    tL_audio_old2 = new TL_audio_old();
                    break;
                case TL_audioEncrypted.constructor /* 1431655926 */:
                    tL_audio_old2 = new TL_audioEncrypted();
                    break;
                case TL_audioEmpty_layer45.constructor /* 1483311320 */:
                    tL_audio_old2 = new TL_audioEmpty_layer45();
                    break;
                default:
                    tL_audio_old2 = null;
                    break;
            }
            return (Audio) TLObject.TLdeserialize((Class<TLObject>) Audio.class, tL_audio_old2, inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static abstract class ChannelParticipant extends TLObject {
        public klb admin_rights;
        public wkb admin_rights_layer92;
        public mlb banned_rights;
        public xkb banned_rights_layer92;
        public boolean can_edit;
        public int date;
        public int flags;
        public long inviter_id;
        public boolean left;
        public ylc peer;
        public long promoted_by;
        public String rank;
        public boolean self;
        public int subscription_until_date;
        public long user_id;
        public boolean via_invite;

        public static ChannelParticipant TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_channelParticipantCreator_layer118;
            switch (i) {
                case TL_channelParticipantCreator_layer118.constructor /* -2138237532 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantCreator_layer118();
                    break;
                case TL_channelParticipantKicked_layer67.constructor /* -1933187430 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantKicked_layer67();
                    break;
                case TL_channelParticipantModerator_layer67.constructor /* -1861910545 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantModerator_layer67();
                    break;
                case TL_channelParticipantEditor_layer67.constructor /* -1743180447 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantEditor_layer67();
                    break;
                case TL_channelParticipantSelf_layer131.constructor /* -1557620115 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantSelf_layer131();
                    break;
                case TL_channelParticipantAdmin_layer92.constructor /* -1473271656 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantAdmin_layer92();
                    break;
                case TL_channelParticipantSelf.constructor /* -1454929382 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantSelf();
                    break;
                case TL_channelParticipant_layer185.constructor /* -1072953408 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipant_layer185();
                    break;
                case TL_channelParticipantLeft_layer125.constructor /* -1010402965 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantLeft_layer125();
                    break;
                case TL_channelParticipant_layer222.constructor /* -885426663 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipant_layer222();
                    break;
                case TL_channelParticipantAdmin_layer131.constructor /* -859915345 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantAdmin_layer131();
                    break;
                case TL_channelParticipantBanned.constructor /* -705647215 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantBanned();
                    break;
                case TL_channelParticipantCreator_layer103.constructor /* -471670279 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantCreator_layer103();
                    break;
                case TL_channelParticipant_layer131.constructor /* 367766557 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipant_layer131();
                    break;
                case TL_channelParticipantLeft.constructor /* 453242886 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantLeft();
                    break;
                case TL_channelParticipant.constructor /* 466961494 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipant();
                    break;
                case TL_channelParticipantBanned_layer125.constructor /* 470789295 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantBanned_layer125();
                    break;
                case TL_channelParticipantBanned_layer92.constructor /* 573315206 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantBanned_layer92();
                    break;
                case TL_channelParticipantSelf_layer133.constructor /* 682146919 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantSelf_layer133();
                    break;
                case TL_channelParticipantCreator.constructor /* 803602899 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantCreator();
                    break;
                case TL_channelParticipantAdmin.constructor /* 885242707 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantAdmin();
                    break;
                case TL_channelParticipantSelf_layer185.constructor /* 900251559 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantSelf_layer185();
                    break;
                case TL_channelParticipantCreator_layer131.constructor /* 1149094475 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantCreator_layer131();
                    break;
                case TL_channelParticipantSelf_layer222.constructor /* 1331723247 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantSelf_layer222();
                    break;
                case TL_channelParticipantBanned_layer131.constructor /* 1352785878 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantBanned_layer131();
                    break;
                case TL_channelParticipantAdmin_layer103.constructor /* 1571450403 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantAdmin_layer103();
                    break;
                case TL_channelParticipantBanned_layer222.constructor /* 1844969806 */:
                    tL_channelParticipantCreator_layer118 = new TL_channelParticipantBanned_layer222();
                    break;
                default:
                    tL_channelParticipantCreator_layer118 = null;
                    break;
            }
            return (ChannelParticipant) TLObject.TLdeserialize((Class<TLObject>) ChannelParticipant.class, tL_channelParticipantCreator_layer118, inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static abstract class FileLocation extends TLObject {
        public int dc_id;
        public byte[] file_reference;
        public byte[] iv;
        public byte[] key;
        public int local_id;
        public long secret;
        public long volume_id;

        public static FileLocation TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_fileLocationToBeDeprecated;
            switch (i) {
                case TL_fileLocationToBeDeprecated.constructor /* -1132476723 */:
                    tL_fileLocationToBeDeprecated = new TL_fileLocationToBeDeprecated();
                    break;
                case TL_fileLocation_layer97.constructor /* 152900075 */:
                    tL_fileLocationToBeDeprecated = new TL_fileLocation_layer97();
                    break;
                case TL_fileLocation_layer82.constructor /* 1406570614 */:
                    tL_fileLocationToBeDeprecated = new TL_fileLocation_layer82();
                    break;
                case TL_fileEncryptedLocation.constructor /* 1431655764 */:
                    tL_fileLocationToBeDeprecated = new TL_fileEncryptedLocation();
                    break;
                case TL_fileLocationUnavailable.constructor /* 2086234950 */:
                    tL_fileLocationToBeDeprecated = new TL_fileLocationUnavailable();
                    break;
                default:
                    tL_fileLocationToBeDeprecated = null;
                    break;
            }
            return (FileLocation) TLObject.TLdeserialize((Class<TLObject>) FileLocation.class, tL_fileLocationToBeDeprecated, inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static abstract class Photo extends TLObject {
        public long access_hash;
        public String caption;
        public int date;
        public int dc_id;
        public byte[] file_reference;
        public int flags;
        public dwb geo;
        public boolean has_stickers;
        public long id;
        public long user_id;
        public ArrayList<qnc> sizes = new ArrayList<>();
        public ArrayList<hbd> video_sizes = new ArrayList<>();

        public static Photo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_photo_layer82;
            switch (i) {
                case TL_photo_layer82.constructor /* -1836524247 */:
                    tL_photo_layer82 = new TL_photo_layer82();
                    break;
                case TL_photo_layer97.constructor /* -1673036328 */:
                    tL_photo_layer82 = new TL_photo_layer97();
                    break;
                case TL_photo_old2.constructor /* -1014792074 */:
                    tL_photo_layer82 = new TL_photo_old2();
                    break;
                case TL_photo_layer55.constructor /* -840088834 */:
                    tL_photo_layer82 = new TL_photo_layer55();
                    break;
                case TL_photo_layer115.constructor /* -797637467 */:
                    tL_photo_layer82 = new TL_photo_layer115();
                    break;
                case TL_photo.constructor /* -82216347 */:
                    tL_photo_layer82 = new TL_photo();
                    break;
                case TL_photo_old.constructor /* 582313809 */:
                    tL_photo_layer82 = new TL_photo_old();
                    break;
                case TL_photoEmpty.constructor /* 590459437 */:
                    tL_photo_layer82 = new TL_photoEmpty();
                    break;
                default:
                    tL_photo_layer82 = null;
                    break;
            }
            return (Photo) TLObject.TLdeserialize((Class<TLObject>) Photo.class, tL_photo_layer82, inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_appWebViewResultUrl extends TLObject {
        public static final int constructor = 1008422669;
        public String url;

        public static TL_appWebViewResultUrl TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_appWebViewResultUrl) TLObject.TLdeserialize((Class<TL_appWebViewResultUrl>) TL_appWebViewResultUrl.class, 1008422669 != i ? null : new TL_appWebViewResultUrl(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.url = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.url);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_attachMenuBot_layer162 extends ifb {
        public static final int constructor = -928371502;

        @Override // ifb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.inactive = TLObject.hasFlag(readInt32, 1);
            this.has_settings = TLObject.hasFlag(this.flags, 2);
            this.request_write_access = TLObject.hasFlag(this.flags, 4);
            this.bot_id = inputSerializedData.readInt64(z);
            this.short_name = inputSerializedData.readString(z);
            this.peer_types = Vector.deserializeEnum(inputSerializedData, new fce((byte) 12), z);
            this.icons = Vector.deserialize(inputSerializedData, new fce((byte) 13), z);
        }

        @Override // ifb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.inactive);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.has_settings);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.request_write_access);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeInt64(this.bot_id);
            outputSerializedData.writeString(this.short_name);
            Vector.serializeEnum(outputSerializedData, this.peer_types);
            Vector.serialize(outputSerializedData, this.icons);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_audioEmpty_layer45 extends Audio {
        public static final int constructor = 1483311320;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_audioEncrypted extends TL_audio_layer45 {
        public static final int constructor = 1431655926;

        @Override // org.telegram.tgnet.TLRPC.TL_audio_layer45, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_audio_layer45, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.size);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_audio_layer45 extends Audio {
        public static final int constructor = -102543275;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.size);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_audio_old extends TL_audio_layer45 {
        public static final int constructor = 1114908135;

        @Override // org.telegram.tgnet.TLRPC.TL_audio_layer45, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_audio_layer45, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.size);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_audio_old2 extends TL_audio_layer45 {
        public static final int constructor = -945003370;

        @Override // org.telegram.tgnet.TLRPC.TL_audio_layer45, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_audio_layer45, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.size);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelAdminLogEventActionChangeTheme extends sib {
        public static final int constructor = -26672755;
        public String new_value;
        public String prev_value;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.prev_value = inputSerializedData.readString(z);
            this.new_value = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.prev_value);
            outputSerializedData.writeString(this.new_value);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelFull_layer101 extends olb {
        public static final int constructor = -1736252138;

        @Override // olb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_view_stats = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = cvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new fce((byte) 14), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.linked_chat_id = inputSerializedData.readInt32(z);
            }
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override // olb, org.telegram.tgnet.TLObject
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
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_12, this.can_view_stats);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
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
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                outputSerializedData.writeInt32((int) this.linked_chat_id);
            }
            outputSerializedData.writeInt32(this.pts);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelFull_layer103 extends olb {
        public static final int constructor = 277964371;

        @Override // olb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_view_stats = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.can_set_location = TLObject.hasFlag(this.flags, 65536);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = cvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new fce((byte) 14), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
                this.linked_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.location = ykb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override // olb, org.telegram.tgnet.TLObject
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
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_12, this.can_view_stats);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 65536, this.can_set_location);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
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
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
                outputSerializedData.writeInt32((int) this.linked_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.location.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.pts);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelFull_layer110 extends olb {
        public static final int constructor = 763976820;

        @Override // olb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_view_stats = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.can_set_location = TLObject.hasFlag(this.flags, 65536);
            this.has_scheduled = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = cvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new fce((byte) 14), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
                this.linked_chat_id = inputSerializedData.readInt32(z);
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
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override // olb, org.telegram.tgnet.TLObject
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
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_12, this.can_view_stats);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 65536, this.can_set_location);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_19, this.has_scheduled);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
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
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
                outputSerializedData.writeInt32((int) this.linked_chat_id);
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
            outputSerializedData.writeInt32(this.pts);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelFull_layer89 extends olb {
        public static final int constructor = -877254512;
        private int call_msg_id;

        @Override // olb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = cvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new fce((byte) 14), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
                this.call_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // olb, org.telegram.tgnet.TLObject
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
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.banned_count);
            }
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
                outputSerializedData.writeInt32(this.call_msg_id);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelFull_layer98 extends olb {
        public static final int constructor = 478652186;

        @Override // olb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_view_stats = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = cvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new fce((byte) 14), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
        }

        @Override // olb, org.telegram.tgnet.TLObject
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
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_12, this.can_view_stats);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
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
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelFull_layer99 extends olb {
        public static final int constructor = 56920439;

        @Override // olb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
            this.can_set_stickers = TLObject.hasFlag(this.flags, 128);
            this.hidden_prehistory = TLObject.hasFlag(this.flags, 1024);
            this.can_view_stats = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.id = inputSerializedData.readInt32(z);
            this.about = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.admins_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.kicked_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.banned_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.online_count = inputSerializedData.readInt32(z);
            }
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = cvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new fce((byte) 14), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override // olb, org.telegram.tgnet.TLObject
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
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_12, this.can_view_stats);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.about);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.admins_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.kicked_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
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
            this.exported_invite.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32((int) this.migrated_from_chat_id);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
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
            outputSerializedData.writeInt32(this.pts);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipant extends ChannelParticipant {
        public static final int constructor = 466961494;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.subscription_until_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 4, this.rank != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.subscription_until_date);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantAdmin extends ChannelParticipant {
        public static final int constructor = 885242707;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            this.self = TLObject.hasFlag(this.flags, 2);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.inviter_id = inputSerializedData.readInt64(z);
            }
            this.promoted_by = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.can_edit);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.self);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt64(this.peer.user_id);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.inviter_id);
            }
            outputSerializedData.writeInt64(this.promoted_by);
            outputSerializedData.writeInt32(this.date);
            this.admin_rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantAdmin_layer103 extends TL_channelParticipantAdmin {
        public static final int constructor = 1571450403;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            this.self = TLObject.hasFlag(this.flags, 2);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.inviter_id = inputSerializedData.readInt32(z);
            }
            this.promoted_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.can_edit);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.self);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.inviter_id);
            }
            outputSerializedData.writeInt32((int) this.promoted_by);
            outputSerializedData.writeInt32(this.date);
            this.admin_rights.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantAdmin_layer131 extends TL_channelParticipantAdmin {
        public static final int constructor = -859915345;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            this.self = TLObject.hasFlag(this.flags, 2);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.inviter_id = inputSerializedData.readInt32(z);
            }
            this.promoted_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.can_edit);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.self);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.inviter_id);
            }
            outputSerializedData.writeInt32((int) this.promoted_by);
            outputSerializedData.writeInt32(this.date);
            this.admin_rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantAdmin_layer92 extends TL_channelParticipantAdmin {
        public static final int constructor = -1473271656;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.inviter_id = inputSerializedData.readInt32(z);
            this.promoted_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            wkb a = wkb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.admin_rights_layer92 = a;
            this.admin_rights = TLRPC.mergeAdminRights(a);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.can_edit);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.inviter_id);
            outputSerializedData.writeInt32((int) this.promoted_by);
            outputSerializedData.writeInt32(this.date);
            this.admin_rights_layer92.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantBanned extends ChannelParticipant {
        public static final int constructor = -705647215;
        public long kicked_by;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.kicked_by = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = mlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.rank != null);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.kicked_by);
            outputSerializedData.writeInt32(this.date);
            this.banned_rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantBanned_layer125 extends TL_channelParticipantBanned {
        public static final int constructor = 470789295;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = mlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.kicked_by);
            outputSerializedData.writeInt32(this.date);
            this.banned_rights.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantBanned_layer131 extends TL_channelParticipantBanned {
        public static final int constructor = 1352785878;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = mlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32((int) this.kicked_by);
            outputSerializedData.writeInt32(this.date);
            this.banned_rights.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantBanned_layer222 extends TL_channelParticipantBanned {
        public static final int constructor = 1844969806;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.kicked_by = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = mlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.kicked_by);
            outputSerializedData.writeInt32(this.date);
            this.banned_rights.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantBanned_layer92 extends TL_channelParticipantBanned {
        public static final int constructor = 573315206;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            xkb a = xkb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.banned_rights_layer92 = a;
            this.banned_rights = TLRPC.mergeBannedRights(a);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.kicked_by);
            outputSerializedData.writeInt32(this.date);
            this.banned_rights_layer92.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantCreator extends ChannelParticipant {
        public static final int constructor = 803602899;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt64(z);
            this.admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.peer.user_id);
            this.admin_rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantCreator_layer103 extends TL_channelParticipantCreator {
        public static final int constructor = -471670279;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantCreator, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantCreator, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.peer.user_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantCreator_layer118 extends TL_channelParticipantCreator {
        public static final int constructor = -2138237532;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantCreator, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantCreator, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantCreator_layer131 extends TL_channelParticipantCreator {
        public static final int constructor = 1149094475;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantCreator, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantCreator, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            this.admin_rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantEditor_layer67 extends TL_channelParticipantAdmin {
        public static final int constructor = -1743180447;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.inviter_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.inviter_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantKicked_layer67 extends ChannelParticipant {
        public static final int constructor = -1933187430;
        public long kicked_by;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.kicked_by);
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantLeft extends ChannelParticipant {
        public static final int constructor = 453242886;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.peer.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantLeft_layer125 extends TL_channelParticipantLeft {
        public static final int constructor = -1010402965;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantLeft, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantLeft, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.peer.user_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantModerator_layer67 extends TL_channelParticipantAdmin {
        public static final int constructor = -1861910545;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.inviter_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.inviter_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantSelf extends ChannelParticipant {
        public static final int constructor = -1454929382;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_invite = TLObject.hasFlag(readInt32, 1);
            this.user_id = inputSerializedData.readInt64(z);
            this.inviter_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.subscription_until_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.rank = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.via_invite);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.rank != null);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeInt64(this.inviter_id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.subscription_until_date);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.rank);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantSelf_layer131 extends TL_channelParticipantSelf {
        public static final int constructor = -1557620115;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantSelf, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.inviter_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantSelf, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32((int) this.inviter_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantSelf_layer133 extends ChannelParticipant {
        public static final int constructor = 682146919;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt64(z);
            this.inviter_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt64(this.inviter_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantSelf_layer185 extends TL_channelParticipantSelf {
        public static final int constructor = 900251559;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantSelf, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_invite = TLObject.hasFlag(readInt32, 1);
            this.user_id = inputSerializedData.readInt64(z);
            this.inviter_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantSelf, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.via_invite);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeInt64(this.inviter_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipantSelf_layer222 extends TL_channelParticipantSelf {
        public static final int constructor = 1331723247;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantSelf, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_invite = TLObject.hasFlag(readInt32, 1);
            this.user_id = inputSerializedData.readInt64(z);
            this.inviter_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.subscription_until_date = inputSerializedData.readInt32(z);
            }
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantSelf, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.via_invite);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeInt64(this.inviter_id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.subscription_until_date);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipant_layer131 extends TL_channelParticipant {
        public static final int constructor = 367766557;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipant_layer185 extends TL_channelParticipant {
        public static final int constructor = -1072953408;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channelParticipant_layer222 extends TL_channelParticipant {
        public static final int constructor = -885426663;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.subscription_until_date = inputSerializedData.readInt32(z);
            }
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.subscription_until_date);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_channel_layer166 extends mob {
        public static final int constructor = 427944574;

        @Override // mob, org.telegram.tgnet.TLObject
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
            byte b = 16;
            if (TLObject.hasFlag(this.flags2, 1)) {
                this.usernames = Vector.deserialize(inputSerializedData, new fce(b), z);
            }
            if (TLObject.hasFlag(this.flags2, 16)) {
                pqc pqcVar = new pqc();
                this.stories_max_id = pqcVar;
                pqcVar.flags |= 1;
                pqcVar.max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                cmc cmcVar = new cmc();
                this.color = cmcVar;
                cmcVar.flags |= 1;
                cmcVar.color = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 32)) {
                amc amcVar = this.color;
                if (amcVar == null) {
                    amcVar = new cmc();
                    this.color = amcVar;
                }
                amcVar.background_emoji_id = inputSerializedData.readInt64(z);
            }
        }

        @Override // mob, org.telegram.tgnet.TLObject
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
            outputSerializedData.writeInt32(flag20);
            int flag21 = TLObject.setFlag(this.flags2, 2, this.stories_hidden);
            this.flags2 = flag21;
            int flag22 = TLObject.setFlag(flag21, 4, this.stories_hidden_min);
            this.flags2 = flag22;
            int flag23 = TLObject.setFlag(flag22, 8, this.stories_unavailable);
            this.flags2 = flag23;
            outputSerializedData.writeInt32(flag23);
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
                pqc pqcVar = this.stories_max_id;
                outputSerializedData.writeInt32(pqcVar == null ? 0 : pqcVar.max_id);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                amc amcVar = this.color;
                outputSerializedData.writeInt32(amcVar == null ? (int) (this.id % 7) : amcVar.color);
            }
            if (TLObject.hasFlag(this.flags2, 32)) {
                amc amcVar2 = this.color;
                outputSerializedData.writeInt64(amcVar2 == null ? 0L : amcVar2.background_emoji_id);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channel_layer48 extends mob {
        public static final int constructor = 1260090630;
        private boolean moderator;

        @Override // mob, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.moderator = TLObject.hasFlag(this.flags, 16);
            this.broadcast = TLObject.hasFlag(this.flags, 32);
            this.verified = TLObject.hasFlag(this.flags, 128);
            this.megagroup = TLObject.hasFlag(this.flags, 256);
            this.restricted = TLObject.hasFlag(this.flags, 512);
            this.signatures = TLObject.hasFlag(this.flags, 2048);
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
        }

        @Override // mob, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.moderator);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.broadcast);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 128, this.verified);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 256, this.megagroup);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 512, this.restricted);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 2048, this.signatures);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeString("");
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channel_layer67 extends mob {
        public static final int constructor = -1588737454;
        private boolean moderator;

        @Override // mob, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.moderator = TLObject.hasFlag(this.flags, 16);
            this.broadcast = TLObject.hasFlag(this.flags, 32);
            this.verified = TLObject.hasFlag(this.flags, 128);
            this.megagroup = TLObject.hasFlag(this.flags, 256);
            this.restricted = TLObject.hasFlag(this.flags, 512);
            this.signatures = TLObject.hasFlag(this.flags, 2048);
            this.min = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
        }

        @Override // mob, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.moderator);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.broadcast);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 128, this.verified);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 256, this.megagroup);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 512, this.restricted);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 2048, this.signatures);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_12, this.min);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt32((int) this.id);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeString("");
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channel_layer72 extends mob {
        public static final int constructor = 213142300;
        private wkb admin_rights_layer92;
        private xkb banned_rights_layer92;

        @Override // mob, org.telegram.tgnet.TLObject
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
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                wkb a = wkb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.admin_rights_layer92 = a;
                this.admin_rights = TLRPC.mergeAdminRights(a);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                xkb a2 = xkb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.banned_rights_layer92 = a2;
                this.banned_rights = TLRPC.mergeBannedRights(a2);
            }
        }

        @Override // mob, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.broadcast);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 128, this.verified);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 256, this.megagroup);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 512, this.restricted);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 2048, this.signatures);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_12, this.min);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt32((int) this.id);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeString("");
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.admin_rights_layer92.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.banned_rights_layer92.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channel_layer77 extends mob {
        public static final int constructor = 1158377749;
        private wkb admin_rights_layer92;
        private xkb banned_rights_layer92;

        @Override // mob, org.telegram.tgnet.TLObject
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
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                wkb a = wkb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.admin_rights_layer92 = a;
                this.admin_rights = TLRPC.mergeAdminRights(a);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                xkb a2 = xkb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.banned_rights_layer92 = a2;
                this.banned_rights = TLRPC.mergeBannedRights(a2);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
        }

        @Override // mob, org.telegram.tgnet.TLObject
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
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32((int) this.id);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeString("");
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.admin_rights_layer92.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.banned_rights_layer92.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channel_layer92 extends mob {
        public static final int constructor = -930515796;
        private wkb admin_rights_layer92;
        private xkb banned_rights_layer92;

        @Override // mob, org.telegram.tgnet.TLObject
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
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.access_hash = inputSerializedData.readInt64(z);
            }
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                wkb a = wkb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.admin_rights_layer92 = a;
                this.admin_rights = TLRPC.mergeAdminRights(a);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                xkb a2 = xkb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.banned_rights_layer92 = a2;
                this.banned_rights = TLRPC.mergeBannedRights(a2);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
        }

        @Override // mob, org.telegram.tgnet.TLObject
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
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32((int) this.id);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                outputSerializedData.writeInt64(this.access_hash);
            }
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeString("");
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.admin_rights_layer92.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.banned_rights_layer92.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt32(this.participants_count);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_channel_old extends mob {
        public static final int constructor = 1737397639;
        private boolean explicit_content;
        private boolean moderator;

        @Override // mob, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.moderator = TLObject.hasFlag(this.flags, 16);
            this.broadcast = TLObject.hasFlag(this.flags, 32);
            this.verified = TLObject.hasFlag(this.flags, 128);
            this.megagroup = TLObject.hasFlag(this.flags, 256);
            this.explicit_content = TLObject.hasFlag(this.flags, 512);
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.username = inputSerializedData.readString(z);
            }
            this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override // mob, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.moderator);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.broadcast);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 128, this.verified);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 256, this.megagroup);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 512, this.explicit_content);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.username);
            }
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_chatChannelParticipant extends qnb {
        public ChannelParticipant channelParticipant;
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_chatParticipants_old extends ynb {
        public static final int constructor = 2017571861;

        @Override // ynb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.chat_id = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participants = Vector.deserialize(inputSerializedData, new fce((byte) 17), z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override // ynb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.chat_id);
            outputSerializedData.writeInt32((int) this.admin_id);
            Vector.serialize(outputSerializedData, this.participants);
            outputSerializedData.writeInt32(this.version);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_chatPhoto_layer115 extends dob {
        public static final int constructor = 1197267925;

        @Override // dob, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // dob, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_chatPhoto_layer126 extends dob {
        public static final int constructor = -770990276;

        @Override // dob, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // dob, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.has_video);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_chatPhoto_layer127 extends dob {
        public static final int constructor = 1200680453;

        @Override // dob, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.stripped_thumb = inputSerializedData.readByteArray(z);
                try {
                    this.strippedBitmap = new BitmapDrawable(uo5.B("b", this.stripped_thumb));
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // dob, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.has_video);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeByteArray(this.stripped_thumb);
            }
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_chatPhoto_layer97 extends dob {
        public static final int constructor = 1632839530;

        @Override // dob, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // dob, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_chat_layer131 extends cpb {
        public static final int constructor = 1004149726;

        @Override // cpb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.deactivated = TLObject.hasFlag(this.flags, 32);
            this.call_active = TLObject.hasFlag(this.flags, TLObject.FLAG_23);
            this.call_not_empty = TLObject.hasFlag(this.flags, 16777216);
            this.id = inputSerializedData.readInt32(z);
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

        @Override // cpb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.deactivated);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_23, this.call_active);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 16777216, this.call_not_empty);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            outputSerializedData.writeInt32((int) this.id);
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

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_chat_layer92 extends cpb {
        public static final int constructor = -652419756;

        @Override // cpb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.deactivated = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.migrated_to = hyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // cpb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.deactivated);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.title);
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.participants_count);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.migrated_to.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_chat_old extends cpb {
        public static final int constructor = 1855757255;

        @Override // cpb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.left = inputSerializedData.readBool(z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override // cpb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.title);
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.participants_count);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeBool(this.left);
            outputSerializedData.writeInt32(this.version);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_chat_old2 extends cpb {
        public static final int constructor = 1930607688;

        @Override // cpb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.deactivated = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override // cpb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.kicked);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.left);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.deactivated);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.title);
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.participants_count);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.version);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_documentEncrypted extends dsb {
        public static final int constructor = 1431655768;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new fce((byte) 18), z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_documentEncrypted_old extends rsb {
        public static final int constructor = 1431655766;

        @Override // rsb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.file_name = inputSerializedData.readString(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // rsb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.file_name);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_document_layer21 extends rsb {
        public static final int constructor = -1627626714;

        @Override // rsb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.file_name = inputSerializedData.readString(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // rsb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.file_name);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_draftMessage_layer165 extends zsb {
        public static final int constructor = -40996577;

        @Override // zsb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.no_webpage = TLObject.hasFlag(readInt32, 2);
            if (TLObject.hasFlag(this.flags, 1)) {
                x3c x3cVar = new x3c();
                x3cVar.flags |= 16;
                x3cVar.reply_to_msg_id = inputSerializedData.readInt32(z);
                this.reply_to = x3cVar;
            }
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            }
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // zsb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                v3c v3cVar = this.reply_to;
                outputSerializedData.writeInt32(v3cVar instanceof x3c ? ((x3c) v3cVar).reply_to_msg_id : 0);
            }
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_fileEncryptedLocation extends FileLocation {
        public static final int constructor = 1431655764;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.dc_id = inputSerializedData.readInt32(z);
            this.volume_id = inputSerializedData.readInt64(z);
            this.local_id = inputSerializedData.readInt32(z);
            this.secret = inputSerializedData.readInt64(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt64(this.volume_id);
            outputSerializedData.writeInt32(this.local_id);
            outputSerializedData.writeInt64(this.secret);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_fileLocationToBeDeprecated extends FileLocation {
        public static final int constructor = -1132476723;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.volume_id = inputSerializedData.readInt64(z);
            this.local_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.volume_id);
            outputSerializedData.writeInt32(this.local_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_fileLocationUnavailable extends FileLocation {
        public static final int constructor = 2086234950;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.volume_id = inputSerializedData.readInt64(z);
            this.local_id = inputSerializedData.readInt32(z);
            this.secret = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.volume_id);
            outputSerializedData.writeInt32(this.local_id);
            outputSerializedData.writeInt64(this.secret);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_fileLocation_layer82 extends TL_fileLocation_layer97 {
        public static final int constructor = 1406570614;

        @Override // org.telegram.tgnet.TLRPC.TL_fileLocation_layer97, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.dc_id = inputSerializedData.readInt32(z);
            this.volume_id = inputSerializedData.readInt64(z);
            this.local_id = inputSerializedData.readInt32(z);
            this.secret = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_fileLocation_layer97, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt64(this.volume_id);
            outputSerializedData.writeInt32(this.local_id);
            outputSerializedData.writeInt64(this.secret);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_fileLocation_layer97 extends FileLocation {
        public static final int constructor = 152900075;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.dc_id = inputSerializedData.readInt32(z);
            this.volume_id = inputSerializedData.readInt64(z);
            this.local_id = inputSerializedData.readInt32(z);
            this.secret = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt64(this.volume_id);
            outputSerializedData.writeInt32(this.local_id);
            outputSerializedData.writeInt64(this.secret);
            outputSerializedData.writeByteArray(this.file_reference);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_groupCallMessage_layer216 extends nwb implements TLJsonBuilder.Serializable, TLJsonParser.Deserializable {
        public static final int constructor = -1870862194;
        public static final String constructorName = "groupCallMessage";
        public long random_id;

        public static TL_groupCallMessage_layer216 TLJsonDeserialize(TLJsonParser tLJsonParser) {
            if (!TextUtils.equals(tLJsonParser.readString("_"), constructorName)) {
                return null;
            }
            try {
                TL_groupCallMessage_layer216 tL_groupCallMessage_layer216 = new TL_groupCallMessage_layer216();
                tL_groupCallMessage_layer216.deserializeFromJson(tLJsonParser);
                return tL_groupCallMessage_layer216;
            } catch (Exception e) {
                xc4.g(e, true);
                return null;
            }
        }

        @Override // org.telegram.tgnet.json.TLJsonParser.Deserializable
        public void deserializeFromJson(TLJsonParser tLJsonParser) {
            this.random_id = tLJsonParser.readInt64("random_id", 0L);
            h1d h1dVar = (h1d) tLJsonParser.readObject("message", new vb((byte) 12));
            this.message = h1dVar;
            Objects.requireNonNull(h1dVar);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.json.TLJsonBuilder.Serializable
        public void serializeToJson(TLJsonBuilder tLJsonBuilder) {
            tLJsonBuilder.writeString("_", constructorName);
            tLJsonBuilder.writeInt64("random_id", this.random_id);
            tLJsonBuilder.writeObject("message", this.message);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.random_id);
            this.message.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_groupCall_layer201 extends vwb {
        public static final int constructor = -839330845;
        private long conference_from_call;

        @Override // vwb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.join_muted = TLObject.hasFlag(readInt32, 2);
            this.can_change_join_muted = TLObject.hasFlag(this.flags, 4);
            this.join_date_asc = TLObject.hasFlag(this.flags, 64);
            this.schedule_start_subscribed = TLObject.hasFlag(this.flags, 256);
            this.can_start_video = TLObject.hasFlag(this.flags, 512);
            this.record_video_active = TLObject.hasFlag(this.flags, 2048);
            this.rtmp_stream = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.listeners_hidden = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.conference = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.participants_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.stream_dc_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.record_start_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.schedule_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.unmuted_video_count = inputSerializedData.readInt32(z);
            }
            this.unmuted_video_limit = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.conference_from_call = inputSerializedData.readInt64(z);
            }
        }

        @Override // vwb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.join_muted);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.can_change_join_muted);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.join_date_asc);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 256, this.schedule_start_subscribed);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 512, this.can_start_video);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.record_video_active);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.rtmp_stream);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.listeners_hidden);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_14, this.conference);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.participants_count);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.stream_dc_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.record_start_date);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeInt32(this.schedule_date);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.unmuted_video_count);
            }
            outputSerializedData.writeInt32(this.unmuted_video_limit);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                outputSerializedData.writeInt64(this.conference_from_call);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_groupCall_layer201_2 extends vwb {
        public static final int constructor = -711498484;

        @Override // vwb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.join_muted = TLObject.hasFlag(readInt32, 2);
            this.can_change_join_muted = TLObject.hasFlag(this.flags, 4);
            this.join_date_asc = TLObject.hasFlag(this.flags, 64);
            this.schedule_start_subscribed = TLObject.hasFlag(this.flags, 256);
            this.can_start_video = TLObject.hasFlag(this.flags, 512);
            this.record_video_active = TLObject.hasFlag(this.flags, 2048);
            this.rtmp_stream = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.listeners_hidden = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.conference = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
            this.creator = TLObject.hasFlag(this.flags, 32768);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.participants_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.stream_dc_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.record_start_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.schedule_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.unmuted_video_count = inputSerializedData.readInt32(z);
            }
            this.unmuted_video_limit = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.invite_link = inputSerializedData.readString(z);
            }
        }

        @Override // vwb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.join_muted);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.can_change_join_muted);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.join_date_asc);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 256, this.schedule_start_subscribed);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 512, this.can_start_video);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 2048, this.record_video_active);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_12, this.rtmp_stream);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_13, this.listeners_hidden);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_14, this.conference);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 32768, this.creator);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.participants_count);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.stream_dc_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.record_start_date);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeInt32(this.schedule_date);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.unmuted_video_count);
            }
            outputSerializedData.writeInt32(this.unmuted_video_limit);
            outputSerializedData.writeInt32(this.version);
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeString(this.invite_link);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_help_premiumPromo_layer144 extends lkd {
        public static final int constructor = -1974518743;

        @Override // lkd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.status_text = inputSerializedData.readString(z);
            this.status_entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            this.video_sections = Vector.deserializeString(inputSerializedData, z);
            this.videos = Vector.deserialize(inputSerializedData, new fce((byte) 19), z);
            this.currency = inputSerializedData.readString(z);
            this.monthly_amount = inputSerializedData.readInt64(z);
            this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
        }

        @Override // lkd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.status_text);
            Vector.serialize(outputSerializedData, this.status_entities);
            Vector.serializeString(outputSerializedData, this.video_sections);
            Vector.serialize(outputSerializedData, this.videos);
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.monthly_amount);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageActionCreatedBroadcastList extends b9c {
        public static final int constructor = 1431655767;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageActionGiftCode_layer167 extends hac {
        public static final int constructor = -758129906;

        @Override // hac, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_giveaway = TLObject.hasFlag(readInt32, 1);
            this.unclaimed = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.boost_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.days = inputSerializedData.readInt32(z) * 30;
            this.slug = inputSerializedData.readString(z);
        }

        @Override // hac, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.via_giveaway);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.unclaimed);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.boost_peer.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(Math.round(this.days / 30.0f));
            outputSerializedData.writeString(this.slug);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageActionGiftCode_layer189 extends hac {
        public static final int constructor = 1737240073;

        @Override // hac, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_giveaway = TLObject.hasFlag(readInt32, 1);
            this.unclaimed = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.boost_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.days = inputSerializedData.readInt32(z) * 30;
            this.slug = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.currency = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.amount = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.cryptoCurrency = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.cryptoAmount = inputSerializedData.readInt64(z);
            }
        }

        @Override // hac, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.via_giveaway);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.unclaimed);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.boost_peer.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(Math.round(this.days / 30.0f));
            outputSerializedData.writeString(this.slug);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.currency);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.amount);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.cryptoCurrency);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.cryptoAmount);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageActionLoginUnknownLocation extends b9c {
        public static final int constructor = 1431655925;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.title = inputSerializedData.readString(z);
            this.address = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.address);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageActionStarGift_layer211 extends ccc {
        public static final int constructor = 1192749220;

        @Override // ccc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.name_hidden = TLObject.hasFlag(readInt32, 1);
            this.saved = TLObject.hasFlag(this.flags, 4);
            this.converted = TLObject.hasFlag(this.flags, 8);
            this.upgraded = TLObject.hasFlag(this.flags, 32);
            this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
            this.refunded = TLObject.hasFlag(this.flags, 512);
            this.prepaid_upgrade = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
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
        }

        @Override // ccc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.name_hidden);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.saved);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.converted);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.upgraded);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 1024, this.can_upgrade);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 512, this.refunded);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_13, this.prepaid_upgrade);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            this.gift.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.message.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.convert_stars);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.upgrade_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.upgrade_stars);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.from_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
                this.peer.serializeToStream(outputSerializedData);
                outputSerializedData.writeInt64(this.saved_id);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageActionTTLChange extends b9c {
        public static final int constructor = 1431655762;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.ttl = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.ttl);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageActionUserJoined extends b9c {
        public static final int constructor = 1431655760;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_messageActionUserUpdatedPhoto extends b9c {
        public static final int constructor = 1431655761;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.newUserPhoto = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.newUserPhoto.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageEncryptedAction extends b9c {
        public static final int constructor = 1431655927;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.encryptedAction = ypb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.encryptedAction.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageForwarded_old extends TL_messageForwarded_old2 {
        public static final int constructor = 99903492;

        @Override // org.telegram.tgnet.TLRPC.TL_messageForwarded_old2, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            dec decVar = new dec();
            this.fwd_from = decVar;
            decVar.from_id = new umc();
            this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
            cec cecVar = this.fwd_from;
            cecVar.flags |= 1;
            cecVar.date = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.out = inputSerializedData.readBool(z);
            this.unread = inputSerializedData.readBool(z);
            this.flags |= 772;
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize == null || TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                return;
            }
            this.message = this.media.captionLegacy;
        }

        @Override // org.telegram.tgnet.TLRPC.TL_messageForwarded_old2, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
            outputSerializedData.writeInt32(this.fwd_from.date);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.out);
            outputSerializedData.writeBool(this.unread);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageForwarded_old2 extends a9c {
        public static final int constructor = -1553471722;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            dec decVar = new dec();
            this.fwd_from = decVar;
            decVar.from_id = new umc();
            this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
            cec cecVar = this.fwd_from;
            cecVar.flags |= 1;
            cecVar.date = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            this.flags |= 772;
            fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize == null || TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                return;
            }
            this.message = this.media.captionLegacy;
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
            outputSerializedData.writeInt32(this.fwd_from.date);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageFwdHeader_layer112 extends dec {
        public static final int constructor = -332168592;

        @Override // dec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                umc umcVar = new umc();
                this.from_id = umcVar;
                umcVar.user_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.from_name = inputSerializedData.readString(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                qmc qmcVar = new qmc();
                this.from_id = qmcVar;
                qmcVar.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // dec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.from_name);
            }
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.from_id.channel_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.channel_post);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.post_author);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.saved_from_msg_id);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageFwdHeader_layer118 extends dec {
        public static final int constructor = 893020267;

        @Override // dec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                umc umcVar = new umc();
                this.from_id = umcVar;
                umcVar.user_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.from_name = inputSerializedData.readString(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                qmc qmcVar = new qmc();
                this.from_id = qmcVar;
                qmcVar.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.psa_type = inputSerializedData.readString(z);
            }
        }

        @Override // dec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.from_name);
            }
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.from_id.channel_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.channel_post);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.post_author);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.saved_from_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.psa_type);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageFwdHeader_layer68 extends dec {
        public static final int constructor = -947462709;

        @Override // dec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                qmc qmcVar = new qmc();
                this.from_id = qmcVar;
                qmcVar.user_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                qmc qmcVar2 = new qmc();
                this.from_id = qmcVar2;
                qmcVar2.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
        }

        @Override // dec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.from_id.channel_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.channel_post);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageFwdHeader_layer72 extends dec {
        public static final int constructor = -85986132;

        @Override // dec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                umc umcVar = new umc();
                this.from_id = umcVar;
                umcVar.user_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                qmc qmcVar = new qmc();
                this.from_id = qmcVar;
                qmcVar.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
        }

        @Override // dec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.from_id.channel_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.channel_post);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.post_author);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageFwdHeader_layer96 extends dec {
        public static final int constructor = 1436466797;

        @Override // dec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                umc umcVar = new umc();
                this.from_id = umcVar;
                umcVar.user_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                qmc qmcVar = new qmc();
                this.from_id = qmcVar;
                qmcVar.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // dec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32((int) this.from_id.channel_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.channel_post);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.post_author);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.saved_from_msg_id);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaAudio_layer45 extends kec {
        public static final int constructor = -961117440;

        @Override // kec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            dsb rsbVar;
            Audio TLdeserialize = Audio.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLdeserialize == null) {
                return;
            }
            if (TLdeserialize instanceof TL_audioEncrypted) {
                rsbVar = new TL_documentEncrypted();
                rsbVar.key = TLdeserialize.key;
                rsbVar.iv = TLdeserialize.iv;
            } else {
                rsbVar = new rsb();
            }
            rsbVar.file_reference = new byte[0];
            rsbVar.id = TLdeserialize.id;
            rsbVar.access_hash = TLdeserialize.access_hash;
            rsbVar.date = TLdeserialize.date;
            String str = TLdeserialize.mime_type;
            if (str == null) {
                str = "audio/ogg";
            }
            rsbVar.mime_type = str;
            rsbVar.size = TLdeserialize.size;
            vnc vncVar = new vnc();
            vncVar.type = "s";
            rsbVar.thumbs.add(vncVar);
            rsbVar.dc_id = TLdeserialize.dc_id;
            gsb gsbVar = new gsb();
            gsbVar.duration = TLdeserialize.duration;
            gsbVar.voice = true;
            rsbVar.attributes.add(gsbVar);
            this.flags = 3;
            this.document = rsbVar;
            this.captionLegacy = "";
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaDocument_layer68 extends kec {
        public static final int constructor = -203411800;

        @Override // kec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.captionLegacy = inputSerializedData.readString(z);
        }

        @Override // kec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.document.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.captionLegacy);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaDocument_layer74 extends kec {
        public static final int constructor = 2084836563;

        @Override // kec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            } else {
                this.document = new ssb();
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.captionLegacy = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.ttl_seconds = inputSerializedData.readInt32(z);
            }
        }

        @Override // kec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.captionLegacy);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.ttl_seconds);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaDocument_old extends kec {
        public static final int constructor = 802824708;

        @Override // kec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // kec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.document.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaPhoto_layer68 extends zec {
        public static final int constructor = 1032643901;

        @Override // zec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.captionLegacy = inputSerializedData.readString(z);
        }

        @Override // zec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.captionLegacy);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaPhoto_layer74 extends zec {
        public static final int constructor = -1256047857;

        @Override // zec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            } else {
                this.photo = new TL_photoEmpty();
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.captionLegacy = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.ttl_seconds = inputSerializedData.readInt32(z);
            }
        }

        @Override // zec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.captionLegacy);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.ttl_seconds);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaPhoto_old extends zec {
        public static final int constructor = -926655958;

        @Override // zec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // zec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.photo.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaStory_layer162 extends fec {
        public static final int constructor = -877523576;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_mention = TLObject.hasFlag(readInt32, 2);
            this.user_id = inputSerializedData.readInt64(z);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.storyItem = i0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            umc umcVar = new umc();
            this.peer = umcVar;
            umcVar.user_id = this.user_id;
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            i0d i0dVar = this.storyItem;
            int i = this.flags;
            if (i0dVar != null) {
                this.flags = i | 1;
            } else {
                this.flags = i & (-2);
            }
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.via_mention);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.storyItem.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaUnsupported_old extends ffc {
        public static final int constructor = 694364726;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.bytes = inputSerializedData.readByteArray(z);
        }

        @Override // ffc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaVenue_layer71 extends fec {
        public static final int constructor = 2031269663;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.geo = dwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.title = inputSerializedData.readString(z);
            this.address = inputSerializedData.readString(z);
            this.provider = inputSerializedData.readString(z);
            this.venue_id = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.geo.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.address);
            outputSerializedData.writeString(this.provider);
            outputSerializedData.writeString(this.venue_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaVideo_layer45 extends kec {
        public static final int constructor = 1540298357;

        @Override // kec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            qvd.c(this, Video.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z), inputSerializedData.readString(z));
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageMediaVideo_old extends kec {
        public static final int constructor = -1563278704;

        @Override // kec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            qvd.c(this, Video.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z), "");
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageReactions_layer137 extends tfc {
        public static final int constructor = -1199954735;

        @Override // tfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.min = TLObject.hasFlag(readInt32, 1);
            this.results = Vector.deserialize(inputSerializedData, new fce((byte) 21), z);
        }

        @Override // tfc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.min);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            Vector.serialize(outputSerializedData, this.results);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_messageReplyHeader_layer165_2 extends bgc {
        public static final int constructor = 1029445267;

        @Override // bgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.reply_to_scheduled = TLObject.hasFlag(readInt32, 4);
            this.forum_topic = TLObject.hasFlag(this.flags, 8);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.reply_to_peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.reply_from = cec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.reply_to_top_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.quote_text = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.quote_entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            }
        }

        @Override // bgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 4, this.reply_to_scheduled);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 8, this.forum_topic);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.reply_to_msg_id);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.reply_to_peer_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.reply_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.reply_to_top_id);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.quote_text);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.quote_entities);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageService_old extends ogc {
        public static final int constructor = -1618124613;

        @Override // ogc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.out = inputSerializedData.readBool(z);
            this.unread = inputSerializedData.readBool(z);
            this.flags |= 256;
            this.date = inputSerializedData.readInt32(z);
            this.action = b9c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // ogc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.out);
            outputSerializedData.writeBool(this.unread);
            outputSerializedData.writeInt32(this.date);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messageService_old2 extends ogc {
        public static final int constructor = 495384334;

        @Override // ogc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.action = b9c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.flags |= 256;
        }

        @Override // ogc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_layer104 extends lgc {
        public static final int constructor = 1157215293;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
            this.from_scheduled = TLObject.hasFlag(this.flags, 262144);
            this.legacy = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                umc umcVar = new umc();
                this.from_id = umcVar;
                umcVar.user_id = inputSerializedData.readInt32(z);
            }
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = cec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.flags |= 16;
                bgcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null) {
                    this.ttl = TLdeserialize.ttl_seconds;
                }
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.edit_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.grouped_id = inputSerializedData.readInt64(z);
            }
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.out);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_13, this.silent);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_14, this.post);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 262144, this.from_scheduled);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_19, this.legacy);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32((int) this.via_bot_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.edit_date);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeString(this.post_author);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt64(this.grouped_id);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_layer117 extends lgc {
        public static final int constructor = 1160515173;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
            this.from_scheduled = TLObject.hasFlag(this.flags, 262144);
            this.legacy = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
            this.edit_hide = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                umc umcVar = new umc();
                this.from_id = umcVar;
                umcVar.user_id = inputSerializedData.readInt32(z);
            }
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = cec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.flags |= 16;
                bgcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null) {
                    this.ttl = TLdeserialize.ttl_seconds;
                }
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.edit_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.grouped_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
                this.restriction_reason = Vector.deserialize(inputSerializedData, new fce((byte) 15), z);
            }
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.out);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_13, this.silent);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_14, this.post);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 262144, this.from_scheduled);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_19, this.legacy);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_21, this.edit_hide);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32((int) this.via_bot_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.edit_date);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeString(this.post_author);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt64(this.grouped_id);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
                Vector.serialize(outputSerializedData, this.restriction_reason);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_layer47 extends lgc {
        public static final int constructor = -913120932;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                umc umcVar = new umc();
                this.from_id = umcVar;
                umcVar.user_id = inputSerializedData.readInt32(z);
            }
            ylc a = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = a;
            if (this.from_id == null) {
                this.from_id = a;
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = new dec();
                ylc a2 = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (a2 != null) {
                    cec cecVar = this.fwd_from;
                    cecVar.from_id = a2;
                    cecVar.flags |= 1;
                }
                this.fwd_from.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.flags |= 16;
                bgcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new nec();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                ylc ylcVar = this.fwd_from.from_id;
                if (ylcVar != null) {
                    ylcVar.serializeToStream(outputSerializedData);
                }
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32((int) this.via_bot_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_layer68 extends lgc {
        public static final int constructor = -1063525281;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
            this.with_my_score = TLObject.hasFlag(this.flags, TLObject.FLAG_30);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                umc umcVar = new umc();
                this.from_id = umcVar;
                umcVar.user_id = inputSerializedData.readInt32(z);
            }
            ylc a = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = a;
            if (this.from_id == null) {
                this.from_id = a;
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = cec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.flags |= 16;
                bgcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new nec();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.edit_date = inputSerializedData.readInt32(z);
            }
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_13, this.silent);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, TLObject.FLAG_14, this.post);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_30, this.with_my_score);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32((int) this.via_bot_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.edit_date);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_layer72 extends lgc {
        public static final int constructor = -1864508399;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.silent = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.post = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                umc umcVar = new umc();
                this.from_id = umcVar;
                umcVar.user_id = inputSerializedData.readInt32(z);
            }
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = cec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.flags |= 16;
                bgcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null) {
                    this.ttl = TLdeserialize.ttl_seconds;
                }
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.edit_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.post_author = inputSerializedData.readString(z);
            }
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.out);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_13, this.silent);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_14, this.post);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeInt32((int) this.via_bot_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.edit_date);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeString(this.post_author);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_old extends lgc {
        public static final int constructor = 585853626;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.out = inputSerializedData.readBool(z);
            this.unread = inputSerializedData.readBool(z);
            this.flags |= 768;
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize == null || TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                return;
            }
            this.message = this.media.captionLegacy;
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.out);
            outputSerializedData.writeBool(this.unread);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_old2 extends lgc {
        public static final int constructor = 1450613171;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize == null || TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                return;
            }
            this.message = this.media.captionLegacy;
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_old3 extends lgc {
        public static final int constructor = -1481959023;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                dec decVar = new dec();
                this.fwd_from = decVar;
                decVar.from_id = new umc();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                cec cecVar = this.fwd_from;
                cecVar.flags |= 1;
                cecVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.flags |= 16;
                bgcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize == null || TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                return;
            }
            this.message = this.media.captionLegacy;
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_old4 extends lgc {
        public static final int constructor = -1023016155;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                dec decVar = new dec();
                this.fwd_from = decVar;
                decVar.from_id = new umc();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                cec cecVar = this.fwd_from;
                cecVar.flags |= 1;
                cecVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.flags |= 16;
                bgcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_old5 extends lgc {
        public static final int constructor = -260565816;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                dec decVar = new dec();
                this.fwd_from = decVar;
                decVar.from_id = new umc();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                cec cecVar = this.fwd_from;
                cecVar.flags |= 1;
                cecVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.flags |= 16;
                bgcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            }
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_old6 extends lgc {
        public static final int constructor = 736885382;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 256;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                dec decVar = new dec();
                this.fwd_from = decVar;
                decVar.from_id = new umc();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                cec cecVar = this.fwd_from;
                cecVar.flags |= 1;
                cecVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.flags |= 16;
                bgcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new nec();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            }
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32((int) this.fwd_from.from_id.user_id);
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_old7 extends lgc {
        public static final int constructor = 1537633299;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                umc umcVar = new umc();
                this.from_id = umcVar;
                umcVar.user_id = inputSerializedData.readInt32(z);
            }
            ylc a = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = a;
            if (this.from_id == null) {
                this.from_id = a;
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = new dec();
                ylc a2 = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (a2 != null) {
                    cec cecVar = this.fwd_from;
                    cecVar.from_id = a2;
                    cecVar.flags |= 1;
                }
                this.fwd_from.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.flags |= 16;
                bgcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new nec();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32((int) this.from_id.user_id);
            }
            this.peer_id.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                ylc ylcVar = this.fwd_from.from_id;
                if (ylcVar != null) {
                    ylcVar.serializeToStream(outputSerializedData);
                }
                outputSerializedData.writeInt32(this.fwd_from.date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.reply_to.reply_to_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.views);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_secret extends lgc {
        public static final int constructor = 1431655930;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.ttl = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.reply_to_random_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.grouped_id = inputSerializedData.readInt64(z);
            }
            dj0.B(this.message, this.entities);
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.entities);
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeString(this.via_bot_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.reply_to.reply_to_random_id);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt64(this.grouped_id);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_secret_layer72 extends lgc {
        public static final int constructor = 1431655929;

        @Override // lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.ttl = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            this.entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                bgc bgcVar = new bgc();
                this.reply_to = bgcVar;
                bgcVar.reply_to_random_id = inputSerializedData.readInt64(z);
            }
            dj0.B(this.message, this.entities);
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.entities);
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeString(this.via_bot_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.reply_to.reply_to_random_id);
            }
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_message_secret_old extends TL_message_secret {
        public static final int constructor = 1431655928;

        @Override // org.telegram.tgnet.TLRPC.TL_message_secret, lgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.ttl = inputSerializedData.readInt32(z);
            umc umcVar = new umc();
            this.from_id = umcVar;
            umcVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            fec TLdeserialize = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            dj0.B(this.message, this.entities);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_message_secret, lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.unread);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 16, this.mentioned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.media_unread);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeInt32((int) this.from_id.user_id);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
            pvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messages_getStatsURL extends TLMethod<rzc> {
        public static final int constructor = -2127811866;
        public boolean dark;
        public int flags;
        public String params;
        public r2c peer;

        @Override // org.telegram.tgnet.TLMethod
        public rzc deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return (rzc) TLObject.TLdeserialize("statsURL", 1202287072 != i ? null : new rzc(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
        public String getName() {
            return "messages.getStatsURL";
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.dark);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.params);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_payments_giveawayInfoResults_layer186 extends lqd {
        public static final int constructor = 13456752;

        @Override // lqd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.winner = TLObject.hasFlag(readInt32, 1);
            this.refunded = TLObject.hasFlag(this.flags, 2);
            this.start_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.gift_code_slug = inputSerializedData.readString(z);
            }
            this.finish_date = inputSerializedData.readInt32(z);
            this.winners_count = inputSerializedData.readInt32(z);
            this.activated_count = inputSerializedData.readInt32(z);
        }

        @Override // lqd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.winner);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.refunded);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32(this.start_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.gift_code_slug);
            }
            outputSerializedData.writeInt32(this.finish_date);
            outputSerializedData.writeInt32(this.winners_count);
            outputSerializedData.writeInt32(this.activated_count);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_peerNotifySettingsEmpty_layer77 extends hmc {
        public static final int constructor = 1889961234;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_peerNotifySettings_layer77 extends imc {
        public static final int constructor = -1697798976;
        private String sound;

        @Override // imc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.show_previews = TLObject.hasFlag(readInt32, 1);
            this.silent = TLObject.hasFlag(this.flags, 2);
            this.mute_until = inputSerializedData.readInt32(z);
            this.sound = inputSerializedData.readString(z);
        }

        @Override // imc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.show_previews);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.silent);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32(this.mute_until);
            outputSerializedData.writeString(this.sound);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_photo extends Photo {
        public static final int constructor = -82216347;

        /* JADX INFO: Access modifiers changed from: private */
        public qnc lambda$readParams$0(InputSerializedData inputSerializedData, int i, boolean z) {
            long j = this.id;
            qnc a = qnc.a(inputSerializedData, i, z);
            woe.a(a, j, 0L);
            return a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public hbd lambda$readParams$1(InputSerializedData inputSerializedData, int i, boolean z) {
            long j = this.id;
            hbd TLdeserialize = hbd.TLdeserialize(inputSerializedData, i, z);
            zoe.a(TLdeserialize, j, 0L);
            return TLdeserialize;
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            final byte b = 1;
            this.has_stickers = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            final byte b2 = 0;
            this.sizes = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) { // from class: xoe
                public final /* synthetic */ TLRPC.TL_photo b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.Vector.TLDeserializer
                public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                    qnc lambda$readParams$0;
                    hbd lambda$readParams$1;
                    byte b3 = b2;
                    TLRPC.TL_photo tL_photo = this.b;
                    switch (b3) {
                        case 0:
                            lambda$readParams$0 = tL_photo.lambda$readParams$0(inputSerializedData2, i, z2);
                            return lambda$readParams$0;
                        default:
                            lambda$readParams$1 = tL_photo.lambda$readParams$1(inputSerializedData2, i, z2);
                            return lambda$readParams$1;
                    }
                }
            }, z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.video_sizes = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) { // from class: xoe
                    public final /* synthetic */ TLRPC.TL_photo b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.Vector.TLDeserializer
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        qnc lambda$readParams$0;
                        hbd lambda$readParams$1;
                        byte b3 = b;
                        TLRPC.TL_photo tL_photo = this.b;
                        switch (b3) {
                            case 0:
                                lambda$readParams$0 = tL_photo.lambda$readParams$0(inputSerializedData2, i, z2);
                                return lambda$readParams$0;
                            default:
                                lambda$readParams$1 = tL_photo.lambda$readParams$1(inputSerializedData2, i, z2);
                                return lambda$readParams$1;
                        }
                    }
                }, z);
            }
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.has_stickers);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            Vector.serialize(outputSerializedData, this.sizes);
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.video_sizes);
            }
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_photoEmpty extends Photo {
        public static final int constructor = 590459437;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_photo_layer115 extends TL_photo {
        public static final int constructor = -797637467;

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_stickers = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.sizes = Vector.deserialize(inputSerializedData, new fce((byte) 22), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.has_stickers);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            Vector.serialize(outputSerializedData, this.sizes);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_photo_layer55 extends TL_photo {
        public static final int constructor = -840088834;

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.sizes = Vector.deserialize(inputSerializedData, new fce((byte) 22), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            Vector.serialize(outputSerializedData, this.sizes);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_photo_layer82 extends TL_photo {
        public static final int constructor = -1836524247;

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_stickers = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.sizes = Vector.deserialize(inputSerializedData, new fce((byte) 22), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.has_stickers);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            Vector.serialize(outputSerializedData, this.sizes);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_photo_layer97 extends TL_photo {
        public static final int constructor = -1673036328;

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_stickers = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.sizes = Vector.deserialize(inputSerializedData, new fce((byte) 22), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.has_stickers);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            Vector.serialize(outputSerializedData, this.sizes);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_photo_old extends TL_photo {
        public static final int constructor = 582313809;

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.caption = inputSerializedData.readString(z);
            this.geo = dwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.sizes = Vector.deserialize(inputSerializedData, new fce((byte) 22), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.caption);
            this.geo.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.sizes);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_photo_old2 extends TL_photo {
        public static final int constructor = -1014792074;

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.geo = dwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.sizes = Vector.deserialize(inputSerializedData, new fce((byte) 22), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            this.geo.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.sizes);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_premiumGiftOption extends TLObject {
        public static final int constructor = 2042649079;
        public long amount;
        public String bot_url;
        public String currency;
        public int flags;
        public int months;
        public String store_product;

        public static TL_premiumGiftOption TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_premiumGiftOption) TLObject.TLdeserialize((Class<TLObject>) TL_premiumGiftOption.class, i != 1958953753 ? i != 2042649079 ? null : new TL_premiumGiftOption() : new TL_premiumGiftOption_layer199(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.months = inputSerializedData.readInt32(z);
            this.currency = inputSerializedData.readString(z);
            this.amount = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.bot_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.store_product = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32(this.months);
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.amount);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.bot_url);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.store_product);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_premiumGiftOption_layer199 extends TL_premiumGiftOption {
        public static final int constructor = 1958953753;

        @Override // org.telegram.tgnet.TLRPC.TL_premiumGiftOption, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.months = inputSerializedData.readInt32(z);
            this.currency = inputSerializedData.readString(z);
            this.amount = inputSerializedData.readInt64(z);
            this.bot_url = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.store_product = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLRPC.TL_premiumGiftOption, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32(this.months);
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.amount);
            outputSerializedData.writeString(this.bot_url);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.store_product);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_reactionCount_layer144 extends bqc {
        public static final int constructor = 1873957073;

        @Override // bqc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.reaction = zpc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.count = inputSerializedData.readInt32(z);
        }

        @Override // bqc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            this.reaction.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.count);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_replyInlineMarkup_layer228_old extends sqc {
        public static final int constructor = 1492647094;
        private int flags;

        @Override // sqc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.force_reply = TLObject.hasFlag(readInt32, 32);
            this.rows = Vector.deserialize(inputSerializedData, new fce((byte) 23), z);
        }

        @Override // sqc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.force_reply);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            Vector.serialize(outputSerializedData, this.rows);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_simpleWebViewResultUrl extends TLObject {
        public static final int constructor = -2010155333;
        public String url;

        public static TL_simpleWebViewResultUrl TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_simpleWebViewResultUrl) TLObject.TLdeserialize((Class<TL_simpleWebViewResultUrl>) TL_simpleWebViewResultUrl.class, -2010155333 != i ? null : new TL_simpleWebViewResultUrl(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.url = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.url);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_stickerSet_layer75 extends b0d {
        public static final int constructor = -852477119;

        @Override // b0d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.installed = TLObject.hasFlag(readInt32, 1);
            this.archived = TLObject.hasFlag(this.flags, 2);
            this.official = TLObject.hasFlag(this.flags, 4);
            this.masks = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.short_name = inputSerializedData.readString(z);
            this.count = inputSerializedData.readInt32(z);
            this.hash = inputSerializedData.readInt32(z);
        }

        @Override // b0d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.installed);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.archived);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.official);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.masks);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.short_name);
            outputSerializedData.writeInt32(this.count);
            outputSerializedData.writeInt32(this.hash);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_themeSettings_layer131 extends k1d {
        public static final int constructor = -1676371894;

        @Override // k1d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32;
            int readInt322;
            this.flags = inputSerializedData.readInt32(z);
            this.base_theme = vfb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.accent_color = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1) && (readInt322 = inputSerializedData.readInt32(z)) != 0) {
                this.message_colors.add(Integer.valueOf(readInt322));
            }
            if (TLObject.hasFlag(this.flags, 1) && (readInt32 = inputSerializedData.readInt32(z)) != 0) {
                this.message_colors.add(0, Integer.valueOf(readInt32));
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.wallpaper = mbd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // k1d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32(this.base_theme.constructor);
            outputSerializedData.writeInt32(this.accent_color);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.message_colors.size() > 1 ? this.message_colors.get(1).intValue() : 0);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.message_colors.size() > 0 ? this.message_colors.get(0).intValue() : 0);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.wallpaper.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userContact_old extends TL_userContact_old2 {
        public static final int constructor = -218397927;

        @Override // org.telegram.tgnet.TLRPC.TL_userContact_old2, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = x9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_userContact_old2, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userContact_old2 extends w8d {
        public static final int constructor = -894214632;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = x9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userDeleted_old extends TL_userDeleted_old2 {
        public static final int constructor = -1298475060;

        @Override // org.telegram.tgnet.TLRPC.TL_userDeleted_old2, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_userDeleted_old2, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userDeleted_old2 extends w8d {
        public static final int constructor = -704549510;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userForeign_old extends TL_userForeign_old2 {
        public static final int constructor = 1377093789;

        @Override // org.telegram.tgnet.TLRPC.TL_userForeign_old2, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.photo = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = x9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_userForeign_old2, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeInt64(this.access_hash);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userForeign_old2 extends w8d {
        public static final int constructor = 123533224;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.photo = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = x9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeInt64(this.access_hash);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userFull_layer101 extends y8d {
        public static final int constructor = 1951750604;
        public lid link;

        @Override // y8d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.user = w8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            int readInt322 = inputSerializedData.readInt32(z);
            this.link = (lid) TLObject.TLdeserialize("contacts.link", 986597452 != readInt322 ? null : new lid(), inputSerializedData, readInt322, z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = igb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // y8d, org.telegram.tgnet.TLObject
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
            outputSerializedData.writeInt32(flag4);
            this.user.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.about);
            }
            this.link.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo.serializeToStream(outputSerializedData);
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
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userFull_layer123 extends y8d {
        public static final int constructor = -302941166;

        @Override // y8d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.has_scheduled = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.video_calls_available = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.user = w8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.settings = kmc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = igb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // y8d, org.telegram.tgnet.TLObject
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
            outputSerializedData.writeInt32(flag5);
            this.user.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.about);
            }
            this.settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo.serializeToStream(outputSerializedData);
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
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userFull_layer131 extends y8d {
        public static final int constructor = 328899191;

        @Override // y8d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.has_scheduled = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.video_calls_available = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.user = w8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.settings = kmc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = igb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
        }

        @Override // y8d, org.telegram.tgnet.TLObject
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
            outputSerializedData.writeInt32(flag6);
            this.user.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.about);
            }
            this.settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo.serializeToStream(outputSerializedData);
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
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userFull_layer134 extends y8d {
        public static final int constructor = -694681851;

        @Override // y8d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.has_scheduled = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.video_calls_available = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.user = w8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.settings = kmc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = igb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.theme = eci.a(inputSerializedData.readString(z));
            }
        }

        @Override // y8d, org.telegram.tgnet.TLObject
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
            job jobVar = this.theme;
            String str = jobVar instanceof kob ? ((kob) jobVar).emoticon : null;
            int flag7 = TLObject.setFlag(flag6, 32768, str != null);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            this.user.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.about);
            }
            this.settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo.serializeToStream(outputSerializedData);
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
                outputSerializedData.writeString(str);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userFull_layer98 extends y8d {
        public static final int constructor = -1901811583;
        public lid link;

        @Override // y8d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.user = w8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            int readInt322 = inputSerializedData.readInt32(z);
            this.link = (lid) TLObject.TLdeserialize("contacts.link", 986597452 != readInt322 ? null : new lid(), inputSerializedData, readInt322, z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = igb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
        }

        @Override // y8d, org.telegram.tgnet.TLObject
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
            outputSerializedData.writeInt32(flag4);
            this.user.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.about);
            }
            this.link.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo.serializeToStream(outputSerializedData);
            }
            this.notify_settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.pinned_msg_id);
            }
            outputSerializedData.writeInt32(this.common_chats_count);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userProfilePhoto_layer115 extends v9d {
        public static final int constructor = -321430132;

        @Override // v9d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // v9d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.photo_id);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userProfilePhoto_layer126 extends v9d {
        public static final int constructor = 1775479590;

        @Override // v9d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // v9d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.has_video);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.photo_id);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userProfilePhoto_layer127 extends v9d {
        public static final int constructor = -865771401;

        @Override // v9d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.stripped_thumb = inputSerializedData.readByteArray(z);
                try {
                    this.strippedBitmap = new BitmapDrawable(uo5.B("b", this.stripped_thumb));
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // v9d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.has_video);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.photo_id);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeByteArray(this.stripped_thumb);
            }
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userProfilePhoto_layer97 extends v9d {
        public static final int constructor = -715532088;

        @Override // v9d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // v9d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.photo_id);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userProfilePhoto_old extends v9d {
        public static final int constructor = -1727196013;

        @Override // v9d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // v9d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userRequest_old extends TL_userRequest_old2 {
        public static final int constructor = 585682608;

        @Override // org.telegram.tgnet.TLRPC.TL_userRequest_old2, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = x9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_userRequest_old2, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userRequest_old2 extends w8d {
        public static final int constructor = -640891665;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = x9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userSelf_old extends TL_userSelf_old3 {
        public static final int constructor = 1912944108;
        private boolean inactive;

        @Override // org.telegram.tgnet.TLRPC.TL_userSelf_old3, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = x9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.inactive = inputSerializedData.readBool(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_userSelf_old3, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.inactive);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userSelf_old2 extends TL_userSelf_old3 {
        public static final int constructor = 1879553105;
        private boolean inactive;

        @Override // org.telegram.tgnet.TLRPC.TL_userSelf_old3, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = x9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.inactive = inputSerializedData.readBool(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_userSelf_old3, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.inactive);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_userSelf_old3 extends w8d {
        public static final int constructor = 476112392;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = u9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = x9d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.id);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeString(this.phone);
            this.photo.serializeToStream(outputSerializedData);
            this.status.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_user_layer166 extends iad {
        public static final int constructor = -346018011;

        @Override // iad, org.telegram.tgnet.TLObject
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
            try {
                if (TLObject.hasFlag(this.flags2, 32)) {
                    pqc pqcVar = new pqc();
                    this.stories_max_id = pqcVar;
                    pqcVar.flags |= 2;
                    pqcVar.max_id = inputSerializedData.readInt32(z);
                }
            } catch (Throwable th) {
                xc4.g(th, true);
            }
            if (TLObject.hasFlag(this.flags2, 128)) {
                cmc cmcVar = new cmc();
                this.color = cmcVar;
                cmcVar.flags |= 1;
                cmcVar.color = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                amc amcVar = this.color;
                if (amcVar == null) {
                    amcVar = new cmc();
                    this.color = amcVar;
                }
                amcVar.background_emoji_id = inputSerializedData.readInt64(z);
            }
        }

        @Override // iad, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            if (this.username == null) {
                this.flags &= -9;
            }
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
            outputSerializedData.writeInt32(flag18);
            int flag19 = TLObject.setFlag(this.flags2, 2, this.bot_can_edit);
            this.flags2 = flag19;
            int flag20 = TLObject.setFlag(flag19, 4, this.close_friend);
            this.flags2 = flag20;
            int flag21 = TLObject.setFlag(flag20, 8, this.stories_hidden);
            this.flags2 = flag21;
            int flag22 = TLObject.setFlag(flag21, 16, this.stories_unavailable);
            this.flags2 = flag22;
            outputSerializedData.writeInt32(flag22);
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
                pqc pqcVar = this.stories_max_id;
                outputSerializedData.writeInt32(pqcVar == null ? 0 : pqcVar.max_id);
            }
            if (TLObject.hasFlag(this.flags2, 128)) {
                outputSerializedData.writeInt32(this.color.color);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                outputSerializedData.writeInt64(this.color.background_emoji_id);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_videoEmpty_layer45 extends Video {
        public static final int constructor = -1056548696;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_videoEncrypted extends TL_video_layer45 {
        public static final int constructor = 1431655763;

        @Override // org.telegram.tgnet.TLRPC.TL_video_layer45, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.caption = inputSerializedData.readString(z);
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_video_layer45, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.caption);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_videoSize_layer115 extends ibd {
        public static final int constructor = 1130084743;

        @Override // ibd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
        }

        @Override // ibd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32(this.size);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_videoSize_layer127 extends ibd {
        public static final int constructor = -399391402;

        @Override // ibd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.video_start_ts = inputSerializedData.readDouble(z);
            }
        }

        @Override // ibd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32(this.size);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeDouble(this.video_start_ts);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_video_layer45 extends Video {
        public static final int constructor = -148338733;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_video_old extends TL_video_layer45 {
        public static final int constructor = 1510253727;

        @Override // org.telegram.tgnet.TLRPC.TL_video_layer45, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.caption = inputSerializedData.readString(z);
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_video_layer45, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.caption);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_video_old2 extends TL_video_layer45 {
        public static final int constructor = 948937617;

        @Override // org.telegram.tgnet.TLRPC.TL_video_layer45, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.caption = inputSerializedData.readString(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_video_layer45, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.caption);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_video_old3 extends TL_video_layer45 {
        public static final int constructor = -291550643;

        @Override // org.telegram.tgnet.TLRPC.TL_video_layer45, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_video_layer45, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_wallPaper_layer94 extends qbd {
        public static final int constructor = -263220756;

        @Override // qbd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.isDefault = TLObject.hasFlag(this.flags, 2);
            this.access_hash = inputSerializedData.readInt64(z);
            this.slug = inputSerializedData.readString(z);
            this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // qbd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            int flag = TLObject.setFlag(this.flags, 1, this.creator);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.isDefault);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.slug);
            this.document.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_webPageAttributeStarGiftAuction_layer219 extends add {
        public static final int constructor = 55150251;

        @Override // add, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.end_date = inputSerializedData.readInt32(z);
            this.center_color = inputSerializedData.readInt32(z);
            this.edge_color = inputSerializedData.readInt32(z);
            this.text_color = inputSerializedData.readInt32(z);
        }

        @Override // add, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.gift.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.end_date);
            outputSerializedData.writeInt32(this.center_color);
            outputSerializedData.writeInt32(this.edge_color);
            outputSerializedData.writeInt32(this.text_color);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_webPageUrlPending extends xcd {
        public static final int constructor = -736472729;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.url = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.url);
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    /* loaded from: classes2.dex */
    public static class TL_webPage_layer107 extends hdd {
        public static final int constructor = -94051982;

        @Override // hdd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.url = inputSerializedData.readString(z);
            this.display_url = inputSerializedData.readString(z);
            this.hash = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.type = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.site_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.embed_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.embed_type = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.embed_width = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.embed_height = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.duration = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                ArrayList deserialize = Vector.deserialize(inputSerializedData, new fce((byte) 19), z);
                fdd fddVar = new fdd();
                fddVar.documents.addAll(deserialize);
                this.attributes.add(fddVar);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.cached_page = nic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // hdd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.url);
            outputSerializedData.writeString(this.display_url);
            outputSerializedData.writeInt32(this.hash);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.type);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.site_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.embed_url);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.embed_type);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.embed_width);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.embed_height);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeInt32(this.duration);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeString(this.author);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                Vector.serialize(outputSerializedData, new ArrayList());
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.cached_page.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static abstract class Video extends TLObject {
        public long access_hash;
        public String caption;
        public int date;
        public int dc_id;
        public int duration;
        public int h;
        public long id;
        public byte[] iv;
        public byte[] key;
        public String mime_type;
        public int size;
        public qnc thumb;
        public long user_id;
        public int w;

        public static Video TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_videoEmpty_layer45;
            switch (i) {
                case TL_videoEmpty_layer45.constructor /* -1056548696 */:
                    tL_videoEmpty_layer45 = new TL_videoEmpty_layer45();
                    break;
                case TL_video_old3.constructor /* -291550643 */:
                    tL_videoEmpty_layer45 = new TL_video_old3();
                    break;
                case TL_video_layer45.constructor /* -148338733 */:
                    tL_videoEmpty_layer45 = new TL_video_layer45();
                    break;
                case TL_video_old2.constructor /* 948937617 */:
                    tL_videoEmpty_layer45 = new TL_video_old2();
                    break;
                case TL_videoEncrypted.constructor /* 1431655763 */:
                    tL_videoEmpty_layer45 = new TL_videoEncrypted();
                    break;
                case TL_video_old.constructor /* 1510253727 */:
                    tL_videoEmpty_layer45 = new TL_video_old();
                    break;
                default:
                    tL_videoEmpty_layer45 = null;
                    break;
            }
            return (Video) TLObject.TLdeserialize((Class<TLObject>) Video.class, tL_videoEmpty_layer45, inputSerializedData, i, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static klb mergeAdminRights(wkb wkbVar) {
        if (wkbVar == null) {
            return null;
        }
        klb klbVar = new klb();
        klbVar.change_info = wkbVar.change_info;
        klbVar.post_messages = wkbVar.post_messages;
        klbVar.edit_messages = wkbVar.edit_messages;
        klbVar.delete_messages = wkbVar.delete_messages;
        klbVar.ban_users = wkbVar.ban_users;
        klbVar.invite_users = wkbVar.invite_users;
        klbVar.pin_messages = wkbVar.pin_messages;
        klbVar.add_admins = wkbVar.add_admins;
        return klbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static mlb mergeBannedRights(xkb xkbVar) {
        if (xkbVar == null) {
            return null;
        }
        mlb mlbVar = new mlb();
        mlbVar.view_messages = xkbVar.view_messages;
        mlbVar.send_messages = xkbVar.send_messages;
        boolean z = xkbVar.send_media;
        mlbVar.send_media = z;
        mlbVar.send_stickers = xkbVar.send_stickers;
        mlbVar.send_gifs = xkbVar.send_gifs;
        mlbVar.send_games = xkbVar.send_games;
        mlbVar.send_inline = xkbVar.send_inline;
        mlbVar.embed_links = xkbVar.embed_links;
        mlbVar.send_polls = z;
        mlbVar.change_info = true;
        mlbVar.invite_users = true;
        mlbVar.pin_messages = true;
        mlbVar.until_date = xkbVar.until_date;
        return mlbVar;
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class TL_messages_sendEncryptedMultiMedia extends TLMethod<cpd> {
        public static final int constructor = -892679478;
        public ArrayList<drb> messages = new ArrayList<>();
        public ArrayList<kzb> files = new ArrayList<>();

        @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
        public String getName() {
            return "messages.sendEncryptedMultiMedia";
        }

        @Override // org.telegram.tgnet.TLMethod
        public cpd deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return cpd.a(inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void freeResources() {
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
        }
    }
}
