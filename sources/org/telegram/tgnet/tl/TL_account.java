package org.telegram.tgnet.tl;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TL_account {

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class BusinessAwayMessageSchedule extends TLObject {
        public static BusinessAwayMessageSchedule TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (BusinessAwayMessageSchedule) TLObject.TLdeserialize(BusinessAwayMessageSchedule.class, i != -1007487743 ? i != -910564679 ? i != -867328308 ? null : new TL_businessAwayMessageScheduleCustom() : new TL_businessAwayMessageScheduleAlways() : new TL_businessAwayMessageScheduleOutsideWorkHours(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static abstract class ChatThemes extends TLObject {
        public static ChatThemes TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (ChatThemes) TLObject.TLdeserialize(ChatThemes.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static ChatThemes fromConstructor(int i) {
            if (i == -1106673293) {
                return new Tl_chatThemes();
            }
            if (i != -535699004) {
                return null;
            }
            return new TL_chatThemesNotModified();
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class EmailVerified extends TLObject {
        public static EmailVerified TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (EmailVerified) TLObject.TLdeserialize(EmailVerified.class, i != -507835039 ? i != 731303195 ? null : new TL_emailVerified() : new TL_emailVerifiedLogin(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class EmojiStatuses extends TLObject {
        public long hash;
        public ArrayList<TLRPC.EmojiStatus> statuses = new ArrayList<>();

        public static EmojiStatuses TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (EmojiStatuses) TLObject.TLdeserialize(EmojiStatuses.class, i != -1866176559 ? i != -796072379 ? null : new TL_emojiStatusesNotModified() : new TL_emojiStatuses(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class InputPasskeyResponse extends TLObject {
        public static InputPasskeyResponse TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (InputPasskeyResponse) TLObject.TLdeserialize(InputPasskeyResponse.class, i != -1021329078 ? i != 1046713180 ? null : new inputPasskeyResponseRegister() : new inputPasskeyResponseLogin(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class Passkey extends TLObject {
        public static final int constructor = -1738457409;
        public int date;
        public int flags;
        public String id;
        public int last_usage_date;
        public String name;
        public long software_emoji_id;

        public static Passkey TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (Passkey) TLObject.TLdeserialize(Passkey.class, i != -1738457409 ? null : new Passkey(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readString(z);
            this.name = inputSerializedData.readString(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.software_emoji_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.last_usage_date = inputSerializedData.readInt32(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeString(this.name);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.software_emoji_id);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.last_usage_date);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class Passkeys extends TLObject {
        public static final int constructor = -119494116;
        public ArrayList<Passkey> passkeys = new ArrayList<>();

        public static Passkeys TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (Passkeys) TLObject.TLdeserialize(Passkeys.class, i != -119494116 ? null : new Passkeys(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.passkeys = Vector.deserialize(inputSerializedData, new n0c((byte) 28), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.passkeys);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class Password extends TLObject {
        public TLRPC.PasswordKdfAlgo current_algo;
        public String email_unconfirmed_pattern;
        public int flags;
        public boolean has_password;
        public boolean has_recovery;
        public boolean has_secure_values;
        public String hint;
        public String login_email_pattern;
        public TLRPC.PasswordKdfAlgo new_algo;
        public TLRPC.SecurePasswordKdfAlgo new_secure_algo;
        public int pending_reset_date;
        public byte[] secure_random;
        public byte[] srp_B;
        public long srp_id;

        public static Password TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (Password) TLObject.TLdeserialize(Password.class, i != -1787080453 ? i != 408623183 ? null : new TL_password_layer144() : new TL_password(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class ReactionNotificationsFrom extends TLObject {
        public static ReactionNotificationsFrom TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (ReactionNotificationsFrom) TLObject.TLdeserialize(ReactionNotificationsFrom.class, i != -1161583078 ? i != 1268654752 ? null : new TL_reactionNotificationsFromAll() : new TL_reactionNotificationsFromContacts(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class RequirementToContact extends TLObject {
        public static RequirementToContact TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (RequirementToContact) TLObject.TLdeserialize(RequirementToContact.class, i != -1258914157 ? i != -444472087 ? i != 84580409 ? null : new requirementToContactEmpty() : new requirementToContactPremium() : new requirementToContactPaidMessages(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class ResetPasswordResult extends TLObject {
        public static ResetPasswordResult TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (ResetPasswordResult) TLObject.TLdeserialize(ResetPasswordResult.class, i != -478701471 ? i != -383330754 ? i != -370148227 ? null : new resetPasswordRequestedWait() : new resetPasswordOk() : new resetPasswordFailedWait(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class SavedMusicIds extends TLObject {
        public ArrayList<Long> ids = new ArrayList<>();

        public static SavedMusicIds TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (SavedMusicIds) TLObject.TLdeserialize(SavedMusicIds.class, i != -1718786506 ? i != 1338514798 ? null : new TL_savedMusicIdsNotModified() : new TL_savedMusicIds(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class SavedRingtone extends TLObject {
        public static SavedRingtone TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (SavedRingtone) TLObject.TLdeserialize(SavedRingtone.class, i != -1222230163 ? i != 523271863 ? null : new TL_savedRingtoneConverted() : new TL_savedRingtone(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class SavedRingtones extends TLObject {
        public static SavedRingtones TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (SavedRingtones) TLObject.TLdeserialize(SavedRingtones.class, i != -1041683259 ? i != -67704655 ? null : new TL_savedRingtonesNotModified() : new TL_savedRingtones(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static abstract class SimBindPrompt extends TLObject {
        public static SimBindPrompt TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (SimBindPrompt) TLObject.TLdeserialize(SimBindPrompt.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static SimBindPrompt fromConstructor(int i) {
            if (i == -583290743) {
                return new simBindPromptWarning();
            }
            if (i == 585150448) {
                return new simBindPromptPermission();
            }
            if (i != 1815256967) {
                return null;
            }
            return new simBindPromptBind();
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static abstract class SimMatchStatus extends TLObject {
        public static SimMatchStatus TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (SimMatchStatus) TLObject.TLdeserialize(SimMatchStatus.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static SimMatchStatus fromConstructor(int i) {
            switch (i) {
                case simMatchStatusSimMissing.constructor /* -2102227530 */:
                    return new simMatchStatusSimMissing();
                case simMatchStatusNoNumberOnSim.constructor /* 49415304 */:
                    return new simMatchStatusNoNumberOnSim();
                case simMatchStatusNoPermission.constructor /* 199010177 */:
                    return new simMatchStatusNoPermission();
                case simMatchStatusUnsupported.constructor /* 924559884 */:
                    return new simMatchStatusUnsupported();
                case simMatchStatusMatched.constructor /* 1386872376 */:
                    return new simMatchStatusMatched();
                case simMatchStatusNumberMismatch.constructor /* 1682022436 */:
                    return new simMatchStatusNumberMismatch();
                default:
                    return null;
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_birthday extends TLObject {
        public static final int constructor = 1821253126;
        public int day;
        public int flags;
        public int month;
        public int year;

        public static TL_birthday TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_birthday) TLObject.TLdeserialize(TL_birthday.class, i != 1821253126 ? null : new TL_birthday(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.day = inputSerializedData.readInt32(z);
            this.month = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.year = inputSerializedData.readInt32(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32(this.day);
            outputSerializedData.writeInt32(this.month);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.year);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessAwayMessage extends TLObject {
        public static final int constructor = -283809188;
        public int flags;
        public boolean offline_only;
        public TL_businessRecipients recipients;
        public BusinessAwayMessageSchedule schedule;
        public int shortcut_id;

        public static TL_businessAwayMessage TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_businessAwayMessage) TLObject.TLdeserialize(TL_businessAwayMessage.class, i != -283809188 ? null : new TL_businessAwayMessage(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.offline_only = TLObject.hasFlag(readInt32, 1);
            this.shortcut_id = inputSerializedData.readInt32(z);
            this.schedule = BusinessAwayMessageSchedule.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.recipients = TL_businessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.offline_only);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32(this.shortcut_id);
            this.schedule.serializeToStream(outputSerializedData);
            this.recipients.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessAwayMessageScheduleAlways extends BusinessAwayMessageSchedule {
        public static final int constructor = -910564679;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessAwayMessageScheduleCustom extends BusinessAwayMessageSchedule {
        public static final int constructor = -867328308;
        public int end_date;
        public int start_date;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.start_date = inputSerializedData.readInt32(z);
            this.end_date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.start_date);
            outputSerializedData.writeInt32(this.end_date);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessAwayMessageScheduleOutsideWorkHours extends BusinessAwayMessageSchedule {
        public static final int constructor = -1007487743;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessBotRecipients extends TLObject {
        public static final int constructor = -1198722189;
        public boolean contacts;
        public boolean exclude_selected;
        public boolean existing_chats;
        public int flags;
        public boolean new_chats;
        public boolean non_contacts;
        public ArrayList<Long> users = new ArrayList<>();
        public ArrayList<Long> exclude_users = new ArrayList<>();

        public static TL_businessBotRecipients TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_businessBotRecipients) TLObject.TLdeserialize(TL_businessBotRecipients.class, i != -1198722189 ? null : new TL_businessBotRecipients(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.existing_chats = TLObject.hasFlag(readInt32, 1);
            this.new_chats = TLObject.hasFlag(this.flags, 2);
            this.contacts = TLObject.hasFlag(this.flags, 4);
            this.non_contacts = TLObject.hasFlag(this.flags, 8);
            this.exclude_selected = TLObject.hasFlag(this.flags, 32);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.users = Vector.deserializeLong(inputSerializedData, z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.exclude_users = Vector.deserializeLong(inputSerializedData, z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.existing_chats);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.new_chats);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.contacts);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.non_contacts);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.exclude_selected);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serializeLong(outputSerializedData, this.users);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                Vector.serializeLong(outputSerializedData, this.exclude_users);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessBotRights extends TLObject {
        public static final int constructor = -1604170505;
        public boolean change_gift_settings;
        public boolean delete_received_messages;
        public boolean delete_sent_messages;
        public boolean edit_bio;
        public boolean edit_name;
        public boolean edit_profile_photo;
        public boolean edit_username;
        public int flags;
        public boolean manage_stories;
        public boolean read_messages;
        public boolean reply;
        public boolean sell_gifts;
        public boolean transfer_and_upgrade_gifts;
        public boolean transfer_stars;
        public boolean view_gifts;

        public static TL_businessBotRights TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_businessBotRights) TLObject.TLdeserialize(TL_businessBotRights.class, i != -1604170505 ? null : new TL_businessBotRights(), inputSerializedData, i, z);
        }

        public static TL_businessBotRights all() {
            TL_businessBotRights tL_businessBotRights = new TL_businessBotRights();
            tL_businessBotRights.reply = true;
            tL_businessBotRights.read_messages = true;
            tL_businessBotRights.delete_sent_messages = true;
            tL_businessBotRights.delete_received_messages = true;
            tL_businessBotRights.edit_name = true;
            tL_businessBotRights.edit_bio = true;
            tL_businessBotRights.edit_profile_photo = true;
            tL_businessBotRights.edit_username = true;
            tL_businessBotRights.view_gifts = true;
            tL_businessBotRights.sell_gifts = true;
            tL_businessBotRights.change_gift_settings = true;
            tL_businessBotRights.transfer_and_upgrade_gifts = true;
            tL_businessBotRights.transfer_stars = true;
            tL_businessBotRights.manage_stories = true;
            return tL_businessBotRights;
        }

        public static TL_businessBotRights clone(TL_businessBotRights tL_businessBotRights) {
            TL_businessBotRights tL_businessBotRights2 = new TL_businessBotRights();
            tL_businessBotRights2.reply = tL_businessBotRights.reply;
            tL_businessBotRights2.read_messages = tL_businessBotRights.read_messages;
            tL_businessBotRights2.delete_sent_messages = tL_businessBotRights.delete_sent_messages;
            tL_businessBotRights2.delete_received_messages = tL_businessBotRights.delete_received_messages;
            tL_businessBotRights2.edit_name = tL_businessBotRights.edit_name;
            tL_businessBotRights2.edit_bio = tL_businessBotRights.edit_bio;
            tL_businessBotRights2.edit_profile_photo = tL_businessBotRights.edit_profile_photo;
            tL_businessBotRights2.edit_username = tL_businessBotRights.edit_username;
            tL_businessBotRights2.view_gifts = tL_businessBotRights.view_gifts;
            tL_businessBotRights2.sell_gifts = tL_businessBotRights.sell_gifts;
            tL_businessBotRights2.change_gift_settings = tL_businessBotRights.change_gift_settings;
            tL_businessBotRights2.transfer_and_upgrade_gifts = tL_businessBotRights.transfer_and_upgrade_gifts;
            tL_businessBotRights2.transfer_stars = tL_businessBotRights.transfer_stars;
            tL_businessBotRights2.manage_stories = tL_businessBotRights.manage_stories;
            return tL_businessBotRights2;
        }

        public static TL_businessBotRights makeDefault() {
            TL_businessBotRights tL_businessBotRights = new TL_businessBotRights();
            tL_businessBotRights.reply = true;
            tL_businessBotRights.read_messages = true;
            tL_businessBotRights.delete_sent_messages = true;
            tL_businessBotRights.delete_received_messages = true;
            tL_businessBotRights.edit_name = false;
            tL_businessBotRights.edit_bio = false;
            tL_businessBotRights.edit_profile_photo = false;
            tL_businessBotRights.edit_username = false;
            tL_businessBotRights.view_gifts = false;
            tL_businessBotRights.sell_gifts = false;
            tL_businessBotRights.change_gift_settings = false;
            tL_businessBotRights.transfer_and_upgrade_gifts = false;
            tL_businessBotRights.transfer_stars = false;
            tL_businessBotRights.manage_stories = false;
            return tL_businessBotRights;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof TL_businessBotRights)) {
                return false;
            }
            TL_businessBotRights tL_businessBotRights = (TL_businessBotRights) obj;
            return this.reply == tL_businessBotRights.reply && this.read_messages == tL_businessBotRights.read_messages && this.delete_sent_messages == tL_businessBotRights.delete_sent_messages && this.delete_received_messages == tL_businessBotRights.delete_received_messages && this.edit_name == tL_businessBotRights.edit_name && this.edit_bio == tL_businessBotRights.edit_bio && this.edit_profile_photo == tL_businessBotRights.edit_profile_photo && this.edit_username == tL_businessBotRights.edit_username && this.view_gifts == tL_businessBotRights.view_gifts && this.sell_gifts == tL_businessBotRights.sell_gifts && this.change_gift_settings == tL_businessBotRights.change_gift_settings && this.transfer_and_upgrade_gifts == tL_businessBotRights.transfer_and_upgrade_gifts && this.transfer_stars == tL_businessBotRights.transfer_stars && this.manage_stories == tL_businessBotRights.manage_stories;
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.reply = TLObject.hasFlag(readInt32, 1);
            this.read_messages = TLObject.hasFlag(this.flags, 2);
            this.delete_sent_messages = TLObject.hasFlag(this.flags, 4);
            this.delete_received_messages = TLObject.hasFlag(this.flags, 8);
            this.edit_name = TLObject.hasFlag(this.flags, 16);
            this.edit_bio = TLObject.hasFlag(this.flags, 32);
            this.edit_profile_photo = TLObject.hasFlag(this.flags, 64);
            this.edit_username = TLObject.hasFlag(this.flags, 128);
            this.view_gifts = TLObject.hasFlag(this.flags, 256);
            this.sell_gifts = TLObject.hasFlag(this.flags, 512);
            this.change_gift_settings = TLObject.hasFlag(this.flags, 1024);
            this.transfer_and_upgrade_gifts = TLObject.hasFlag(this.flags, 2048);
            this.transfer_stars = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.manage_stories = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.reply);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.read_messages);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.delete_sent_messages);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.delete_received_messages);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.edit_name);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.edit_bio);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 64, this.edit_profile_photo);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 128, this.edit_username);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 256, this.view_gifts);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 512, this.sell_gifts);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, 1024, this.change_gift_settings);
            this.flags = flag11;
            int flag12 = TLObject.setFlag(flag11, 2048, this.transfer_and_upgrade_gifts);
            this.flags = flag12;
            int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_12, this.transfer_stars);
            this.flags = flag13;
            int flag14 = TLObject.setFlag(flag13, TLObject.FLAG_13, this.manage_stories);
            this.flags = flag14;
            outputSerializedData.writeInt32(flag14);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessChatLink extends TLObject {
        public static final int constructor = -1263638929;
        public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
        public int flags;
        public String link;
        public String message;
        public String title;
        public int views;

        public static TL_businessChatLink TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_businessChatLink) TLObject.TLdeserialize(TL_businessChatLink.class, -1263638929 != i ? null : new TL_businessChatLink(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.link = inputSerializedData.readString(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.entities = Vector.deserialize(inputSerializedData, new zb7((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.title = inputSerializedData.readString(z);
            }
            this.views = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.link);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.title);
            }
            outputSerializedData.writeInt32(this.views);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessGreetingMessage extends TLObject {
        public static final int constructor = -451302485;
        public int no_activity_days;
        public TL_businessRecipients recipients;
        public int shortcut_id;

        public static TL_businessGreetingMessage TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_businessGreetingMessage) TLObject.TLdeserialize(TL_businessGreetingMessage.class, i != -451302485 ? null : new TL_businessGreetingMessage(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.shortcut_id = inputSerializedData.readInt32(z);
            this.recipients = TL_businessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.no_activity_days = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.shortcut_id);
            this.recipients.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.no_activity_days);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessIntro extends TLObject {
        public static final int constructor = 1510606445;
        public String description;
        public int flags;
        public TLRPC.Document sticker;
        public String title;

        public static TL_businessIntro TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_businessIntro) TLObject.TLdeserialize(TL_businessIntro.class, i != 1510606445 ? null : new TL_businessIntro(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.description = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.description);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.sticker.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessRecipients extends TLObject {
        public static final int constructor = 554733559;
        public boolean contacts;
        public boolean exclude_selected;
        public boolean existing_chats;
        public int flags;
        public boolean new_chats;
        public boolean non_contacts;
        public ArrayList<Long> users = new ArrayList<>();

        public static TL_businessRecipients TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_businessRecipients) TLObject.TLdeserialize(TL_businessRecipients.class, i != 554733559 ? null : new TL_businessRecipients(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.existing_chats = TLObject.hasFlag(readInt32, 1);
            this.new_chats = TLObject.hasFlag(this.flags, 2);
            this.contacts = TLObject.hasFlag(this.flags, 4);
            this.non_contacts = TLObject.hasFlag(this.flags, 8);
            this.exclude_selected = TLObject.hasFlag(this.flags, 32);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.users = Vector.deserializeLong(inputSerializedData, z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.existing_chats);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.new_chats);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.contacts);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.non_contacts);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.exclude_selected);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serializeLong(outputSerializedData, this.users);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessWeeklyOpen extends TLObject {
        public static final int constructor = 302717625;
        public int end_minute;
        public int start_minute;

        public static TL_businessWeeklyOpen TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_businessWeeklyOpen) TLObject.TLdeserialize(TL_businessWeeklyOpen.class, i != 302717625 ? null : new TL_businessWeeklyOpen(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.start_minute = inputSerializedData.readInt32(z);
            this.end_minute = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.start_minute);
            outputSerializedData.writeInt32(this.end_minute);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_businessWorkHours extends TLObject {
        public static final int constructor = -1936543592;
        public int flags;
        public boolean open_now;
        public String timezone_id;
        public ArrayList<TL_businessWeeklyOpen> weekly_open = new ArrayList<>();

        public static TL_businessWorkHours TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_businessWorkHours) TLObject.TLdeserialize(TL_businessWorkHours.class, i != -1936543592 ? null : new TL_businessWorkHours(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.open_now = TLObject.hasFlag(readInt32, 1);
            this.timezone_id = inputSerializedData.readString(z);
            this.weekly_open = Vector.deserialize(inputSerializedData, new n0c((byte) 29), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.open_now);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.timezone_id);
            Vector.serialize(outputSerializedData, this.weekly_open);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_connectedBot extends TLObject {
        public static final int constructor = 54448129;
        public long bot_id;
        public int date;
        public String device;
        public int flags;
        public String location;
        public TL_businessBotRecipients recipients;
        public TL_businessBotRights rights;

        public static TL_connectedBot TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_connectedBot) TLObject.TLdeserialize(TL_connectedBot.class, i != 54448129 ? null : new TL_connectedBot(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.bot_id = inputSerializedData.readInt64(z);
            this.recipients = TL_businessBotRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.rights = TL_businessBotRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.device = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.location = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.bot_id);
            this.recipients.serializeToStream(outputSerializedData);
            this.rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.device);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.date);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.location);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_contactBirthday extends TLObject {
        public static final int constructor = 496600883;
        public TL_birthday birthday;
        public long contact_id;

        public static TL_contactBirthday TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_contactBirthday) TLObject.TLdeserialize(TL_contactBirthday.class, i != 496600883 ? null : new TL_contactBirthday(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.contact_id = inputSerializedData.readInt64(z);
            this.birthday = TL_birthday.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.contact_id);
            this.birthday.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_emailVerified extends EmailVerified {
        public static final int constructor = 731303195;
        public String email;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.email = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.email);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_emailVerifiedLogin extends EmailVerified {
        public static final int constructor = -507835039;
        public String email;
        public TLRPC.auth_SentCode sent_code;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.email = inputSerializedData.readString(z);
            this.sent_code = TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.email);
            this.sent_code.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_emojiStatuses extends EmojiStatuses {
        public static final int constructor = -1866176559;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.statuses = Vector.deserialize(inputSerializedData, new q0c((byte) 0), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.statuses);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_emojiStatusesNotModified extends EmojiStatuses {
        public static final int constructor = -796072379;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_inputBusinessAwayMessage extends TLObject {
        public static final int constructor = -2094959136;
        public int flags;
        public boolean offline_only;
        public TL_inputBusinessRecipients recipients;
        public BusinessAwayMessageSchedule schedule;
        public int shortcut_id;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.offline_only = TLObject.hasFlag(readInt32, 1);
            this.shortcut_id = inputSerializedData.readInt32(z);
            this.schedule = BusinessAwayMessageSchedule.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.recipients = TL_inputBusinessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            boolean z = this.offline_only;
            int i = this.flags;
            int i2 = z ? i | 1 : i & 1;
            this.flags = i2;
            outputSerializedData.writeInt32(i2);
            outputSerializedData.writeInt32(this.shortcut_id);
            this.schedule.serializeToStream(outputSerializedData);
            this.recipients.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_inputBusinessBotRecipients extends TLObject {
        public static final int constructor = -991587810;
        public boolean contacts;
        public boolean exclude_selected;
        public boolean existing_chats;
        public int flags;
        public boolean new_chats;
        public boolean non_contacts;
        public ArrayList<TLRPC.InputUser> users = new ArrayList<>();
        public ArrayList<TLRPC.InputUser> exclude_users = new ArrayList<>();

        public static TL_inputBusinessBotRecipients TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_inputBusinessBotRecipients) TLObject.TLdeserialize(TL_inputBusinessBotRecipients.class, i != -991587810 ? null : new TL_inputBusinessBotRecipients(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.existing_chats = TLObject.hasFlag(readInt32, 1);
            this.new_chats = TLObject.hasFlag(this.flags, 2);
            this.contacts = TLObject.hasFlag(this.flags, 4);
            this.non_contacts = TLObject.hasFlag(this.flags, 8);
            this.exclude_selected = TLObject.hasFlag(this.flags, 32);
            byte b = 27;
            if (TLObject.hasFlag(this.flags, 16)) {
                this.users = Vector.deserialize(inputSerializedData, new j0c(b), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.exclude_users = Vector.deserialize(inputSerializedData, new j0c(b), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.existing_chats);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.new_chats);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.contacts);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.non_contacts);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.exclude_selected);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.users);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                Vector.serialize(outputSerializedData, this.exclude_users);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_inputBusinessChatLink extends TLObject {
        public static final int constructor = 292003751;
        public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
        public int flags;
        public String message;
        public String title;

        public static TL_inputBusinessChatLink TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_inputBusinessChatLink) TLObject.TLdeserialize(TL_inputBusinessChatLink.class, 292003751 != i ? null : new TL_inputBusinessChatLink(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.entities = Vector.deserialize(inputSerializedData, new zb7((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.title = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.title);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_inputBusinessGreetingMessage extends TLObject {
        public static final int constructor = 26528571;
        public int no_activity_days;
        public TL_inputBusinessRecipients recipients;
        public int shortcut_id;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.shortcut_id = inputSerializedData.readInt32(z);
            this.recipients = TL_inputBusinessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.no_activity_days = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.shortcut_id);
            this.recipients.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.no_activity_days);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_inputBusinessIntro extends TLObject {
        public static final int constructor = 163867085;
        public String description;
        public int flags;
        public TLRPC.InputDocument sticker;
        public String title;

        public static TL_inputBusinessIntro TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_inputBusinessIntro) TLObject.TLdeserialize(TL_inputBusinessIntro.class, i != 163867085 ? null : new TL_inputBusinessIntro(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.description = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.sticker = TLRPC.InputDocument.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.description);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.sticker.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_inputBusinessRecipients extends TLObject {
        public static final int constructor = 1871393450;
        public boolean contacts;
        public boolean exclude_selected;
        public boolean existing_chats;
        public int flags;
        public boolean new_chats;
        public boolean non_contacts;
        public ArrayList<TLRPC.InputUser> users = new ArrayList<>();

        public static TL_inputBusinessRecipients TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_inputBusinessRecipients) TLObject.TLdeserialize(TL_inputBusinessRecipients.class, i != 1871393450 ? null : new TL_inputBusinessRecipients(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.existing_chats = TLObject.hasFlag(readInt32, 1);
            this.new_chats = TLObject.hasFlag(this.flags, 2);
            this.contacts = TLObject.hasFlag(this.flags, 4);
            this.non_contacts = TLObject.hasFlag(this.flags, 8);
            this.exclude_selected = TLObject.hasFlag(this.flags, 32);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.users = Vector.deserialize(inputSerializedData, new j0c((byte) 27), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.existing_chats);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.new_chats);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.contacts);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.non_contacts);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.exclude_selected);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.users);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_password extends Password {
        public static final int constructor = -1787080453;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_recovery = TLObject.hasFlag(readInt32, 1);
            this.has_secure_values = TLObject.hasFlag(this.flags, 2);
            this.has_password = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.current_algo = TLRPC.PasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.srp_B = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.srp_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.hint = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.email_unconfirmed_pattern = inputSerializedData.readString(z);
            }
            this.new_algo = TLRPC.PasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.new_secure_algo = TLRPC.SecurePasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.secure_random = inputSerializedData.readByteArray(z);
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pending_reset_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.login_email_pattern = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.has_recovery);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.has_secure_values);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.has_password);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.current_algo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeByteArray(this.srp_B);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.srp_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.hint);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.email_unconfirmed_pattern);
            }
            this.new_algo.serializeToStream(outputSerializedData);
            this.new_secure_algo.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.secure_random);
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pending_reset_date);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.login_email_pattern);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_password_layer144 extends Password {
        public static final int constructor = 408623183;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_recovery = TLObject.hasFlag(readInt32, 1);
            this.has_secure_values = TLObject.hasFlag(this.flags, 2);
            this.has_password = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.current_algo = TLRPC.PasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.srp_B = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.srp_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.hint = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.email_unconfirmed_pattern = inputSerializedData.readString(z);
            }
            this.new_algo = TLRPC.PasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.new_secure_algo = TLRPC.SecurePasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.secure_random = inputSerializedData.readByteArray(z);
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pending_reset_date = inputSerializedData.readInt32(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.has_recovery);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.has_secure_values);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.has_password);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.current_algo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeByteArray(this.srp_B);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.srp_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.hint);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.email_unconfirmed_pattern);
            }
            this.new_algo.serializeToStream(outputSerializedData);
            this.new_secure_algo.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.secure_random);
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pending_reset_date);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class TL_reactionsNotifySettings extends TLObject {
        public static final int constructor = 1910827608;
        public int flags;
        public ReactionNotificationsFrom messages_notify_from;
        public ReactionNotificationsFrom poll_votes_notify_from;
        public boolean show_previews;
        public TLRPC.NotificationSound sound;
        public ReactionNotificationsFrom stories_notify_from;

        public static TL_reactionsNotifySettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_reactionsNotifySettings) TLObject.TLdeserialize(TL_reactionsNotifySettings.class, 1910827608 != i ? null : new TL_reactionsNotifySettings(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.messages_notify_from = ReactionNotificationsFrom.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.stories_notify_from = ReactionNotificationsFrom.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.poll_votes_notify_from = ReactionNotificationsFrom.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.sound = TLRPC.NotificationSound.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.show_previews = inputSerializedData.readBool(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.messages_notify_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.stories_notify_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.poll_votes_notify_from.serializeToStream(outputSerializedData);
            }
            this.sound.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.show_previews);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_savedMusicIds extends SavedMusicIds {
        public static final int constructor = -1718786506;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.ids = Vector.deserializeLong(inputSerializedData, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serializeLong(outputSerializedData, this.ids);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_savedMusicIdsNotModified extends SavedMusicIds {
        public static final int constructor = 1338514798;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_savedRingtone extends SavedRingtone {
        public static final int constructor = -1222230163;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_savedRingtoneConverted extends SavedRingtone {
        public static final int constructor = 523271863;
        public TLRPC.Document document;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.document.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_savedRingtones extends SavedRingtones {
        public static final int constructor = -1041683259;
        public long hash;
        public ArrayList<TLRPC.Document> ringtones = new ArrayList<>();

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.ringtones = Vector.deserialize(inputSerializedData, new j0c((byte) 21), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.ringtones);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_savedRingtonesNotModified extends SavedRingtones {
        public static final int constructor = -67704655;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_themes extends Themes {
        public static final int constructor = -1707242387;
        public long hash;
        public ArrayList<TLRPC.TL_theme> themes = new ArrayList<>();

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.themes = Vector.deserialize(inputSerializedData, new q0c((byte) 1), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.themes);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_themesNotModified extends Themes {
        public static final int constructor = -199313886;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_wallPapers extends WallPapers {
        public static final int constructor = -842824308;
        public long hash;
        public ArrayList<TLRPC.WallPaper> wallpapers = new ArrayList<>();

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.wallpapers = Vector.deserialize(inputSerializedData, new q0c((byte) 2), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.wallpapers);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_wallPapersNotModified extends WallPapers {
        public static final int constructor = 471437699;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_webBrowserSettings extends WebBrowserSettings {
        public static final int constructor = 2045480115;
        public boolean display_close_button;
        public int flags;
        public long hash;
        public boolean open_external_browser;
        public ArrayList<WebDomainException> external_exceptions = new ArrayList<>();
        public ArrayList<WebDomainException> inapp_exceptions = new ArrayList<>();

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.open_external_browser = TLObject.hasFlag(readInt32, 1);
            this.display_close_button = TLObject.hasFlag(this.flags, 2);
            byte b = 3;
            this.external_exceptions = Vector.deserialize(inputSerializedData, new q0c(b), z);
            this.inapp_exceptions = Vector.deserialize(inputSerializedData, new q0c(b), z);
            this.hash = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.open_external_browser);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.display_close_button);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            Vector.serialize(outputSerializedData, this.external_exceptions);
            Vector.serialize(outputSerializedData, this.inapp_exceptions);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class Themes extends TLObject {
        public static Themes TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (Themes) TLObject.TLdeserialize(Themes.class, i != -1707242387 ? i != -199313886 ? null : new TL_themesNotModified() : new TL_themes(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class Tl_chatThemes extends ChatThemes {
        public static final int constructor = -1106673293;
        public ArrayList<TLRPC.Chat> chats;
        public int flags;
        public long hash;
        public String next_offset;
        public ArrayList<TLRPC.ChatTheme> themes;
        public ArrayList<TLRPC.User> users;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.hash = inputSerializedData.readInt64(z);
            this.themes = Vector.deserialize(inputSerializedData, new q0c((byte) 4), z);
            this.chats = Vector.deserialize(inputSerializedData, new b0c((byte) 28), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.next_offset = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.themes);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.next_offset);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class WallPapers extends TLObject {
        public static WallPapers TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (WallPapers) TLObject.TLdeserialize(WallPapers.class, i != -842824308 ? i != 471437699 ? null : new TL_wallPapersNotModified() : new TL_wallPapers(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static abstract class WebBrowserSettings extends TLObject {
        public static WebBrowserSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (WebBrowserSettings) TLObject.TLdeserialize(WebBrowserSettings.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static WebBrowserSettings fromConstructor(int i) {
            if (i == -1021538482) {
                return new TL_webBrowserSettingsNotModified();
            }
            if (i != 2045480115) {
                return null;
            }
            return new TL_webBrowserSettings();
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class WebDomainException extends TLObject {
        public static final int constructor = -1824741993;
        public String domain;
        public long favicon;
        public int flags;
        public String title;
        public String url;

        public static WebDomainException TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (WebDomainException) TLObject.TLdeserialize(WebDomainException.class, i != -1824741993 ? null : new WebDomainException(), inputSerializedData, i, z);
        }

        public static boolean equalsByDomain(WebDomainException webDomainException, WebDomainException webDomainException2) {
            if (webDomainException == webDomainException2) {
                return true;
            }
            if (webDomainException == null || webDomainException2 == null) {
                return false;
            }
            return TextUtils.equals(webDomainException.domain.toLowerCase(), webDomainException2.domain.toLowerCase());
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.domain = inputSerializedData.readString(z);
            this.url = inputSerializedData.readString(z);
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.favicon = inputSerializedData.readInt64(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.domain);
            outputSerializedData.writeString(this.url);
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.favicon);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class authorizationForm extends TLObject {
        public static final int constructor = -1389486888;
        public int flags;
        public String privacy_policy_url;
        public ArrayList<TLRPC.SecureRequiredType> required_types = new ArrayList<>();
        public ArrayList<TLRPC.TL_secureValue> values = new ArrayList<>();
        public ArrayList<TLRPC.SecureValueError> errors = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static authorizationForm TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (authorizationForm) TLObject.TLdeserialize(authorizationForm.class, -1389486888 != i ? null : new authorizationForm(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.required_types = Vector.deserialize(inputSerializedData, new n0c((byte) 18), z);
            this.values = Vector.deserialize(inputSerializedData, new q0c((byte) 5), z);
            this.errors = Vector.deserialize(inputSerializedData, new q0c((byte) 6), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.privacy_policy_url = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            Vector.serialize(outputSerializedData, this.required_types);
            Vector.serialize(outputSerializedData, this.values);
            Vector.serialize(outputSerializedData, this.errors);
            Vector.serialize(outputSerializedData, this.users);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.privacy_policy_url);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class authorizations extends TLObject {
        public static final int constructor = 1275039392;
        public int authorization_ttl_days;
        public ArrayList<TLRPC.TL_authorization> authorizations = new ArrayList<>();

        public static authorizations TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (authorizations) TLObject.TLdeserialize(authorizations.class, 1275039392 != i ? null : new authorizations(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.authorization_ttl_days = inputSerializedData.readInt32(z);
            this.authorizations = Vector.deserialize(inputSerializedData, new q0c((byte) 7), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.authorization_ttl_days);
            Vector.serialize(outputSerializedData, this.authorizations);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class autoDownloadSettings extends TLObject {
        public static final int constructor = 1674235686;
        public TLRPC.TL_autoDownloadSettings high;
        public TLRPC.TL_autoDownloadSettings low;
        public TLRPC.TL_autoDownloadSettings medium;

        public static autoDownloadSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (autoDownloadSettings) TLObject.TLdeserialize(autoDownloadSettings.class, 1674235686 != i ? null : new autoDownloadSettings(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.low = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.medium = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.high = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.low.serializeToStream(outputSerializedData);
            this.medium.serializeToStream(outputSerializedData);
            this.high.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class businessChatLinks extends TLObject {
        public static final int constructor = -331111727;
        public ArrayList<TL_businessChatLink> links = new ArrayList<>();
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static businessChatLinks TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (businessChatLinks) TLObject.TLdeserialize(businessChatLinks.class, -331111727 != i ? null : new businessChatLinks(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.links = Vector.deserialize(inputSerializedData, new q0c((byte) 8), z);
            this.chats = Vector.deserialize(inputSerializedData, new b0c((byte) 28), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.links);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class connectedBots extends TLObject {
        public static final int constructor = 400029819;
        public ArrayList<TL_connectedBot> connected_bots = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static connectedBots TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (connectedBots) TLObject.TLdeserialize(connectedBots.class, i != 400029819 ? null : new connectedBots(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.connected_bots = Vector.deserialize(inputSerializedData, new q0c((byte) 9), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.connected_bots);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class contactBirthdays extends TLObject {
        public static final int constructor = 290452237;
        public ArrayList<TL_contactBirthday> contacts = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static contactBirthdays TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (contactBirthdays) TLObject.TLdeserialize(contactBirthdays.class, i != 290452237 ? null : new contactBirthdays(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.contacts = Vector.deserialize(inputSerializedData, new q0c((byte) 10), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.contacts);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class contentSettings extends TLObject {
        public static final int constructor = 1474462241;
        public int flags;
        public boolean sensitive_can_change;
        public boolean sensitive_enabled;

        public static contentSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (contentSettings) TLObject.TLdeserialize(contentSettings.class, 1474462241 != i ? null : new contentSettings(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.sensitive_enabled = TLObject.hasFlag(readInt32, 1);
            this.sensitive_can_change = TLObject.hasFlag(this.flags, 2);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.sensitive_enabled);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sensitive_can_change);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class inputPasskeyCredentialPublicKey extends TLObject {
        public static final int constructor = 1009235855;
        public String id;
        public String raw_id;
        public InputPasskeyResponse response;

        public static inputPasskeyCredentialPublicKey TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (inputPasskeyCredentialPublicKey) TLObject.TLdeserialize(inputPasskeyCredentialPublicKey.class, i != 1009235855 ? null : new inputPasskeyCredentialPublicKey(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readString(z);
            this.raw_id = inputSerializedData.readString(z);
            this.response = InputPasskeyResponse.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeString(this.raw_id);
            this.response.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class inputPasskeyResponseLogin extends InputPasskeyResponse {
        public static final int constructor = -1021329078;
        public byte[] authenticator_data;
        public TLRPC.TL_dataJSON client_data;
        public byte[] signature;
        public String user_handle;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.client_data = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.authenticator_data = inputSerializedData.readByteArray(z);
            this.signature = inputSerializedData.readByteArray(z);
            this.user_handle = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.client_data.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.authenticator_data);
            outputSerializedData.writeByteArray(this.signature);
            outputSerializedData.writeString(this.user_handle);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class inputPasskeyResponseRegister extends InputPasskeyResponse {
        public static final int constructor = 1046713180;
        public byte[] attestation_object;
        public TLRPC.TL_dataJSON client_data;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.client_data = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.attestation_object = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.client_data.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.attestation_object);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class inputSimBindDiagnosticEvent extends TLObject {
        public static final int constructor = -900221194;
        public int active_subscription_count;
        public int background_seconds;
        public int cached_state_age_seconds;
        public int check_duration_ms;
        public int client_date;
        public String code_entry;
        public String correlation_id;
        public String event_id;
        public int flags;
        public String last_server_outcome;
        public int local_bound_subscription_id;
        public String network;
        public String reason;
        public String retriever_error;
        public String retriever_result;
        public inputSimInfo sim;
        public boolean sim_changed;
        public boolean sim_present;
        public ArrayList<inputSimBindDiagnosticSubscription> subscriptions;
        public String trigger;
        public String ui_event;

        public static inputSimBindDiagnosticEvent TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (inputSimBindDiagnosticEvent) TLObject.TLdeserialize(inputSimBindDiagnosticEvent.class, -900221194 != i ? null : new inputSimBindDiagnosticEvent(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.sim_present = TLObject.hasFlag(readInt32, 2048);
            this.sim_changed = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.event_id = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.correlation_id = inputSerializedData.readString(z);
            }
            this.trigger = inputSerializedData.readString(z);
            this.network = inputSerializedData.readString(z);
            this.client_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.subscriptions = Vector.deserialize(inputSerializedData, new q0c((byte) 11), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.active_subscription_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.background_seconds = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.check_duration_ms = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.reason = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.ui_event = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.local_bound_subscription_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.code_entry = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.retriever_result = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.retriever_error = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.cached_state_age_seconds = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.last_server_outcome = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.sim = inputSimInfo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2048, this.sim_present);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, TLObject.FLAG_12, this.sim_changed);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, TLObject.FLAG_14, this.correlation_id != null);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1, this.subscriptions != null);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.reason != null);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.ui_event != null);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 128, this.code_entry != null);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 256, this.retriever_result != null);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 32768, this.retriever_error != null);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 1024, this.last_server_outcome != null);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_13, this.sim != null);
            this.flags = flag11;
            outputSerializedData.writeInt32(flag11);
            outputSerializedData.writeString(this.event_id);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                outputSerializedData.writeString(this.correlation_id);
            }
            outputSerializedData.writeString(this.trigger);
            outputSerializedData.writeString(this.network);
            outputSerializedData.writeInt32(this.client_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.subscriptions);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.active_subscription_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.background_seconds);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.check_duration_ms);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.reason);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.ui_event);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.local_bound_subscription_id);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeString(this.code_entry);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeString(this.retriever_result);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeString(this.retriever_error);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.cached_state_age_seconds);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeString(this.last_server_outcome);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.sim.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class inputSimBindDiagnosticSubscription extends TLObject {
        public static final int constructor = 619505180;
        public int flags;
        public String home_mcc_mnc;
        public int sim_state;
        public int slot_index;
        public int subscription_id;

        public static inputSimBindDiagnosticSubscription TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (inputSimBindDiagnosticSubscription) TLObject.TLdeserialize(inputSimBindDiagnosticSubscription.class, 619505180 != i ? null : new inputSimBindDiagnosticSubscription(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.subscription_id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.slot_index = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.sim_state = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.home_mcc_mnc = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 4, this.home_mcc_mnc != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32(this.subscription_id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.slot_index);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.sim_state);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.home_mcc_mnc);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class inputSimEnvironment extends TLObject {
        public static final int constructor = 1799126836;
        public boolean airplane;
        public boolean cellular;
        public int flags;
        public String network_mcc_mnc;
        public boolean roaming;
        public boolean vpn;
        public boolean wifi;

        public static inputSimEnvironment TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (inputSimEnvironment) TLObject.TLdeserialize(inputSimEnvironment.class, 1799126836 != i ? null : new inputSimEnvironment(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.wifi = TLObject.hasFlag(readInt32, 1);
            this.cellular = TLObject.hasFlag(this.flags, 2);
            this.vpn = TLObject.hasFlag(this.flags, 4);
            this.roaming = TLObject.hasFlag(this.flags, 8);
            this.airplane = TLObject.hasFlag(this.flags, 16);
            if (TLObject.hasFlag(this.flags, 32)) {
                this.network_mcc_mnc = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.wifi);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.cellular);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.vpn);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.roaming);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.airplane);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.network_mcc_mnc != null);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.network_mcc_mnc);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class inputSimInfo extends TLObject {
        public static final int constructor = -1435250689;
        public boolean ambiguous;
        public String carrier;
        public int flags;
        public String ios_token;
        public int subscription_id;

        public static inputSimInfo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (inputSimInfo) TLObject.TLdeserialize(inputSimInfo.class, -1435250689 != i ? null : new inputSimInfo(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.ambiguous = TLObject.hasFlag(readInt32, 2);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.subscription_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.carrier = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.ios_token = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.ambiguous);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.carrier != null);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.ios_token != null);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.subscription_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.carrier);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.ios_token);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class inputSimSlot extends TLObject {
        public static final int constructor = 2062611199;
        public String carrier;
        public boolean data_default;
        public boolean embedded;
        public int flags;
        public String home_mcc_mnc;
        public boolean number_matches;
        public boolean number_readable;
        public int sim_state;
        public int slot_index;
        public int subscription_id;

        public static inputSimSlot TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (inputSimSlot) TLObject.TLdeserialize(inputSimSlot.class, 2062611199 != i ? null : new inputSimSlot(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.embedded = TLObject.hasFlag(readInt32, 2);
            this.number_readable = TLObject.hasFlag(this.flags, 16);
            this.number_matches = TLObject.hasFlag(this.flags, 32);
            this.data_default = TLObject.hasFlag(this.flags, 64);
            this.slot_index = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 128)) {
                this.sim_state = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.subscription_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.home_mcc_mnc = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.carrier = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.embedded);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.number_readable);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.number_matches);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 64, this.data_default);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 4, this.home_mcc_mnc != null);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 8, this.carrier != null);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            outputSerializedData.writeInt32(this.slot_index);
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeInt32(this.sim_state);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.subscription_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.home_mcc_mnc);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.carrier);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class inputSimStatus extends TLObject {
        public static final int constructor = -1093926184;
        public int active_subscription_count;
        public boolean ambiguous;
        public int check_date;
        public inputSimEnvironment env;
        public int flags;
        public boolean fresh;
        public String ios_auth_status;
        public String ios_hint;
        public int matched_subscription_id;
        public boolean permission_prompted;
        public long seq;
        public ArrayList<inputSimSlot> slots;
        public SimMatchStatus status;
        public String trigger;

        public static inputSimStatus TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (inputSimStatus) TLObject.TLdeserialize(inputSimStatus.class, -1093926184 != i ? null : new inputSimStatus(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.fresh = TLObject.hasFlag(readInt32, 1);
            this.ambiguous = TLObject.hasFlag(this.flags, 4);
            this.permission_prompted = TLObject.hasFlag(this.flags, 256);
            this.status = SimMatchStatus.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.trigger = inputSerializedData.readString(z);
            this.seq = inputSerializedData.readInt64(z);
            this.check_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.matched_subscription_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.slots = Vector.deserialize(inputSerializedData, new q0c((byte) 12), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.active_subscription_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.env = inputSimEnvironment.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.ios_auth_status = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.ios_hint = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.fresh);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.ambiguous);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.permission_prompted);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.slots != null);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.env != null);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 64, this.ios_auth_status != null);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 128, this.ios_hint != null);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            this.status.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.trigger);
            outputSerializedData.writeInt64(this.seq);
            outputSerializedData.writeInt32(this.check_date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.matched_subscription_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.slots);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.active_subscription_count);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.env.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.ios_auth_status);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeString(this.ios_hint);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class paidMessagesRevenue extends TLObject {
        public static final int constructor = 504403720;
        public long stars_amount;

        public static paidMessagesRevenue TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (paidMessagesRevenue) TLObject.TLdeserialize(paidMessagesRevenue.class, i != 504403720 ? null : new paidMessagesRevenue(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.stars_amount = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.stars_amount);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class passkeyLoginOptions extends TLObject {
        public static final int constructor = -503089271;
        public TLRPC.TL_dataJSON options;

        public static passkeyLoginOptions TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (passkeyLoginOptions) TLObject.TLdeserialize(passkeyLoginOptions.class, i != -503089271 ? null : new passkeyLoginOptions(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.options = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.options.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class passkeyRegistrationOptions extends TLObject {
        public static final int constructor = -513057567;
        public TLRPC.TL_dataJSON options;

        public static passkeyRegistrationOptions TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (passkeyRegistrationOptions) TLObject.TLdeserialize(passkeyRegistrationOptions.class, i != -513057567 ? null : new passkeyRegistrationOptions(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.options = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.options.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class passwordInputSettings extends TLObject {
        public static final int constructor = -1036572727;
        public String email;
        public int flags;
        public String hint;
        public TLRPC.PasswordKdfAlgo new_algo;
        public byte[] new_password_hash;
        public TLRPC.TL_secureSecretSettings new_secure_settings;

        public static passwordInputSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (passwordInputSettings) TLObject.TLdeserialize(passwordInputSettings.class, -1036572727 != i ? null : new passwordInputSettings(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.new_algo = TLRPC.PasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.new_password_hash = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.hint = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.email = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.new_secure_settings = TLRPC.TL_secureSecretSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.new_algo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeByteArray(this.new_password_hash);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.hint);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.email);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.new_secure_settings.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class passwordSettings extends TLObject {
        public static final int constructor = -1705233435;
        public String email;
        public int flags;
        public TLRPC.TL_secureSecretSettings secure_settings;

        public static passwordSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (passwordSettings) TLObject.TLdeserialize(passwordSettings.class, -1705233435 != i ? null : new passwordSettings(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.email = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.secure_settings = TLRPC.TL_secureSecretSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.email);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.secure_settings.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class privacyRules extends TLObject {
        public static final int constructor = 1352683077;
        public ArrayList<TLRPC.PrivacyRule> rules = new ArrayList<>();
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static privacyRules TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (privacyRules) TLObject.TLdeserialize(privacyRules.class, 1352683077 != i ? null : new privacyRules(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.rules = Vector.deserialize(inputSerializedData, new q0c((byte) 13), z);
            this.chats = Vector.deserialize(inputSerializedData, new b0c((byte) 28), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.rules);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class requirementToContactEmpty extends RequirementToContact {
        public static final int constructor = 84580409;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class requirementToContactPaidMessages extends RequirementToContact {
        public static final int constructor = -1258914157;
        public long stars_amount;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.stars_amount = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.stars_amount);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class requirementToContactPremium extends RequirementToContact {
        public static final int constructor = -444472087;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class resetPasswordFailedWait extends ResetPasswordResult {
        public static final int constructor = -478701471;
        public int retry_date;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.retry_date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.retry_date);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class resetPasswordOk extends ResetPasswordResult {
        public static final int constructor = -383330754;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class resetPasswordRequestedWait extends ResetPasswordResult {
        public static final int constructor = -370148227;
        public int until_date;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.until_date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.until_date);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class resolvedBusinessChatLinks extends TLObject {
        public static final int constructor = -1708937439;
        public int flags;
        public String message;
        public TLRPC.Peer peer;
        public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static resolvedBusinessChatLinks TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (resolvedBusinessChatLinks) TLObject.TLdeserialize(resolvedBusinessChatLinks.class, -1708937439 != i ? null : new resolvedBusinessChatLinks(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.message = inputSerializedData.readString(z);
            byte b = 28;
            if (TLObject.hasFlag(this.flags, 1)) {
                this.entities = Vector.deserialize(inputSerializedData, new zb7(b), z);
            }
            this.chats = Vector.deserialize(inputSerializedData, new b0c(b), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class sentEmailCode extends TLObject {
        public static final int constructor = -2128640689;
        public String email_pattern;
        public int length;

        public static sentEmailCode TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (sentEmailCode) TLObject.TLdeserialize(sentEmailCode.class, -2128640689 != i ? null : new sentEmailCode(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.email_pattern = inputSerializedData.readString(z);
            this.length = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.email_pattern);
            outputSerializedData.writeInt32(this.length);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class simBindChallenge extends TLObject {
        public static final int constructor = 2047481077;
        public int expires;
        public ArrayList<String> numbers = new ArrayList<>();
        public String token;

        public static simBindChallenge TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (simBindChallenge) TLObject.TLdeserialize(simBindChallenge.class, 2047481077 != i ? null : new simBindChallenge(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.token = inputSerializedData.readString(z);
            this.expires = inputSerializedData.readInt32(z);
            this.numbers = Vector.deserializeString(inputSerializedData, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.token);
            outputSerializedData.writeInt32(this.expires);
            Vector.serializeString(outputSerializedData, this.numbers);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class simBindNonce extends TLObject {
        public static final int constructor = -531519848;
        public int expires;
        public String nonce;

        public static simBindNonce TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (simBindNonce) TLObject.TLdeserialize(simBindNonce.class, -531519848 != i ? null : new simBindNonce(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.nonce = inputSerializedData.readString(z);
            this.expires = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.nonce);
            outputSerializedData.writeInt32(this.expires);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class simBindPromptBind extends SimBindPrompt {
        public static final int constructor = 1815256967;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class simBindPromptPermission extends SimBindPrompt {
        public static final int constructor = 585150448;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class simBindPromptWarning extends SimBindPrompt {
        public static final int constructor = -583290743;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class simBindState extends TLObject {
        public static final int constructor = 102119109;
        public boolean bound;
        public int flags;
        public long last_seq;
        public boolean limited;
        public int next_check;
        public boolean primary;
        public SimBindPrompt prompt;
        public boolean required;
        public boolean restricted;
        public int until_date;
        public boolean weak;

        public static simBindState TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (simBindState) TLObject.TLdeserialize(simBindState.class, 102119109 != i ? null : new simBindState(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.bound = TLObject.hasFlag(readInt32, 1);
            this.primary = TLObject.hasFlag(this.flags, 2);
            this.weak = TLObject.hasFlag(this.flags, 4);
            this.required = TLObject.hasFlag(this.flags, 16);
            this.restricted = TLObject.hasFlag(this.flags, 32);
            this.limited = TLObject.hasFlag(this.flags, 64);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.until_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.prompt = SimBindPrompt.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.next_check = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.last_seq = inputSerializedData.readInt64(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.bound);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.primary);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.weak);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.required);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.restricted);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 64, this.limited);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 128, this.prompt != null);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.until_date);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.prompt.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.next_check);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt64(this.last_seq);
            }
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class simMatchStatusMatched extends SimMatchStatus {
        public static final int constructor = 1386872376;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class simMatchStatusNoNumberOnSim extends SimMatchStatus {
        public static final int constructor = 49415304;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class simMatchStatusNoPermission extends SimMatchStatus {
        public static final int constructor = 199010177;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class simMatchStatusNumberMismatch extends SimMatchStatus {
        public static final int constructor = 1682022436;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class simMatchStatusSimMissing extends SimMatchStatus {
        public static final int constructor = -2102227530;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class simMatchStatusUnsupported extends SimMatchStatus {
        public static final int constructor = 924559884;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class tmpPassword extends TLObject {
        public static final int constructor = -614138572;
        public byte[] tmp_password;
        public int valid_until;

        public static tmpPassword TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (tmpPassword) TLObject.TLdeserialize(tmpPassword.class, -614138572 != i ? null : new tmpPassword(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.tmp_password = inputSerializedData.readByteArray(z);
            this.valid_until = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.tmp_password);
            outputSerializedData.writeInt32(this.valid_until);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class updateSimBindState extends TLRPC.Update {
        public static final int constructor = -978470203;
        public simBindState state;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.state = simBindState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.state.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class webAuthorizations extends TLObject {
        public static final int constructor = -313079300;
        public ArrayList<TLRPC.TL_webAuthorization> authorizations = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static webAuthorizations TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (webAuthorizations) TLObject.TLdeserialize(webAuthorizations.class, -313079300 != i ? null : new webAuthorizations(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.authorizations = Vector.deserialize(inputSerializedData, new q0c((byte) 14), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.authorizations);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class webPagePreview extends TLObject {
        public static final int constructor = -1936029524;
        public TLRPC.MessageMedia media;
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static webPagePreview TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (webPagePreview) TLObject.TLdeserialize(webPagePreview.class, -1936029524 != i ? null : new webPagePreview(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.chats = Vector.deserialize(inputSerializedData, new b0c((byte) 28), z);
            this.users = Vector.deserialize(inputSerializedData, new b0c((byte) 21), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.media.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class TL_reactionNotificationsFromAll extends ReactionNotificationsFrom {
        public static final int constructor = 1268654752;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    /* loaded from: classes.dex */
    public static class TL_reactionNotificationsFromContacts extends ReactionNotificationsFrom {
        public static final int constructor = -1161583078;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_chatThemesNotModified extends ChatThemes {
        public static final int constructor = -535699004;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class TL_webBrowserSettingsNotModified extends WebBrowserSettings {
        public static final int constructor = -1021538482;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }
}
