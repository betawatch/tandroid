package org.telegram.tgnet;

import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import j$.util.Objects;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static abstract class ChannelParticipant extends TLObject {
        public jqb admin_rights;
        public TL_channelAdminRights_layer92 admin_rights_layer92;
        public TL_chatBannedRights banned_rights;
        public TL_channelBannedRights_layer92 banned_rights_layer92;
        public boolean can_edit;
        public int date;
        public int flags;
        public long inviter_id;
        public long kicked_by;
        public boolean left;
        public bnc peer;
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static abstract class ContactLink_layer101 extends TLObject {
        public static ContactLink_layer101 TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (ContactLink_layer101) TLObject.TLdeserialize((Class<TLObject>) ContactLink_layer101.class, i != -721239344 ? i != -17968211 ? i != 1599050311 ? null : new TL_contactLinkUnknown() : new TL_contactLinkNone() : new TL_contactLinkContact(), inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static abstract class DecryptedMessage extends TLObject {
        public DecryptedMessageAction action;
        public ArrayList<fec> entities = new ArrayList<>();
        public int flags;
        public long grouped_id;
        public DecryptedMessageMedia media;
        public String message;
        public byte[] random_bytes;
        public long random_id;
        public long reply_to_random_id;
        public boolean silent;
        public int ttl;
        public String via_bot_name;

        public static DecryptedMessage TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_decryptedMessage;
            switch (i) {
                case TL_decryptedMessage.constructor /* -1848883596 */:
                    tL_decryptedMessage = new TL_decryptedMessage();
                    break;
                case TL_decryptedMessageService_layer8.constructor /* -1438109059 */:
                    tL_decryptedMessage = new TL_decryptedMessageService_layer8();
                    break;
                case TL_decryptedMessage_layer8.constructor /* 528568095 */:
                    tL_decryptedMessage = new TL_decryptedMessage_layer8();
                    break;
                case TL_decryptedMessage_layer17.constructor /* 541931640 */:
                    tL_decryptedMessage = new TL_decryptedMessage_layer17();
                    break;
                case TL_decryptedMessage_layer45.constructor /* 917541342 */:
                    tL_decryptedMessage = new TL_decryptedMessage_layer45();
                    break;
                case TL_decryptedMessageService.constructor /* 1930838368 */:
                    tL_decryptedMessage = new TL_decryptedMessageService();
                    break;
                default:
                    tL_decryptedMessage = null;
                    break;
            }
            return (DecryptedMessage) TLObject.TLdeserialize((Class<TLObject>) DecryptedMessage.class, tL_decryptedMessage, inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static abstract class DecryptedMessageAction extends TLObject {
        public uuc action;
        public int end_seq_no;
        public long exchange_id;
        public byte[] g_a;
        public byte[] g_b;
        public long key_fingerprint;
        public int layer;
        public ArrayList<Long> random_ids = new ArrayList<>();
        public int start_seq_no;
        public int ttl_seconds;

        public static DecryptedMessageAction TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_decryptedMessageActionScreenshotMessages;
            switch (i) {
                case TL_decryptedMessageActionScreenshotMessages.constructor /* -1967000459 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionScreenshotMessages();
                    break;
                case TL_decryptedMessageActionSetMessageTTL.constructor /* -1586283796 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionSetMessageTTL();
                    break;
                case TL_decryptedMessageActionNoop.constructor /* -1473258141 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionNoop();
                    break;
                case TL_decryptedMessageActionTyping.constructor /* -860719551 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionTyping();
                    break;
                case TL_decryptedMessageActionAbortKey.constructor /* -586814357 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionAbortKey();
                    break;
                case TL_decryptedMessageActionCommitKey.constructor /* -332526693 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionCommitKey();
                    break;
                case TL_decryptedMessageActionNotifyLayer.constructor /* -217806717 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionNotifyLayer();
                    break;
                case TL_decryptedMessageActionRequestKey.constructor /* -204906213 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionRequestKey();
                    break;
                case TL_decryptedMessageActionReadMessages.constructor /* 206520510 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionReadMessages();
                    break;
                case TL_decryptedMessageActionResend.constructor /* 1360072880 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionResend();
                    break;
                case TL_decryptedMessageActionDeleteMessages.constructor /* 1700872964 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionDeleteMessages();
                    break;
                case TL_decryptedMessageActionFlushHistory.constructor /* 1729750108 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionFlushHistory();
                    break;
                case TL_decryptedMessageActionAcceptKey.constructor /* 1877046107 */:
                    tL_decryptedMessageActionScreenshotMessages = new TL_decryptedMessageActionAcceptKey();
                    break;
                default:
                    tL_decryptedMessageActionScreenshotMessages = null;
                    break;
            }
            return (DecryptedMessageAction) TLObject.TLdeserialize((Class<TLObject>) DecryptedMessageAction.class, tL_decryptedMessageActionScreenshotMessages, inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static abstract class DecryptedMessageMedia extends TLObject {
        public double _long;
        public long access_hash;
        public String address;
        public ArrayList<jvb> attributes = new ArrayList<>();
        public String caption;
        public int date;
        public int dc_id;
        public int duration;
        public String file_name;
        public String first_name;
        public int h;
        public long id;
        public byte[] iv;
        public byte[] key;
        public String last_name;
        public double lat;
        public String mime_type;
        public String phone_number;
        public String provider;
        public long size;
        public int thumb_h;
        public int thumb_w;
        public String title;
        public String url;
        public long user_id;
        public String venue_id;
        public int w;

        public static DecryptedMessageMedia TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_decryptedMessageMediaVenue;
            switch (i) {
                case TL_decryptedMessageMediaVenue.constructor /* -1978796689 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaVenue();
                    break;
                case TL_decryptedMessageMediaVideo.constructor /* -1760785394 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaVideo();
                    break;
                case TL_decryptedMessageMediaDocument_layer8.constructor /* -1332395189 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaDocument_layer8();
                    break;
                case TL_decryptedMessageMediaWebPage.constructor /* -452652584 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaWebPage();
                    break;
                case TL_decryptedMessageMediaPhoto.constructor /* -235238024 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaPhoto();
                    break;
                case TL_decryptedMessageMediaExternalDocument.constructor /* -90853155 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaExternalDocument();
                    break;
                case TL_decryptedMessageMediaEmpty.constructor /* 144661578 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaEmpty();
                    break;
                case TL_decryptedMessageMediaPhoto_layer8.constructor /* 846826124 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaPhoto_layer8();
                    break;
                case TL_decryptedMessageMediaGeoPoint.constructor /* 893913689 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaGeoPoint();
                    break;
                case TL_decryptedMessageMediaVideo_layer8.constructor /* 1290694387 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaVideo_layer8();
                    break;
                case TL_decryptedMessageMediaVideo_layer17.constructor /* 1380598109 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaVideo_layer17();
                    break;
                case TL_decryptedMessageMediaAudio.constructor /* 1474341323 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaAudio();
                    break;
                case TL_decryptedMessageMediaContact.constructor /* 1485441687 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaContact();
                    break;
                case TL_decryptedMessageMediaAudio_layer8.constructor /* 1619031439 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaAudio_layer8();
                    break;
                case TL_decryptedMessageMediaDocument.constructor /* 1790809986 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaDocument();
                    break;
                case TL_decryptedMessageMediaDocument_layer101.constructor /* 2063502050 */:
                    tL_decryptedMessageMediaVenue = new TL_decryptedMessageMediaDocument_layer101();
                    break;
                default:
                    tL_decryptedMessageMediaVenue = null;
                    break;
            }
            return (DecryptedMessageMedia) TLObject.TLdeserialize((Class<TLObject>) DecryptedMessageMedia.class, tL_decryptedMessageMediaVenue, inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static abstract class Document extends TLObject {
        public long access_hash;
        public int date;
        public int dc_id;
        public String file_name;
        public String file_name_fixed;
        public byte[] file_reference;
        public int flags;
        public long id;
        public byte[] iv;
        public byte[] key;
        public String localPath;
        public String localThumbPath;
        public String mime_type;
        public long size;
        public long user_id;
        public int version;
        public ArrayList<PhotoSize> thumbs = new ArrayList<>();
        public ArrayList<dbd> video_thumbs = new ArrayList<>();
        public ArrayList<jvb> attributes = new ArrayList<>();

        public static Document TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_document_layer82;
            switch (i) {
                case TL_document_layer82.constructor /* -2027738169 */:
                    tL_document_layer82 = new TL_document_layer82();
                    break;
                case TL_document.constructor /* -1881881384 */:
                    tL_document_layer82 = new TL_document();
                    break;
                case TL_document_layer113.constructor /* -1683841855 */:
                    tL_document_layer82 = new TL_document_layer113();
                    break;
                case TL_document_old.constructor /* -1627626714 */:
                    tL_document_layer82 = new TL_document_old();
                    break;
                case TL_document_layer53.constructor /* -106717361 */:
                    tL_document_layer82 = new TL_document_layer53();
                    break;
                case TL_document_layer142.constructor /* 512177195 */:
                    tL_document_layer82 = new TL_document_layer142();
                    break;
                case TL_documentEmpty.constructor /* 922273905 */:
                    tL_document_layer82 = new TL_documentEmpty();
                    break;
                case TL_documentEncrypted_old.constructor /* 1431655766 */:
                    tL_document_layer82 = new TL_documentEncrypted_old();
                    break;
                case TL_documentEncrypted.constructor /* 1431655768 */:
                    tL_document_layer82 = new TL_documentEncrypted();
                    break;
                case TL_document_layer92.constructor /* 1498631756 */:
                    tL_document_layer82 = new TL_document_layer92();
                    break;
                default:
                    tL_document_layer82 = null;
                    break;
            }
            Document document = (Document) TLObject.TLdeserialize((Class<TLObject>) Document.class, tL_document_layer82, inputSerializedData, i, z);
            if (document != null) {
                document.file_name_fixed = le4.D(document);
            }
            return document;
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static abstract class EncryptedChat extends TLObject {
        public byte[] a_or_b;
        public long access_hash;
        public long admin_id;
        public byte[] auth_key;
        public int date;
        public long exchange_id;
        public int flags;
        public int folder_id;
        public byte[] future_auth_key;
        public long future_key_fingerprint;
        public byte[] g_a;
        public byte[] g_a_or_b;
        public boolean history_deleted;
        public int id;
        public int in_seq_no;
        public int key_create_date;
        public long key_fingerprint;
        public byte[] key_hash;
        public short key_use_count_in;
        public short key_use_count_out;
        public int layer;
        public int mtproto_seq;
        public byte[] nonce;
        public long participant_id;
        public int seq_in;
        public int seq_out;
        public int ttl;
        public long user_id;

        public static EncryptedChat TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_encryptedChatEmpty;
            switch (i) {
                case TL_encryptedChatEmpty.constructor /* -1417756512 */:
                    tL_encryptedChatEmpty = new TL_encryptedChatEmpty();
                    break;
                case TL_encryptedChatRequested_layer115.constructor /* -931638658 */:
                    tL_encryptedChatEmpty = new TL_encryptedChatRequested_layer115();
                    break;
                case TL_encryptedChat_layer131.constructor /* -94974410 */:
                    tL_encryptedChatEmpty = new TL_encryptedChat_layer131();
                    break;
                case TL_encryptedChatRequested_old.constructor /* -39213129 */:
                    tL_encryptedChatEmpty = new TL_encryptedChatRequested_old();
                    break;
                case TL_encryptedChatDiscarded_layer122.constructor /* 332848423 */:
                    tL_encryptedChatEmpty = new TL_encryptedChatDiscarded_layer122();
                    break;
                case TL_encryptedChatDiscarded.constructor /* 505183301 */:
                    tL_encryptedChatEmpty = new TL_encryptedChatDiscarded();
                    break;
                case TL_encryptedChatWaiting_layer131.constructor /* 1006044124 */:
                    tL_encryptedChatEmpty = new TL_encryptedChatWaiting_layer131();
                    break;
                case TL_encryptedChatRequested.constructor /* 1223809356 */:
                    tL_encryptedChatEmpty = new TL_encryptedChatRequested();
                    break;
                case TL_encryptedChat.constructor /* 1643173063 */:
                    tL_encryptedChatEmpty = new TL_encryptedChat();
                    break;
                case TL_encryptedChatRequested_layer131.constructor /* 1651608194 */:
                    tL_encryptedChatEmpty = new TL_encryptedChatRequested_layer131();
                    break;
                case TL_encryptedChat_old.constructor /* 1711395151 */:
                    tL_encryptedChatEmpty = new TL_encryptedChat_old();
                    break;
                case TL_encryptedChatWaiting.constructor /* 1722964307 */:
                    tL_encryptedChatEmpty = new TL_encryptedChatWaiting();
                    break;
                default:
                    tL_encryptedChatEmpty = null;
                    break;
            }
            return (EncryptedChat) TLObject.TLdeserialize((Class<TLObject>) EncryptedChat.class, tL_encryptedChatEmpty, inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static abstract class Photo extends TLObject {
        public long access_hash;
        public String caption;
        public int date;
        public int dc_id;
        public byte[] file_reference;
        public int flags;
        public lyb geo;
        public boolean has_stickers;
        public long id;
        public long user_id;
        public ArrayList<PhotoSize> sizes = new ArrayList<>();
        public ArrayList<dbd> video_sizes = new ArrayList<>();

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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static abstract class ReplyMarkup extends TLObject {
        public int flags;
        public boolean force_reply;
        public boolean is_persistent;
        public String placeholder;
        public boolean resize;
        public boolean selective;
        public boolean single_use;

        public static ReplyMarkup TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (ReplyMarkup) TLObject.TLdeserialize((Class<ReplyMarkup>) ReplyMarkup.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static ReplyMarkup fromConstructor(int i) {
            switch (i) {
                case TL_replyKeyboardMarkup.constructor /* -2049074735 */:
                    return new TL_replyKeyboardMarkup();
                case TL_replyKeyboardForceReply.constructor /* -2035021048 */:
                    return new TL_replyKeyboardForceReply();
                case TL_replyKeyboardHide.constructor /* -1606526075 */:
                    return new TL_replyKeyboardHide();
                case TL_replyInlineMarkup.constructor /* -1297000592 */:
                    return new TL_replyInlineMarkup();
                case TL_replyKeyboardForceReply_layer129.constructor /* -200242528 */:
                    return new TL_replyKeyboardForceReply_layer129();
                case TL_replyKeyboardMarkup_layer129.constructor /* 889353612 */:
                    return new TL_replyKeyboardMarkup_layer129();
                case TL_replyInlineMarkup_layer228.constructor /* 1218642516 */:
                    return new TL_replyInlineMarkup_layer228();
                case TL_replyInlineMarkup_layer228_old.constructor /* 1492647094 */:
                    return new TL_replyInlineMarkup_layer228_old();
                default:
                    return null;
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class RequestPeerType extends TLObject {
        public jqb bot_admin_rights;
        public Boolean bot_participant;
        public Boolean creator;
        public int flags;
        public Boolean forum;
        public Boolean has_username;
        public jqb user_admin_rights;

        public static RequestPeerType TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_requestPeerTypeChat;
            switch (i) {
                case TL_requestPeerTypeChat.constructor /* -906990053 */:
                    tL_requestPeerTypeChat = new TL_requestPeerTypeChat();
                    break;
                case TL_requestPeerTypeBroadcast.constructor /* 865857388 */:
                    tL_requestPeerTypeChat = new TL_requestPeerTypeBroadcast();
                    break;
                case TL_requestPeerTypeCreateBot.constructor /* 1048699000 */:
                    tL_requestPeerTypeChat = new TL_requestPeerTypeCreateBot();
                    break;
                case TL_requestPeerTypeUser.constructor /* 1597737472 */:
                    tL_requestPeerTypeChat = new TL_requestPeerTypeUser();
                    break;
                default:
                    tL_requestPeerTypeChat = null;
                    break;
            }
            return (RequestPeerType) TLObject.TLdeserialize((Class<TLObject>) RequestPeerType.class, tL_requestPeerTypeChat, inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_attachMenuBot_layer162 extends qkb {
        public static final int constructor = -928371502;

        @Override // qkb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.inactive = TLObject.hasFlag(readInt32, 1);
            this.has_settings = TLObject.hasFlag(this.flags, 2);
            this.request_write_access = TLObject.hasFlag(this.flags, 4);
            this.bot_id = inputSerializedData.readInt64(z);
            this.short_name = inputSerializedData.readString(z);
            this.peer_types = Vector.deserializeEnum(inputSerializedData, new une((byte) 1), z);
            this.icons = Vector.deserialize(inputSerializedData, new une((byte) 2), z);
        }

        @Override // qkb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelAdminLogEventActionChangeTheme extends tnb {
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelAdminRights_layer92 extends TLObject {
        public static final int constructor = 1568467877;
        public boolean add_admins;
        public boolean ban_users;
        public boolean change_info;
        public boolean delete_messages;
        public boolean edit_messages;
        public int flags;
        public boolean invite_users;
        public boolean manage_call;
        public boolean pin_messages;
        public boolean post_messages;

        public static TL_channelAdminRights_layer92 TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_channelAdminRights_layer92) TLObject.TLdeserialize((Class<TL_channelAdminRights_layer92>) TL_channelAdminRights_layer92.class, 1568467877 != i ? null : new TL_channelAdminRights_layer92(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.change_info = TLObject.hasFlag(readInt32, 1);
            this.post_messages = TLObject.hasFlag(this.flags, 2);
            this.edit_messages = TLObject.hasFlag(this.flags, 4);
            this.delete_messages = TLObject.hasFlag(this.flags, 8);
            this.ban_users = TLObject.hasFlag(this.flags, 16);
            this.invite_users = TLObject.hasFlag(this.flags, 32);
            this.pin_messages = TLObject.hasFlag(this.flags, 128);
            this.add_admins = TLObject.hasFlag(this.flags, 512);
            this.manage_call = TLObject.hasFlag(this.flags, 1024);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.change_info);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.post_messages);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.edit_messages);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.delete_messages);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.ban_users);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.invite_users);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 128, this.pin_messages);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 512, this.add_admins);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 1024, this.manage_call);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelBannedRights_layer92 extends TLObject {
        public static final int constructor = 1489977929;
        public boolean embed_links;
        public int flags;
        public boolean send_games;
        public boolean send_gifs;
        public boolean send_inline;
        public boolean send_media;
        public boolean send_messages;
        public boolean send_stickers;
        public int until_date;
        public boolean view_messages;

        public static TL_channelBannedRights_layer92 TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_channelBannedRights_layer92) TLObject.TLdeserialize((Class<TL_channelBannedRights_layer92>) TL_channelBannedRights_layer92.class, 1489977929 != i ? null : new TL_channelBannedRights_layer92(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.view_messages = TLObject.hasFlag(readInt32, 1);
            this.send_messages = TLObject.hasFlag(this.flags, 2);
            this.send_media = TLObject.hasFlag(this.flags, 4);
            this.send_stickers = TLObject.hasFlag(this.flags, 8);
            this.send_gifs = TLObject.hasFlag(this.flags, 16);
            this.send_games = TLObject.hasFlag(this.flags, 32);
            this.send_inline = TLObject.hasFlag(this.flags, 64);
            this.embed_links = TLObject.hasFlag(this.flags, 128);
            this.until_date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.view_messages);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.send_messages);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.send_media);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.send_stickers);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.send_gifs);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.send_games);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 64, this.send_inline);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 128, this.embed_links);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32(this.until_date);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_layer101 extends mqb {
        public static final int constructor = -1736252138;

        @Override // mqb, org.telegram.tgnet.TLObject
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
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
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
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

        @Override // mqb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_layer103 extends mqb {
        public static final int constructor = 277964371;

        @Override // mqb, org.telegram.tgnet.TLObject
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
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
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
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.location = xpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override // mqb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_layer110 extends mqb {
        public static final int constructor = 763976820;

        @Override // mqb, org.telegram.tgnet.TLObject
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
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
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
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.location = xpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.slowmode_seconds = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.slowmode_next_send_date = inputSerializedData.readInt32(z);
            }
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override // mqb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_layer176 extends mqb {
        public static final int constructor = 1745581884;

        @Override // mqb, org.telegram.tgnet.TLObject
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
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
                this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.location = xpb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.call = c2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16777216)) {
                this.ttl_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 33554432)) {
                this.pending_suggestions = Vector.deserializeString(inputSerializedData, z);
            }
            if (TLObject.hasFlag(this.flags, 67108864)) {
                this.groupcall_default_join_as = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_27)) {
                this.theme_emoticon = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_28)) {
                this.requests_pending = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_28)) {
                this.recent_requesters = Vector.deserializeLong(inputSerializedData, z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_29)) {
                this.default_send_as = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
                this.available_reactions = zsb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 16)) {
                this.stories = qnc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 128)) {
                this.wallpaper = ibd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 256)) {
                this.boosts_applied = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 512)) {
                this.boosts_unrestrict = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 1024)) {
                this.emojiset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // mqb, org.telegram.tgnet.TLObject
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
            outputSerializedData.writeInt32(flag8);
            int flag9 = TLObject.setFlag(this.flags2, 1, this.can_delete_channel);
            this.flags2 = flag9;
            int flag10 = TLObject.setFlag(flag9, 2, this.antispam);
            this.flags2 = flag10;
            int flag11 = TLObject.setFlag(flag10, 4, this.participants_hidden);
            this.flags2 = flag11;
            int flag12 = TLObject.setFlag(flag11, 8, this.translations_disabled);
            this.flags2 = flag12;
            int flag13 = TLObject.setFlag(flag12, 32, this.stories_pinned_available);
            this.flags2 = flag13;
            int flag14 = TLObject.setFlag(flag13, 64, this.view_forum_as_messages);
            this.flags2 = flag14;
            outputSerializedData.writeInt32(flag14);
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
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
                this.exported_invite.serializeToStream(outputSerializedData);
            }
            Vector.serialize(outputSerializedData, this.bot_info);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.migrated_from_chat_id);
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
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_28)) {
                Vector.serializeLong(outputSerializedData, this.recent_requesters);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_29)) {
                this.default_send_as.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
                this.available_reactions.serializeToStream(outputSerializedData);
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
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_layer48 extends mqb {
        public static final int constructor = -1640751649;
        private int unread_important_count;

        @Override // mqb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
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
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_important_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // mqb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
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
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_important_count);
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
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_layer52 extends mqb {
        public static final int constructor = -1749097118;
        private int unread_important_count;

        @Override // mqb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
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
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_important_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // mqb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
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
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_important_count);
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
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_layer67 extends mqb {
        public static final int constructor = -1009430225;

        @Override // mqb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
            this.can_set_username = TLObject.hasFlag(this.flags, 64);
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
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_chat_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.migrated_from_max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // mqb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.can_set_username);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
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
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_layer89 extends mqb {
        public static final int constructor = -877254512;
        private int call_msg_id;

        @Override // mqb, org.telegram.tgnet.TLObject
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
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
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
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.available_min_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.call_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // mqb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_layer98 extends mqb {
        public static final int constructor = 478652186;

        @Override // mqb, org.telegram.tgnet.TLObject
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
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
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
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.available_min_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // mqb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_layer99 extends mqb {
        public static final int constructor = 56920439;

        @Override // mqb, org.telegram.tgnet.TLObject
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
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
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
                this.stickerset = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.available_min_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            this.pts = inputSerializedData.readInt32(z);
        }

        @Override // mqb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelFull_old extends mqb {
        public static final int constructor = -88925533;
        private int unread_important_count;

        @Override // mqb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_participants = TLObject.hasFlag(readInt32, 8);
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
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_important_count = inputSerializedData.readInt32(z);
            this.chat_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // mqb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 8, this.can_view_participants);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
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
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_important_count);
            this.chat_photo.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            this.exported_invite.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipant extends ChannelParticipant {
        public static final int constructor = 466961494;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt64(z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantAdmin extends ChannelParticipant {
        public static final int constructor = 885242707;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            this.self = TLObject.hasFlag(this.flags, 2);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.inviter_id = inputSerializedData.readInt64(z);
            }
            this.promoted_by = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantAdmin_layer103 extends TL_channelParticipantAdmin {
        public static final int constructor = 1571450403;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            this.self = TLObject.hasFlag(this.flags, 2);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.inviter_id = inputSerializedData.readInt32(z);
            }
            this.promoted_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantAdmin_layer131 extends TL_channelParticipantAdmin {
        public static final int constructor = -859915345;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            this.self = TLObject.hasFlag(this.flags, 2);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.inviter_id = inputSerializedData.readInt32(z);
            }
            this.promoted_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantAdmin_layer92 extends TL_channelParticipantAdmin {
        public static final int constructor = -1473271656;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_edit = TLObject.hasFlag(readInt32, 1);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.inviter_id = inputSerializedData.readInt32(z);
            this.promoted_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            TL_channelAdminRights_layer92 TLdeserialize = TL_channelAdminRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.admin_rights_layer92 = TLdeserialize;
            this.admin_rights = TLRPC.mergeAdminRights(TLdeserialize);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantBanned extends ChannelParticipant {
        public static final int constructor = -705647215;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.kicked_by = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantBanned_layer125 extends TL_channelParticipantBanned {
        public static final int constructor = 470789295;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantBanned_layer131 extends TL_channelParticipantBanned {
        public static final int constructor = 1352785878;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantBanned_layer222 extends TL_channelParticipantBanned {
        public static final int constructor = 1844969806;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.kicked_by = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantBanned_layer92 extends TL_channelParticipantBanned {
        public static final int constructor = 573315206;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantBanned, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.kicked_by = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            TL_channelBannedRights_layer92 TLdeserialize = TL_channelBannedRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.banned_rights_layer92 = TLdeserialize;
            this.banned_rights = TLRPC.mergeBannedRights(TLdeserialize);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantCreator extends ChannelParticipant {
        public static final int constructor = 803602899;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt64(z);
            this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantCreator_layer103 extends TL_channelParticipantCreator {
        public static final int constructor = -471670279;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantCreator, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantCreator, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.peer.user_id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantCreator_layer118 extends TL_channelParticipantCreator {
        public static final int constructor = -2138237532;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantCreator, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantCreator_layer131 extends TL_channelParticipantCreator {
        public static final int constructor = 1149094475;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantCreator, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantEditor_layer67 extends TL_channelParticipantAdmin {
        public static final int constructor = -1743180447;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantKicked_layer67 extends ChannelParticipant {
        public static final int constructor = -1933187430;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantLeft extends ChannelParticipant {
        public static final int constructor = 453242886;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.peer.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantLeft_layer125 extends TL_channelParticipantLeft {
        public static final int constructor = -1010402965;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantLeft, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantLeft, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.peer.user_id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantModerator_layer67 extends TL_channelParticipantAdmin {
        public static final int constructor = -1861910545;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantAdmin, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantSelf_layer131 extends TL_channelParticipantSelf {
        public static final int constructor = -1557620115;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipantSelf, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipantSelf_layer133 extends ChannelParticipant {
        public static final int constructor = 682146919;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt64(z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipant_layer131 extends TL_channelParticipant {
        public static final int constructor = 367766557;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.peer.user_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipant_layer185 extends TL_channelParticipant {
        public static final int constructor = -1072953408;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.peer.user_id);
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channelParticipant_layer222 extends TL_channelParticipant {
        public static final int constructor = -885426663;

        @Override // org.telegram.tgnet.TLRPC.TL_channelParticipant, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = inputSerializedData.readInt64(z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channel_layer166 extends gtb {
        public static final int constructor = 427944574;

        @Override // gtb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            byte b = 4;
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
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.restriction_reason = Vector.deserialize(inputSerializedData, new une(b), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.default_banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 1)) {
                this.usernames = Vector.deserialize(inputSerializedData, new une((byte) 5), z);
            }
            if (TLObject.hasFlag(this.flags2, 16)) {
                grc grcVar = new grc();
                this.stories_max_id = grcVar;
                grcVar.flags |= 1;
                grcVar.max_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                fnc fncVar = new fnc();
                this.color = fncVar;
                fncVar.flags |= 1;
                fncVar.color = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 32)) {
                dnc dncVar = this.color;
                if (dncVar == null) {
                    dncVar = new fnc();
                    this.color = dncVar;
                }
                dncVar.background_emoji_id = inputSerializedData.readInt64(z);
            }
        }

        @Override // gtb, org.telegram.tgnet.TLObject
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
                grc grcVar = this.stories_max_id;
                outputSerializedData.writeInt32(grcVar == null ? 0 : grcVar.max_id);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                dnc dncVar = this.color;
                outputSerializedData.writeInt32(dncVar == null ? (int) (this.id % 7) : dncVar.color);
            }
            if (TLObject.hasFlag(this.flags2, 32)) {
                dnc dncVar2 = this.color;
                outputSerializedData.writeInt64(dncVar2 == null ? 0L : dncVar2.background_emoji_id);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channel_layer48 extends gtb {
        public static final int constructor = 1260090630;
        private boolean moderator;

        @Override // gtb, org.telegram.tgnet.TLObject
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
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
        }

        @Override // gtb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channel_layer67 extends gtb {
        public static final int constructor = -1588737454;
        private boolean moderator;

        @Override // gtb, org.telegram.tgnet.TLObject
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
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
        }

        @Override // gtb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channel_layer72 extends gtb {
        public static final int constructor = 213142300;
        private TL_channelAdminRights_layer92 admin_rights_layer92;
        private TL_channelBannedRights_layer92 banned_rights_layer92;

        @Override // gtb, org.telegram.tgnet.TLObject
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
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                TL_channelAdminRights_layer92 TLdeserialize = TL_channelAdminRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.admin_rights_layer92 = TLdeserialize;
                this.admin_rights = TLRPC.mergeAdminRights(TLdeserialize);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                TL_channelBannedRights_layer92 TLdeserialize2 = TL_channelBannedRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.banned_rights_layer92 = TLdeserialize2;
                this.banned_rights = TLRPC.mergeBannedRights(TLdeserialize2);
            }
        }

        @Override // gtb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channel_layer77 extends gtb {
        public static final int constructor = 1158377749;
        private TL_channelAdminRights_layer92 admin_rights_layer92;
        private TL_channelBannedRights_layer92 banned_rights_layer92;

        @Override // gtb, org.telegram.tgnet.TLObject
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
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                TL_channelAdminRights_layer92 TLdeserialize = TL_channelAdminRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.admin_rights_layer92 = TLdeserialize;
                this.admin_rights = TLRPC.mergeAdminRights(TLdeserialize);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                TL_channelBannedRights_layer92 TLdeserialize2 = TL_channelBannedRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.banned_rights_layer92 = TLdeserialize2;
                this.banned_rights = TLRPC.mergeBannedRights(TLdeserialize2);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
        }

        @Override // gtb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channel_layer92 extends gtb {
        public static final int constructor = -930515796;
        private TL_channelAdminRights_layer92 admin_rights_layer92;
        private TL_channelBannedRights_layer92 banned_rights_layer92;

        @Override // gtb, org.telegram.tgnet.TLObject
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
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                TL_channelAdminRights_layer92 TLdeserialize = TL_channelAdminRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.admin_rights_layer92 = TLdeserialize;
                this.admin_rights = TLRPC.mergeAdminRights(TLdeserialize);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                TL_channelBannedRights_layer92 TLdeserialize2 = TL_channelBannedRights_layer92.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.banned_rights_layer92 = TLdeserialize2;
                this.banned_rights = TLRPC.mergeBannedRights(TLdeserialize2);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.participants_count = inputSerializedData.readInt32(z);
            }
        }

        @Override // gtb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_channel_old extends gtb {
        public static final int constructor = 1737397639;
        private boolean explicit_content;
        private boolean moderator;

        @Override // gtb, org.telegram.tgnet.TLObject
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
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override // gtb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chatBannedRights extends TLObject {
        public static final int constructor = -1626209256;
        public boolean change_info;
        public boolean edit_rank;
        public boolean embed_links;
        public int flags;
        public boolean invite_users;
        public boolean manage_linked_peers;
        public boolean manage_topics;
        public boolean pin_messages;
        public boolean send_audios;
        public boolean send_docs;
        public boolean send_games;
        public boolean send_gifs;
        public boolean send_inline;
        public boolean send_media;
        public boolean send_messages;
        public boolean send_photos;
        public boolean send_plain;
        public boolean send_polls;
        public boolean send_reactions;
        public boolean send_roundvideos;
        public boolean send_stickers;
        public boolean send_videos;
        public boolean send_voices;
        public int until_date;
        public boolean view_messages;

        public static TL_chatBannedRights TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_chatBannedRights) TLObject.TLdeserialize((Class<TL_chatBannedRights>) TL_chatBannedRights.class, -1626209256 != i ? null : new TL_chatBannedRights(), inputSerializedData, i, z);
        }

        public static TL_chatBannedRights clone(TL_chatBannedRights tL_chatBannedRights) {
            if (tL_chatBannedRights == null) {
                return null;
            }
            SerializedData serializedData = new SerializedData(tL_chatBannedRights.getObjectSize());
            tL_chatBannedRights.serializeToStream(serializedData);
            SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
            return TLdeserialize(serializedData2, serializedData2.readInt32(false), false);
        }

        public boolean equals(Object obj) {
            return (obj instanceof TL_chatBannedRights) && this.flags == ((TL_chatBannedRights) obj).flags;
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.view_messages = TLObject.hasFlag(readInt32, 1);
            this.send_messages = TLObject.hasFlag(this.flags, 2);
            this.send_media = TLObject.hasFlag(this.flags, 4);
            this.send_stickers = TLObject.hasFlag(this.flags, 8);
            this.send_gifs = TLObject.hasFlag(this.flags, 16);
            this.send_games = TLObject.hasFlag(this.flags, 32);
            this.send_inline = TLObject.hasFlag(this.flags, 64);
            this.embed_links = TLObject.hasFlag(this.flags, 128);
            this.send_polls = TLObject.hasFlag(this.flags, 256);
            this.change_info = TLObject.hasFlag(this.flags, 1024);
            this.invite_users = TLObject.hasFlag(this.flags, 32768);
            this.pin_messages = TLObject.hasFlag(this.flags, 131072);
            this.manage_topics = TLObject.hasFlag(this.flags, 262144);
            this.send_photos = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
            this.send_videos = TLObject.hasFlag(this.flags, TLObject.FLAG_20);
            this.send_roundvideos = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
            this.send_audios = TLObject.hasFlag(this.flags, TLObject.FLAG_22);
            this.send_voices = TLObject.hasFlag(this.flags, TLObject.FLAG_23);
            this.send_docs = TLObject.hasFlag(this.flags, 16777216);
            this.send_plain = TLObject.hasFlag(this.flags, 33554432);
            this.edit_rank = TLObject.hasFlag(this.flags, 67108864);
            this.send_reactions = TLObject.hasFlag(this.flags, TLObject.FLAG_27);
            this.manage_linked_peers = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
            if (this.send_media) {
                this.send_photos = true;
                this.send_videos = true;
                this.send_roundvideos = true;
                this.send_audios = true;
                this.send_voices = true;
                this.send_docs = true;
            }
            this.until_date = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(constructor);
            org.telegram.messenger.a.l();
            if (this.send_photos && this.send_videos && this.send_roundvideos && this.send_audios && this.send_voices && this.send_docs) {
                this.send_media = true;
                z = true;
            } else {
                this.send_media = false;
                z = false;
            }
            if (this.send_plain && z && this.send_stickers) {
                this.send_messages = true;
            } else {
                this.send_messages = false;
            }
            int flag = TLObject.setFlag(this.flags, 1, this.view_messages);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.send_messages);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.send_media);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.send_stickers);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.send_gifs);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.send_games);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 64, this.send_inline);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 128, this.embed_links);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 256, this.send_polls);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 1024, this.change_info);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, 32768, this.invite_users);
            this.flags = flag11;
            int flag12 = TLObject.setFlag(flag11, 131072, this.pin_messages);
            this.flags = flag12;
            int flag13 = TLObject.setFlag(flag12, 262144, this.manage_topics);
            this.flags = flag13;
            int flag14 = TLObject.setFlag(flag13, TLObject.FLAG_19, this.send_photos);
            this.flags = flag14;
            int flag15 = TLObject.setFlag(flag14, TLObject.FLAG_20, this.send_videos);
            this.flags = flag15;
            int flag16 = TLObject.setFlag(flag15, TLObject.FLAG_21, this.send_roundvideos);
            this.flags = flag16;
            int flag17 = TLObject.setFlag(flag16, TLObject.FLAG_22, this.send_audios);
            this.flags = flag17;
            int flag18 = TLObject.setFlag(flag17, TLObject.FLAG_23, this.send_voices);
            this.flags = flag18;
            int flag19 = TLObject.setFlag(flag18, 16777216, this.send_docs);
            this.flags = flag19;
            int flag20 = TLObject.setFlag(flag19, 33554432, this.send_plain);
            this.flags = flag20;
            int flag21 = TLObject.setFlag(flag20, 67108864, this.edit_rank);
            this.flags = flag21;
            int flag22 = TLObject.setFlag(flag21, TLObject.FLAG_27, this.send_reactions);
            this.flags = flag22;
            int flag23 = TLObject.setFlag(flag22, TLObject.FLAG_28, this.manage_linked_peers);
            this.flags = flag23;
            outputSerializedData.writeInt32(flag23);
            outputSerializedData.writeInt32(this.until_date);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chatChannelParticipant extends ksb {
        public ChannelParticipant channelParticipant;
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chatParticipants_old extends ssb {
        public static final int constructor = 2017571861;

        @Override // ssb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.chat_id = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participants = Vector.deserialize(inputSerializedData, new une((byte) 6), z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override // ssb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.chat_id);
            outputSerializedData.writeInt32((int) this.admin_id);
            Vector.serialize(outputSerializedData, this.participants);
            outputSerializedData.writeInt32(this.version);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chatPhoto_layer115 extends xsb {
        public static final int constructor = 1197267925;

        @Override // xsb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // xsb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chatPhoto_layer126 extends xsb {
        public static final int constructor = -770990276;

        @Override // xsb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // xsb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chatPhoto_layer127 extends xsb {
        public static final int constructor = 1200680453;

        @Override // xsb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.stripped_thumb = inputSerializedData.readByteArray(z);
                try {
                    this.strippedBitmap = new BitmapDrawable(sq5.B("b", this.stripped_thumb));
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // xsb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chatPhoto_layer97 extends xsb {
        public static final int constructor = 1632839530;

        @Override // xsb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // xsb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chat_layer131 extends wtb {
        public static final int constructor = 1004149726;

        @Override // wtb, org.telegram.tgnet.TLObject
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
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.migrated_to = c0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.default_banned_rights = TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // wtb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chat_layer92 extends wtb {
        public static final int constructor = -652419756;

        @Override // wtb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.deactivated = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 64)) {
                this.migrated_to = c0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // wtb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chat_old extends wtb {
        public static final int constructor = 1855757255;

        @Override // wtb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.left = inputSerializedData.readBool(z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override // wtb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_chat_old2 extends wtb {
        public static final int constructor = 1930607688;

        @Override // wtb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.kicked = TLObject.hasFlag(this.flags, 2);
            this.left = TLObject.hasFlag(this.flags, 4);
            this.deactivated = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.photo = wsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.participants_count = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
        }

        @Override // wtb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_contactLinkContact extends ContactLink_layer101 {
        public static final int constructor = -721239344;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_contactLinkNone extends ContactLink_layer101 {
        public static final int constructor = -17968211;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_contactLinkUnknown extends ContactLink_layer101 {
        public static final int constructor = 1599050311;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_contacts_link_layer101 extends TLObject {
        public static final int constructor = 986597452;
        public ContactLink_layer101 foreign_link;
        public ContactLink_layer101 my_link;
        public s8d user;

        public static TL_contacts_link_layer101 TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_contacts_link_layer101) TLObject.TLdeserialize((Class<TL_contacts_link_layer101>) TL_contacts_link_layer101.class, 986597452 != i ? null : new TL_contacts_link_layer101(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.my_link = ContactLink_layer101.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.foreign_link = ContactLink_layer101.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.my_link.serializeToStream(outputSerializedData);
            this.foreign_link.serializeToStream(outputSerializedData);
            this.user.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessage extends DecryptedMessage {
        public static final int constructor = -1848883596;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            boolean z2;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.silent = TLObject.hasFlag(readInt32, 32);
            this.random_id = inputSerializedData.readInt64(z);
            this.ttl = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                int readInt322 = inputSerializedData.readInt32(z);
                if (z) {
                    z2 = true;
                } else {
                    boolean z3 = n21.a;
                    z2 = false;
                }
                this.media = DecryptedMessageMedia.TLdeserialize(inputSerializedData, readInt322, z2);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.reply_to_random_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.grouped_id = inputSerializedData.readInt64(z);
            }
            d0f.i(this.message, this.entities);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.silent);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.random_id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeString(this.via_bot_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.reply_to_random_id);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                outputSerializedData.writeInt64(this.grouped_id);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionAbortKey extends DecryptedMessageAction {
        public static final int constructor = -586814357;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.exchange_id = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.exchange_id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionAcceptKey extends DecryptedMessageAction {
        public static final int constructor = 1877046107;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.exchange_id = inputSerializedData.readInt64(z);
            this.g_b = inputSerializedData.readByteArray(z);
            this.key_fingerprint = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.exchange_id);
            outputSerializedData.writeByteArray(this.g_b);
            outputSerializedData.writeInt64(this.key_fingerprint);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionCommitKey extends DecryptedMessageAction {
        public static final int constructor = -332526693;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.exchange_id = inputSerializedData.readInt64(z);
            this.key_fingerprint = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.exchange_id);
            outputSerializedData.writeInt64(this.key_fingerprint);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionDeleteMessages extends DecryptedMessageAction {
        public static final int constructor = 1700872964;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_ids = Vector.deserializeLong(inputSerializedData, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serializeLong(outputSerializedData, this.random_ids);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionFlushHistory extends DecryptedMessageAction {
        public static final int constructor = 1729750108;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionNoop extends DecryptedMessageAction {
        public static final int constructor = -1473258141;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionNotifyLayer extends DecryptedMessageAction {
        public static final int constructor = -217806717;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.layer = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.layer);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionReadMessages extends DecryptedMessageAction {
        public static final int constructor = 206520510;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_ids = Vector.deserializeLong(inputSerializedData, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serializeLong(outputSerializedData, this.random_ids);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionRequestKey extends DecryptedMessageAction {
        public static final int constructor = -204906213;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.exchange_id = inputSerializedData.readInt64(z);
            this.g_a = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.exchange_id);
            outputSerializedData.writeByteArray(this.g_a);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionResend extends DecryptedMessageAction {
        public static final int constructor = 1360072880;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.start_seq_no = inputSerializedData.readInt32(z);
            this.end_seq_no = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.start_seq_no);
            outputSerializedData.writeInt32(this.end_seq_no);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionScreenshotMessages extends DecryptedMessageAction {
        public static final int constructor = -1967000459;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_ids = Vector.deserializeLong(inputSerializedData, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serializeLong(outputSerializedData, this.random_ids);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionSetMessageTTL extends DecryptedMessageAction {
        public static final int constructor = -1586283796;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.ttl_seconds);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageActionTyping extends DecryptedMessageAction {
        public static final int constructor = -860719551;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.action = uuc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageLayer extends TLObject {
        public static final int constructor = 467867529;
        public int in_seq_no;
        public int layer;
        public DecryptedMessage message;
        public int out_seq_no;
        public byte[] random_bytes;

        public static TL_decryptedMessageLayer TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_decryptedMessageLayer) TLObject.TLdeserialize((Class<TL_decryptedMessageLayer>) TL_decryptedMessageLayer.class, 467867529 != i ? null : new TL_decryptedMessageLayer(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_bytes = inputSerializedData.readByteArray(z);
            this.layer = inputSerializedData.readInt32(z);
            this.in_seq_no = inputSerializedData.readInt32(z);
            this.out_seq_no = inputSerializedData.readInt32(z);
            this.message = DecryptedMessage.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.random_bytes);
            outputSerializedData.writeInt32(this.layer);
            outputSerializedData.writeInt32(this.in_seq_no);
            outputSerializedData.writeInt32(this.out_seq_no);
            this.message.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaAudio extends DecryptedMessageMedia {
        public static final int constructor = 1474341323;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaAudio_layer8 extends TL_decryptedMessageMediaAudio {
        public static final int constructor = 1619031439;

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaAudio, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.duration = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaAudio, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaContact extends DecryptedMessageMedia {
        public static final int constructor = 1485441687;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.phone_number = inputSerializedData.readString(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.user_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.phone_number);
            outputSerializedData.writeString(this.first_name);
            outputSerializedData.writeString(this.last_name);
            outputSerializedData.writeInt32((int) this.user_id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaDocument extends DecryptedMessageMedia {
        public static final int constructor = 1790809986;
        public byte[] thumb;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt64(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
            this.caption = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt64(this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeString(this.caption);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaDocument_layer101 extends TL_decryptedMessageMediaDocument {
        public static final int constructor = 2063502050;
        public byte[] thumb;

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaDocument, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
            this.caption = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaDocument, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeString(this.caption);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaDocument_layer8 extends TL_decryptedMessageMediaDocument {
        public static final int constructor = -1332395189;
        public byte[] thumb;

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaDocument, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.file_name = inputSerializedData.readString(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaDocument, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeString(this.file_name);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaEmpty extends DecryptedMessageMedia {
        public static final int constructor = 144661578;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaExternalDocument extends DecryptedMessageMedia {
        public static final int constructor = -90853155;
        public PhotoSize thumb;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumb = PhotoSize.TLdeserialize(0L, this.id, 0L, inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumb.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaGeoPoint extends DecryptedMessageMedia {
        public static final int constructor = 893913689;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.lat = inputSerializedData.readDouble(z);
            this._long = inputSerializedData.readDouble(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeDouble(this.lat);
            outputSerializedData.writeDouble(this._long);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaPhoto extends DecryptedMessageMedia {
        public static final int constructor = -235238024;
        public byte[] thumb;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
            this.caption = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
            outputSerializedData.writeString(this.caption);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaPhoto_layer8 extends TL_decryptedMessageMediaPhoto {
        public static final int constructor = 846826124;
        public byte[] thumb;

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaPhoto, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaPhoto, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaVenue extends DecryptedMessageMedia {
        public static final int constructor = -1978796689;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.lat = inputSerializedData.readDouble(z);
            this._long = inputSerializedData.readDouble(z);
            this.title = inputSerializedData.readString(z);
            this.address = inputSerializedData.readString(z);
            this.provider = inputSerializedData.readString(z);
            this.venue_id = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeDouble(this.lat);
            outputSerializedData.writeDouble(this._long);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.address);
            outputSerializedData.writeString(this.provider);
            outputSerializedData.writeString(this.venue_id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaVideo extends DecryptedMessageMedia {
        public static final int constructor = -1760785394;
        public byte[] thumb;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
            this.caption = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
            outputSerializedData.writeString(this.caption);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaVideo_layer17 extends TL_decryptedMessageMediaVideo {
        public static final int constructor = 1380598109;
        public byte[] thumb;

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaVideo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaVideo, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaVideo_layer8 extends TL_decryptedMessageMediaVideo {
        public static final int constructor = 1290694387;
        public byte[] thumb;

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaVideo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.thumb = inputSerializedData.readByteArray(z);
            this.thumb_w = inputSerializedData.readInt32(z);
            this.thumb_h = inputSerializedData.readInt32(z);
            this.duration = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageMediaVideo, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.thumb);
            outputSerializedData.writeInt32(this.thumb_w);
            outputSerializedData.writeInt32(this.thumb_h);
            outputSerializedData.writeInt32(this.duration);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32((int) this.size);
            outputSerializedData.writeByteArray(this.key);
            outputSerializedData.writeByteArray(this.iv);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageMediaWebPage extends DecryptedMessageMedia {
        public static final int constructor = -452652584;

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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageService extends DecryptedMessage {
        public static final int constructor = 1930838368;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.action = DecryptedMessageAction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.random_id);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessageService_layer8 extends TL_decryptedMessageService {
        public static final int constructor = -1438109059;

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageService, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.random_bytes = inputSerializedData.readByteArray(z);
            this.action = DecryptedMessageAction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessageService, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.random_id);
            outputSerializedData.writeByteArray(this.random_bytes);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessage_layer17 extends TL_decryptedMessage {
        public static final int constructor = 541931640;

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessage, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.ttl = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            this.media = DecryptedMessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessage, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.random_id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessage_layer45 extends TL_decryptedMessage {
        public static final int constructor = 917541342;

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessage, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.random_id = inputSerializedData.readInt64(z);
            this.ttl = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media = DecryptedMessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.reply_to_random_id = inputSerializedData.readInt64(z);
            }
            d0f.i(this.message, this.entities);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessage, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.random_id);
            outputSerializedData.writeInt32(this.ttl);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 512)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeString(this.via_bot_name);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.reply_to_random_id);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_decryptedMessage_layer8 extends TL_decryptedMessage {
        public static final int constructor = 528568095;

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessage, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.random_bytes = inputSerializedData.readByteArray(z);
            this.message = inputSerializedData.readString(z);
            this.media = DecryptedMessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_decryptedMessage, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.random_id);
            outputSerializedData.writeByteArray(this.random_bytes);
            outputSerializedData.writeString(this.message);
            this.media.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_document extends Document {
        public static final int constructor = -1881881384;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ PhotoSize lambda$readParams$0(InputSerializedData inputSerializedData, int i, boolean z) {
            return PhotoSize.TLdeserialize(0L, this.id, 0L, inputSerializedData, i, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ dbd lambda$readParams$1(InputSerializedData inputSerializedData, int i, boolean z) {
            return uoe.a(0L, this.id, inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt64(z);
            final byte b = 1;
            if (TLObject.hasFlag(this.flags, 1)) {
                final byte b2 = 0;
                this.thumbs = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) { // from class: ooe
                    public final /* synthetic */ TLRPC.TL_document b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.Vector.TLDeserializer
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        TLRPC.PhotoSize lambda$readParams$0;
                        dbd lambda$readParams$1;
                        byte b3 = b2;
                        TLRPC.TL_document tL_document = this.b;
                        switch (b3) {
                            case 0:
                                lambda$readParams$0 = tL_document.lambda$readParams$0(inputSerializedData2, i, z2);
                                return lambda$readParams$0;
                            default:
                                lambda$readParams$1 = tL_document.lambda$readParams$1(inputSerializedData2, i, z2);
                                return lambda$readParams$1;
                        }
                    }
                }, z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.video_thumbs = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) { // from class: ooe
                    public final /* synthetic */ TLRPC.TL_document b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.Vector.TLDeserializer
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        TLRPC.PhotoSize lambda$readParams$0;
                        dbd lambda$readParams$1;
                        byte b3 = b;
                        TLRPC.TL_document tL_document = this.b;
                        switch (b3) {
                            case 0:
                                lambda$readParams$0 = tL_document.lambda$readParams$0(inputSerializedData2, i, z2);
                                return lambda$readParams$0;
                            default:
                                lambda$readParams$1 = tL_document.lambda$readParams$1(inputSerializedData2, i, z2);
                                return lambda$readParams$1;
                        }
                    }
                }, z);
            }
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt64(this.size);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.thumbs);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.video_thumbs);
            }
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentAttributeAudio extends jvb {
        public static final int constructor = -1739392570;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.voice = TLObject.hasFlag(readInt32, 1024);
            this.duration = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.performer = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.waveform = inputSerializedData.readByteArray(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1024, this.voice);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32((int) this.duration);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.performer);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeByteArray(this.waveform);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentAttributeAudio_layer45 extends TL_documentAttributeAudio {
        public static final int constructor = -556656416;

        @Override // org.telegram.tgnet.TLRPC.TL_documentAttributeAudio, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.duration = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.performer = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_documentAttributeAudio, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.duration);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.performer);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentAttributeAudio_old extends TL_documentAttributeAudio {
        public static final int constructor = 85215461;

        @Override // org.telegram.tgnet.TLRPC.TL_documentAttributeAudio, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.duration = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_documentAttributeAudio, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.duration);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentAttributeSticker_layer55 extends pvb {
        public static final int constructor = 978674434;

        @Override // pvb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.alt = inputSerializedData.readString(z);
            this.stickerset = q6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // pvb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.alt);
            this.stickerset.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentAttributeSticker_old2 extends pvb {
        public static final int constructor = -1723033470;

        @Override // pvb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.alt = inputSerializedData.readString(z);
        }

        @Override // pvb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.alt);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentAttributeVideo_layer159 extends qvb {
        public static final int constructor = 250621158;

        @Override // qvb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.round_message = TLObject.hasFlag(readInt32, 1);
            this.supports_streaming = TLObject.hasFlag(this.flags, 2);
            this.duration = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override // qvb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.round_message);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.supports_streaming);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt32((int) this.duration);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentAttributeVideo_layer65 extends qvb {
        public static final int constructor = 1494273227;

        @Override // qvb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.duration = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override // qvb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32((int) this.duration);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentEmpty extends Document {
        public static final int constructor = 922273905;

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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentEncrypted extends Document {
        public static final int constructor = 1431655768;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentEncrypted_old extends TL_document {
        public static final int constructor = 1431655766;

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.file_name = inputSerializedData.readString(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            this.key = inputSerializedData.readByteArray(z);
            this.iv = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_document_layer113 extends TL_document {
        public static final int constructor = -1683841855;

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.thumbs = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
            }
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.thumbs);
            }
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_document_layer142 extends TL_document {
        public static final int constructor = 512177195;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ PhotoSize lambda$readParams$0(InputSerializedData inputSerializedData, int i, boolean z) {
            return PhotoSize.TLdeserialize(0L, this.id, 0L, inputSerializedData, i, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ dbd lambda$readParams$1(InputSerializedData inputSerializedData, int i, boolean z) {
            return uoe.a(0L, this.id, inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            final byte b = 1;
            if (TLObject.hasFlag(this.flags, 1)) {
                final byte b2 = 0;
                this.thumbs = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) { // from class: poe
                    public final /* synthetic */ TLRPC.TL_document_layer142 b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.Vector.TLDeserializer
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        TLRPC.PhotoSize lambda$readParams$0;
                        dbd lambda$readParams$1;
                        byte b3 = b2;
                        TLRPC.TL_document_layer142 tL_document_layer142 = this.b;
                        switch (b3) {
                            case 0:
                                lambda$readParams$0 = tL_document_layer142.lambda$readParams$0(inputSerializedData2, i, z2);
                                return lambda$readParams$0;
                            default:
                                lambda$readParams$1 = tL_document_layer142.lambda$readParams$1(inputSerializedData2, i, z2);
                                return lambda$readParams$1;
                        }
                    }
                }, z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.video_thumbs = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) { // from class: poe
                    public final /* synthetic */ TLRPC.TL_document_layer142 b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.Vector.TLDeserializer
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        TLRPC.PhotoSize lambda$readParams$0;
                        dbd lambda$readParams$1;
                        byte b3 = b;
                        TLRPC.TL_document_layer142 tL_document_layer142 = this.b;
                        switch (b3) {
                            case 0:
                                lambda$readParams$0 = tL_document_layer142.lambda$readParams$0(inputSerializedData2, i, z2);
                                return lambda$readParams$0;
                            default:
                                lambda$readParams$1 = tL_document_layer142.lambda$readParams$1(inputSerializedData2, i, z2);
                                return lambda$readParams$1;
                        }
                    }
                }, z);
            }
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.thumbs);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.video_thumbs);
            }
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_document_layer53 extends TL_document {
        public static final int constructor = -106717361;

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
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
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_document_layer82 extends TL_document {
        public static final int constructor = -2027738169;

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            outputSerializedData.writeInt32(0);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_document_layer92 extends TL_document {
        public static final int constructor = 1498631756;

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.file_reference = inputSerializedData.readByteArray(z);
            this.date = inputSerializedData.readInt32(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
            this.attributes = Vector.deserialize(inputSerializedData, new une((byte) 7), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeByteArray(this.file_reference);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.mime_type);
            outputSerializedData.writeInt32((int) this.size);
            this.thumbs.get(0).serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_document_old extends TL_document {
        public static final int constructor = -1627626714;

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.file_name = inputSerializedData.readString(z);
            this.mime_type = inputSerializedData.readString(z);
            this.size = inputSerializedData.readInt32(z);
            this.thumbs.add(PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_document, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_draftMessage_layer165 extends tvb {
        public static final int constructor = -40996577;

        @Override // tvb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.no_webpage = TLObject.hasFlag(readInt32, 2);
            if (TLObject.hasFlag(this.flags, 1)) {
                n5c n5cVar = new n5c();
                n5cVar.flags |= 16;
                n5cVar.reply_to_msg_id = inputSerializedData.readInt32(z);
                this.reply_to = n5cVar;
            }
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            this.date = inputSerializedData.readInt32(z);
        }

        @Override // tvb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                l5c l5cVar = this.reply_to;
                outputSerializedData.writeInt32(l5cVar instanceof n5c ? ((n5c) l5cVar).reply_to_msg_id : 0);
            }
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            outputSerializedData.writeInt32(this.date);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_emojiStatusUntil_layer197 extends swb {
        public static final int constructor = -97474361;

        @Override // swb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.document_id = inputSerializedData.readInt64(z);
            this.until = inputSerializedData.readInt32(z);
            this.flags |= 1;
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChat extends EncryptedChat {
        public static final int constructor = 1643173063;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt64(z);
            this.participant_id = inputSerializedData.readInt64(z);
            this.g_a_or_b = inputSerializedData.readByteArray(z);
            this.key_fingerprint = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt64(this.admin_id);
            outputSerializedData.writeInt64(this.participant_id);
            outputSerializedData.writeByteArray(this.g_a_or_b);
            outputSerializedData.writeInt64(this.key_fingerprint);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChatDiscarded extends EncryptedChat {
        public static final int constructor = 505183301;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.history_deleted = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.history_deleted);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32(this.id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChatDiscarded_layer122 extends TL_encryptedChatDiscarded {
        public static final int constructor = 332848423;

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChatDiscarded, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChatDiscarded, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChatEmpty extends EncryptedChat {
        public static final int constructor = -1417756512;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChatRequested extends EncryptedChat {
        public static final int constructor = 1223809356;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt64(z);
            this.participant_id = inputSerializedData.readInt64(z);
            this.g_a = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt64(this.admin_id);
            outputSerializedData.writeInt64(this.participant_id);
            outputSerializedData.writeByteArray(this.g_a);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChatRequested_layer115 extends EncryptedChat {
        public static final int constructor = -931638658;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
            this.g_a = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
            outputSerializedData.writeByteArray(this.g_a);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChatRequested_layer131 extends TL_encryptedChatRequested {
        public static final int constructor = 1651608194;

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChatRequested, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
            this.g_a = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChatRequested, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.folder_id);
            }
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
            outputSerializedData.writeByteArray(this.g_a);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChatRequested_old extends TL_encryptedChatRequested {
        public static final int constructor = -39213129;

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChatRequested, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
            this.g_a = inputSerializedData.readByteArray(z);
            this.nonce = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChatRequested, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
            outputSerializedData.writeByteArray(this.g_a);
            outputSerializedData.writeByteArray(this.nonce);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChatWaiting extends EncryptedChat {
        public static final int constructor = 1722964307;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt64(z);
            this.participant_id = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt64(this.admin_id);
            outputSerializedData.writeInt64(this.participant_id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChatWaiting_layer131 extends TL_encryptedChatWaiting {
        public static final int constructor = 1006044124;

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChatWaiting, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChatWaiting, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChat_layer131 extends TL_encryptedChat {
        public static final int constructor = -94974410;

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChat, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
            this.g_a_or_b = inputSerializedData.readByteArray(z);
            this.key_fingerprint = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChat, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
            outputSerializedData.writeByteArray(this.g_a_or_b);
            outputSerializedData.writeInt64(this.key_fingerprint);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_encryptedChat_old extends TL_encryptedChat {
        public static final int constructor = 1711395151;

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChat, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.admin_id = inputSerializedData.readInt32(z);
            this.participant_id = inputSerializedData.readInt32(z);
            this.g_a_or_b = inputSerializedData.readByteArray(z);
            this.nonce = inputSerializedData.readByteArray(z);
            this.key_fingerprint = inputSerializedData.readInt64(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_encryptedChat, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeInt32((int) this.admin_id);
            outputSerializedData.writeInt32((int) this.participant_id);
            outputSerializedData.writeByteArray(this.g_a_or_b);
            outputSerializedData.writeByteArray(this.nonce);
            outputSerializedData.writeInt64(this.key_fingerprint);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_exportedNoPaidMessagesToken_layer232 extends sxb {
        public static final int constructor = -816773698;

        @Override // sxb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.token = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.expires = inputSerializedData.readInt32(z);
            }
        }

        @Override // sxb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.url != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.token);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.url);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.expires);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_exportedNoPaidMessagesToken_legacy extends sxb {
        public static final int constructor = -1635682142;

        @Override // sxb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.token = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.url = inputSerializedData.readString(z);
            }
        }

        @Override // sxb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.url != null);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.token);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.url);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_forumTopic_layer147 extends gyb {
        public static final int constructor = 1495324380;

        @Override // gyb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.my = TLObject.hasFlag(readInt32, 2);
            this.closed = TLObject.hasFlag(this.flags, 4);
            this.pinned = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.icon_color = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.icon_emoji_id = inputSerializedData.readInt64(z);
            }
            this.top_message = inputSerializedData.readInt32(z);
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_mentions_count = inputSerializedData.readInt32(z);
            this.unread_reactions_count = inputSerializedData.readInt32(z);
            this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // gyb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.my);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.closed);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.pinned);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeInt32(this.icon_color);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.icon_emoji_id);
            }
            outputSerializedData.writeInt32(this.top_message);
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_mentions_count);
            outputSerializedData.writeInt32(this.unread_reactions_count);
            this.from_id.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_forumTopic_layer215 extends gyb {
        public static final int constructor = 1903173033;

        @Override // gyb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.my = TLObject.hasFlag(readInt32, 2);
            this.closed = TLObject.hasFlag(this.flags, 4);
            this.pinned = TLObject.hasFlag(this.flags, 8);
            this.isShort = TLObject.hasFlag(this.flags, 32);
            this.hidden = TLObject.hasFlag(this.flags, 64);
            this.id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.icon_color = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.icon_emoji_id = inputSerializedData.readInt64(z);
            }
            this.top_message = inputSerializedData.readInt32(z);
            this.read_inbox_max_id = inputSerializedData.readInt32(z);
            this.read_outbox_max_id = inputSerializedData.readInt32(z);
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_mentions_count = inputSerializedData.readInt32(z);
            this.unread_reactions_count = inputSerializedData.readInt32(z);
            this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.draft = svb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // gyb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.my);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.closed);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.pinned);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 32, this.isShort);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 64, this.hidden);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            outputSerializedData.writeInt32(this.id);
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeInt32(this.icon_color);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.icon_emoji_id);
            }
            outputSerializedData.writeInt32(this.top_message);
            outputSerializedData.writeInt32(this.read_inbox_max_id);
            outputSerializedData.writeInt32(this.read_outbox_max_id);
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_mentions_count);
            outputSerializedData.writeInt32(this.unread_reactions_count);
            this.from_id.serializeToStream(outputSerializedData);
            this.notify_settings.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.draft.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_groupCallMessage_layer216 extends vyb implements TLJsonBuilder.Serializable, TLJsonParser.Deserializable {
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
                qe4.g(e, true);
                return null;
            }
        }

        @Override // org.telegram.tgnet.json.TLJsonParser.Deserializable
        public void deserializeFromJson(TLJsonParser tLJsonParser) {
            this.random_id = tLJsonParser.readInt64("random_id", 0L);
            TL_textWithEntities tL_textWithEntities = (TL_textWithEntities) tLJsonParser.readObject("message", new vb((byte) 11));
            this.message = tL_textWithEntities;
            Objects.requireNonNull(tL_textWithEntities);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.random_id = inputSerializedData.readInt64(z);
            this.message = TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_groupCall_layer201 extends dzb {
        public static final int constructor = -839330845;
        private long conference_from_call;

        @Override // dzb, org.telegram.tgnet.TLObject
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

        @Override // dzb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_groupCall_layer201_2 extends dzb {
        public static final int constructor = -711498484;

        @Override // dzb, org.telegram.tgnet.TLObject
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

        @Override // dzb, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_help_premiumPromo_layer140 extends hkd {
        public static final int constructor = -533328101;

        @Override // hkd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.status_text = inputSerializedData.readString(z);
            this.status_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            this.video_sections = Vector.deserializeString(inputSerializedData, z);
            this.videos = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
            this.currency = inputSerializedData.readString(z);
            this.monthly_amount = inputSerializedData.readInt64(z);
        }

        @Override // hkd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.status_text);
            Vector.serialize(outputSerializedData, this.status_entities);
            Vector.serializeString(outputSerializedData, this.video_sections);
            Vector.serialize(outputSerializedData, this.videos);
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.monthly_amount);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_help_premiumPromo_layer144 extends hkd {
        public static final int constructor = -1974518743;

        @Override // hkd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.status_text = inputSerializedData.readString(z);
            this.status_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            this.video_sections = Vector.deserializeString(inputSerializedData, z);
            this.videos = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
            this.currency = inputSerializedData.readString(z);
            this.monthly_amount = inputSerializedData.readInt64(z);
            this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        }

        @Override // hkd, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_inputMessagesFilterPhotoVideoDocuments extends qic {
        public static final int constructor = -648121413;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageActionCreatedBroadcastList extends gac {
        public static final int constructor = 1431655767;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageActionGiftCode_layer167 extends mbc {
        public static final int constructor = -758129906;

        @Override // mbc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_giveaway = TLObject.hasFlag(readInt32, 1);
            this.unclaimed = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.boost_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.days = inputSerializedData.readInt32(z) * 30;
            this.slug = inputSerializedData.readString(z);
        }

        @Override // mbc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageActionGiftCode_layer189 extends mbc {
        public static final int constructor = 1737240073;

        @Override // mbc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_giveaway = TLObject.hasFlag(readInt32, 1);
            this.unclaimed = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.boost_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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

        @Override // mbc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageActionLoginUnknownLocation extends gac {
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageActionPhoneNumberRequest extends gac {
        public static final int constructor = 29007925;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageActionStarGift_layer211 extends hdc {
        public static final int constructor = 1192749220;

        @Override // hdc, org.telegram.tgnet.TLObject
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
            this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.message = TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
                this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.saved_id = inputSerializedData.readInt64(z);
            }
        }

        @Override // hdc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageActionTTLChange extends gac {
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageActionUserJoined extends gac {
        public static final int constructor = 1431655760;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageActionUserUpdatedPhoto extends gac {
        public static final int constructor = 1431655761;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.newUserPhoto = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.newUserPhoto.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageEncryptedAction extends gac {
        public static final int constructor = 1431655927;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.encryptedAction = DecryptedMessageAction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.encryptedAction.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageEntityBlockquote_layer180 extends iec {
        public static final int constructor = 34469328;

        @Override // iec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.offset = inputSerializedData.readInt32(z);
            this.length = inputSerializedData.readInt32(z);
        }

        @Override // iec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.offset);
            outputSerializedData.writeInt32(this.length);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageEntityMentionName_layer131 extends wec {
        public static final int constructor = 892193368;

        @Override // wec, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.offset = inputSerializedData.readInt32(z);
            this.length = inputSerializedData.readInt32(z);
            this.user_id = inputSerializedData.readInt32(z);
        }

        @Override // wec, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.offset);
            outputSerializedData.writeInt32(this.length);
            outputSerializedData.writeInt32((int) this.user_id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageForwarded_old extends TL_messageForwarded_old2 {
        public static final int constructor = 99903492;

        @Override // org.telegram.tgnet.TLRPC.TL_messageForwarded_old2, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            kfc kfcVar = new kfc();
            this.fwd_from = kfcVar;
            kfcVar.from_id = new wnc();
            this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
            jfc jfcVar = this.fwd_from;
            jfcVar.flags |= 1;
            jfcVar.date = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.out = inputSerializedData.readBool(z);
            this.unread = inputSerializedData.readBool(z);
            this.flags |= 772;
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageForwarded_old2 extends fac {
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
            kfc kfcVar = new kfc();
            this.fwd_from = kfcVar;
            kfcVar.from_id = new wnc();
            this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
            jfc jfcVar = this.fwd_from;
            jfcVar.flags |= 1;
            jfcVar.date = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            this.flags |= 772;
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageFwdHeader_layer112 extends kfc {
        public static final int constructor = -332168592;

        @Override // kfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                wnc wncVar = new wnc();
                this.from_id = wncVar;
                wncVar.user_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.from_name = inputSerializedData.readString(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                snc sncVar = new snc();
                this.from_id = sncVar;
                sncVar.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // kfc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageFwdHeader_layer118 extends kfc {
        public static final int constructor = 893020267;

        @Override // kfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                wnc wncVar = new wnc();
                this.from_id = wncVar;
                wncVar.user_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.from_name = inputSerializedData.readString(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                snc sncVar = new snc();
                this.from_id = sncVar;
                sncVar.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.psa_type = inputSerializedData.readString(z);
            }
        }

        @Override // kfc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageFwdHeader_layer68 extends kfc {
        public static final int constructor = -947462709;

        @Override // kfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                snc sncVar = new snc();
                this.from_id = sncVar;
                sncVar.user_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                snc sncVar2 = new snc();
                this.from_id = sncVar2;
                sncVar2.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
        }

        @Override // kfc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageFwdHeader_layer72 extends kfc {
        public static final int constructor = -85986132;

        @Override // kfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                wnc wncVar = new wnc();
                this.from_id = wncVar;
                wncVar.user_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                snc sncVar = new snc();
                this.from_id = sncVar;
                sncVar.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
        }

        @Override // kfc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageFwdHeader_layer96 extends kfc {
        public static final int constructor = 1436466797;

        @Override // kfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                wnc wncVar = new wnc();
                this.from_id = wncVar;
                wncVar.user_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                snc sncVar = new snc();
                this.from_id = sncVar;
                sncVar.channel_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.channel_post = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.post_author = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.saved_from_msg_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // kfc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaAudio_layer45 extends rfc {
        public static final int constructor = -961117440;

        @Override // rfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            Document tL_document;
            Audio TLdeserialize = Audio.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLdeserialize == null) {
                return;
            }
            if (TLdeserialize instanceof TL_audioEncrypted) {
                tL_document = new TL_documentEncrypted();
                tL_document.key = TLdeserialize.key;
                tL_document.iv = TLdeserialize.iv;
            } else {
                tL_document = new TL_document();
            }
            tL_document.file_reference = new byte[0];
            tL_document.id = TLdeserialize.id;
            tL_document.access_hash = TLdeserialize.access_hash;
            tL_document.date = TLdeserialize.date;
            String str = TLdeserialize.mime_type;
            if (str == null) {
                str = "audio/ogg";
            }
            tL_document.mime_type = str;
            tL_document.size = TLdeserialize.size;
            TL_photoSizeEmpty tL_photoSizeEmpty = new TL_photoSizeEmpty();
            tL_photoSizeEmpty.type = "s";
            tL_document.thumbs.add(tL_photoSizeEmpty);
            tL_document.dc_id = TLdeserialize.dc_id;
            TL_documentAttributeAudio tL_documentAttributeAudio = new TL_documentAttributeAudio();
            tL_documentAttributeAudio.duration = TLdeserialize.duration;
            tL_documentAttributeAudio.voice = true;
            tL_document.attributes.add(tL_documentAttributeAudio);
            this.flags = 3;
            this.document = tL_document;
            this.captionLegacy = "";
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaDocument_layer197_2 extends rfc {
        public static final int constructor = -608307692;

        @Override // rfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.nopremium = TLObject.hasFlag(readInt32, 8);
            this.spoiler = TLObject.hasFlag(this.flags, 16);
            this.video = TLObject.hasFlag(this.flags, 64);
            this.round = TLObject.hasFlag(this.flags, 128);
            this.voice = TLObject.hasFlag(this.flags, 256);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.alt_documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.video_cover = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.ttl_seconds = inputSerializedData.readInt32(z);
            }
        }

        @Override // rfc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 8, this.nopremium);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.spoiler);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.video);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.round);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 256, this.voice);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                Vector.serialize(outputSerializedData, this.alt_documents);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.video_cover.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.ttl_seconds);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaDocument_layer68 extends rfc {
        public static final int constructor = -203411800;

        @Override // rfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.captionLegacy = inputSerializedData.readString(z);
        }

        @Override // rfc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.document.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.captionLegacy);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaDocument_layer74 extends rfc {
        public static final int constructor = 2084836563;

        @Override // rfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            } else {
                this.document = new TL_documentEmpty();
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.captionLegacy = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.ttl_seconds = inputSerializedData.readInt32(z);
            }
        }

        @Override // rfc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaDocument_old extends rfc {
        public static final int constructor = 802824708;

        @Override // rfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // rfc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.document.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaInvoice extends mfc {
        public static final int constructor = -156940077;
        public ocd webPhoto;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.shipping_address_requested = TLObject.hasFlag(readInt32, 2);
            this.test = TLObject.hasFlag(this.flags, 8);
            this.title = inputSerializedData.readString(z);
            this.description = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.webPhoto = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.receipt_msg_id = inputSerializedData.readInt32(z);
            }
            this.currency = inputSerializedData.readString(z);
            this.total_amount = inputSerializedData.readInt64(z);
            this.start_param = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.extended_media.clear();
                this.extended_media.add(gfc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.shipping_address_requested);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 8, this.test);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.description);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.webPhoto.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.receipt_msg_id);
            }
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.total_amount);
            outputSerializedData.writeString(this.start_param);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.extended_media.get(0).serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaInvoice_layer145 extends TL_messageMediaInvoice {
        public static final int constructor = -2074799289;
        public ocd photo;

        @Override // org.telegram.tgnet.TLRPC.TL_messageMediaInvoice, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.shipping_address_requested = TLObject.hasFlag(readInt32, 2);
            this.test = TLObject.hasFlag(this.flags, 8);
            this.title = inputSerializedData.readString(z);
            this.description = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.photo = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.receipt_msg_id = inputSerializedData.readInt32(z);
            }
            this.currency = inputSerializedData.readString(z);
            this.total_amount = inputSerializedData.readInt64(z);
            this.start_param = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_messageMediaInvoice, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.shipping_address_requested);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 8, this.test);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.description);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.receipt_msg_id);
            }
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.total_amount);
            outputSerializedData.writeString(this.start_param);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaPhoto_layer68 extends fgc {
        public static final int constructor = 1032643901;

        @Override // fgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.captionLegacy = inputSerializedData.readString(z);
        }

        @Override // fgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.photo.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.captionLegacy);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaPhoto_layer74 extends fgc {
        public static final int constructor = -1256047857;

        @Override // fgc, org.telegram.tgnet.TLObject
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

        @Override // fgc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaPhoto_old extends fgc {
        public static final int constructor = -926655958;

        @Override // fgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // fgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.photo.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaStory_layer162 extends mfc {
        public static final int constructor = -877523576;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.via_mention = TLObject.hasFlag(readInt32, 2);
            this.user_id = inputSerializedData.readInt64(z);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.storyItem = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            wnc wncVar = new wnc();
            this.peer = wncVar;
            wncVar.user_id = this.user_id;
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            e0d e0dVar = this.storyItem;
            int i = this.flags;
            if (e0dVar != null) {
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaUnsupported_old extends lgc {
        public static final int constructor = 694364726;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.bytes = inputSerializedData.readByteArray(z);
        }

        @Override // lgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaVenue_layer71 extends mfc {
        public static final int constructor = 2031269663;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaVideo_layer45 extends rfc {
        public static final int constructor = 1540298357;

        @Override // rfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            lvd.c(this, Video.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z), inputSerializedData.readString(z));
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaVideo_old extends rfc {
        public static final int constructor = -1563278704;

        @Override // rfc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            lvd.c(this, Video.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z), "");
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaWidget_layer233 extends qgc {
        public static final int constructor = -1473134793;

        @Override // qgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.is_copy = TLObject.hasFlag(readInt32, 1);
            this.can_query = TLObject.hasFlag(this.flags, 2);
            this.background_query = TLObject.hasFlag(this.flags, 4);
            this.width = inputSerializedData.readInt32(z);
            this.height = inputSerializedData.readInt32(z);
            this.payload = inputSerializedData.readByteArray(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.public_data = new String(inputSerializedData.readByteArray(z), StandardCharsets.UTF_8);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.chat_data = new String(inputSerializedData.readByteArray(z), StandardCharsets.UTF_8);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.widget_id = inputSerializedData.readInt64(z);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageMediaWidget_old extends qgc {
        public static final int constructor = -1209173235;

        @Override // qgc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.width = inputSerializedData.readInt32(z);
            this.height = inputSerializedData.readInt32(z);
            this.payload = inputSerializedData.readByteArray(z);
        }

        @Override // qgc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.width);
            outputSerializedData.writeInt32(this.height);
            outputSerializedData.writeByteArray(this.payload);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messagePeerReaction_layer137 extends rgc {
        public static final int constructor = -1826077446;
        public long user_id;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.user_id = inputSerializedData.readInt64(z);
            vqc vqcVar = new vqc();
            this.reaction = vqcVar;
            vqcVar.emoticon = inputSerializedData.readString(z);
            wnc wncVar = new wnc();
            this.peer_id = wncVar;
            wncVar.user_id = this.user_id;
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.user_id);
            qqc qqcVar = this.reaction;
            if (qqcVar instanceof vqc) {
                outputSerializedData.writeString(((vqc) qqcVar).emoticon);
            } else {
                outputSerializedData.writeString("");
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageReactions_layer137 extends ahc {
        public static final int constructor = -1199954735;

        @Override // ahc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.min = TLObject.hasFlag(readInt32, 1);
            this.results = Vector.deserialize(inputSerializedData, new une((byte) 11), z);
        }

        @Override // ahc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.min);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            Vector.serialize(outputSerializedData, this.results);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageReactor_old extends ehc {
        public static final int constructor = -285158328;

        @Override // ehc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.top = TLObject.hasFlag(readInt32, 1);
            this.my = TLObject.hasFlag(this.flags, 2);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.count = inputSerializedData.readInt32(z);
        }

        @Override // ehc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.top);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.my);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.count);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageReplyHeader_layer165_2 extends jhc {
        public static final int constructor = 1029445267;

        @Override // jhc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.reply_to_scheduled = TLObject.hasFlag(readInt32, 4);
            this.forum_topic = TLObject.hasFlag(this.flags, 8);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.reply_to_peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.reply_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.reply_to_top_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.quote_text = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.quote_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
        }

        @Override // jhc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageService_old extends whc {
        public static final int constructor = -1618124613;

        @Override // whc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.out = inputSerializedData.readBool(z);
            this.unread = inputSerializedData.readBool(z);
            this.flags |= 256;
            this.date = inputSerializedData.readInt32(z);
            this.action = gac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // whc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messageService_old2 extends whc {
        public static final int constructor = 495384334;

        @Override // whc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.action = gac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.flags |= 256;
        }

        @Override // whc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_layer104 extends thc {
        public static final int constructor = 1157215293;

        @Override // thc, org.telegram.tgnet.TLObject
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
                wnc wncVar = new wnc();
                this.from_id = wncVar;
                wncVar.user_id = inputSerializedData.readInt32(z);
            }
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.flags |= 16;
                jhcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null) {
                    this.ttl = TLdeserialize.ttl_seconds;
                }
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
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

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_layer117 extends thc {
        public static final int constructor = 1160515173;

        @Override // thc, org.telegram.tgnet.TLObject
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
                wnc wncVar = new wnc();
                this.from_id = wncVar;
                wncVar.user_id = inputSerializedData.readInt32(z);
            }
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            byte b = 4;
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.flags |= 16;
                jhcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null) {
                    this.ttl = TLdeserialize.ttl_seconds;
                }
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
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
                this.restriction_reason = Vector.deserialize(inputSerializedData, new une(b), z);
            }
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_layer47 extends thc {
        public static final int constructor = -913120932;

        @Override // thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                wnc wncVar = new wnc();
                this.from_id = wncVar;
                wncVar.user_id = inputSerializedData.readInt32(z);
            }
            bnc a = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = a;
            if (this.from_id == null) {
                this.from_id = a;
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = new kfc();
                bnc a2 = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (a2 != null) {
                    jfc jfcVar = this.fwd_from;
                    jfcVar.from_id = a2;
                    jfcVar.flags |= 1;
                }
                this.fwd_from.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.flags |= 16;
                jhcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new vfc();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
                bnc bncVar = this.fwd_from.from_id;
                if (bncVar != null) {
                    bncVar.serializeToStream(outputSerializedData);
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_layer68 extends thc {
        public static final int constructor = -1063525281;

        @Override // thc, org.telegram.tgnet.TLObject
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
                wnc wncVar = new wnc();
                this.from_id = wncVar;
                wncVar.user_id = inputSerializedData.readInt32(z);
            }
            bnc a = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = a;
            if (this.from_id == null) {
                this.from_id = a;
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.flags |= 16;
                jhcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new vfc();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.edit_date = inputSerializedData.readInt32(z);
            }
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_layer72 extends thc {
        public static final int constructor = -1864508399;

        @Override // thc, org.telegram.tgnet.TLObject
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
                wnc wncVar = new wnc();
                this.from_id = wncVar;
                wncVar.user_id = inputSerializedData.readInt32(z);
            }
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.flags |= 16;
                jhcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null) {
                    this.ttl = TLdeserialize.ttl_seconds;
                }
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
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

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_old extends thc {
        public static final int constructor = 585853626;

        @Override // thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.out = inputSerializedData.readBool(z);
            this.unread = inputSerializedData.readBool(z);
            this.flags |= 768;
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize == null || TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                return;
            }
            this.message = this.media.captionLegacy;
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_old2 extends thc {
        public static final int constructor = 1450613171;

        @Override // thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize == null || TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                return;
            }
            this.message = this.media.captionLegacy;
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_old3 extends thc {
        public static final int constructor = -1481959023;

        @Override // thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                kfc kfcVar = new kfc();
                this.fwd_from = kfcVar;
                kfcVar.from_id = new wnc();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                jfc jfcVar = this.fwd_from;
                jfcVar.flags |= 1;
                jfcVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.flags |= 16;
                jhcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize == null || TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                return;
            }
            this.message = this.media.captionLegacy;
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_old4 extends thc {
        public static final int constructor = -1023016155;

        @Override // thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                kfc kfcVar = new kfc();
                this.fwd_from = kfcVar;
                kfcVar.from_id = new wnc();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                jfc jfcVar = this.fwd_from;
                jfcVar.flags |= 1;
                jfcVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.flags |= 16;
                jhcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_old5 extends thc {
        public static final int constructor = -260565816;

        @Override // thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                kfc kfcVar = new kfc();
                this.fwd_from = kfcVar;
                kfcVar.from_id = new wnc();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                jfc jfcVar = this.fwd_from;
                jfcVar.flags |= 1;
                jfcVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.flags |= 16;
                jhcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_old6 extends thc {
        public static final int constructor = 736885382;

        @Override // thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 256;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                kfc kfcVar = new kfc();
                this.fwd_from = kfcVar;
                kfcVar.from_id = new wnc();
                this.fwd_from.from_id.user_id = inputSerializedData.readInt32(z);
                jfc jfcVar = this.fwd_from;
                jfcVar.flags |= 1;
                jfcVar.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.flags |= 16;
                jhcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new vfc();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_old7 extends thc {
        public static final int constructor = 1537633299;

        @Override // thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 256)) {
                wnc wncVar = new wnc();
                this.from_id = wncVar;
                wncVar.user_id = inputSerializedData.readInt32(z);
            }
            bnc a = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = a;
            if (this.from_id == null) {
                this.from_id = a;
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fwd_from = new kfc();
                bnc a2 = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (a2 != null) {
                    jfc jfcVar = this.fwd_from;
                    jfcVar.from_id = a2;
                    jfcVar.flags |= 1;
                }
                this.fwd_from.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.flags |= 16;
                jhcVar.reply_to_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 512)) {
                mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.media = TLdeserialize;
                if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                    this.message = this.media.captionLegacy;
                }
            } else {
                this.media = new vfc();
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_markup = ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.views = inputSerializedData.readInt32(z);
            }
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
                bnc bncVar = this.fwd_from.from_id;
                if (bncVar != null) {
                    bncVar.serializeToStream(outputSerializedData);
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_secret extends thc {
        public static final int constructor = 1431655930;

        @Override // thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.ttl = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.reply_to_random_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.grouped_id = inputSerializedData.readInt64(z);
            }
            d0f.i(this.message, this.entities);
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_secret_layer72 extends thc {
        public static final int constructor = 1431655929;

        @Override // thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.ttl = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.via_bot_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                jhc jhcVar = new jhc();
                this.reply_to = jhcVar;
                jhcVar.reply_to_random_id = inputSerializedData.readInt64(z);
            }
            d0f.i(this.message, this.entities);
        }

        @Override // thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_message_secret_old extends TL_message_secret {
        public static final int constructor = 1431655928;

        @Override // org.telegram.tgnet.TLRPC.TL_message_secret, thc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) | 768;
            this.flags = readInt32;
            this.unread = TLObject.hasFlag(readInt32, 1);
            this.out = TLObject.hasFlag(this.flags, 2);
            this.mentioned = TLObject.hasFlag(this.flags, 16);
            this.media_unread = TLObject.hasFlag(this.flags, 32);
            this.id = inputSerializedData.readInt32(z);
            this.ttl = inputSerializedData.readInt32(z);
            wnc wncVar = new wnc();
            this.from_id = wncVar;
            wncVar.user_id = inputSerializedData.readInt32(z);
            this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            mfc TLdeserialize = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.media = TLdeserialize;
            if (TLdeserialize != null && !TextUtils.isEmpty(TLdeserialize.captionLegacy)) {
                this.message = this.media.captionLegacy;
            }
            d0f.i(this.message, this.entities);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_message_secret, thc, org.telegram.tgnet.TLObject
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
            kvd.c(this, outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messages_getStatsURL extends TLMethod<ozc> {
        public static final int constructor = -2127811866;
        public boolean dark;
        public int flags;
        public String params;
        public h4c peer;

        @Override // org.telegram.tgnet.TLMethod
        public ozc deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return (ozc) TLObject.TLdeserialize("statsURL", 1202287072 != i ? null : new ozc(), inputSerializedData, i, z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messages_messageEmpty extends TLObject {
        public static final int constructor = 1062078024;

        public static TL_messages_messageEmpty TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_messages_messageEmpty) TLObject.TLdeserialize((Class<TL_messages_messageEmpty>) TL_messages_messageEmpty.class, 1062078024 != i ? null : new TL_messages_messageEmpty(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messages_webViewResult extends TLObject {
        public static final int constructor = -1428220517;
        public pmb result;
        public ArrayList<s8d> users = new ArrayList<>();

        public static TL_messages_webViewResult TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_messages_webViewResult) TLObject.TLdeserialize((Class<TL_messages_webViewResult>) TL_messages_webViewResult.class, -1428220517 != i ? null : new TL_messages_webViewResult(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.result = pmb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.result.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_payments_giveawayInfoResults_layer186 extends gqd {
        public static final int constructor = 13456752;

        @Override // gqd, org.telegram.tgnet.TLObject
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

        @Override // gqd, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_peerNotifySettingsEmpty_layer77 extends knc {
        public static final int constructor = 1889961234;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_peerNotifySettings_layer77 extends lnc {
        public static final int constructor = -1697798976;
        private String sound;

        @Override // lnc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.show_previews = TLObject.hasFlag(readInt32, 1);
            this.silent = TLObject.hasFlag(this.flags, 2);
            this.mute_until = inputSerializedData.readInt32(z);
            this.sound = inputSerializedData.readString(z);
        }

        @Override // lnc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photo extends Photo {
        public static final int constructor = -82216347;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ PhotoSize lambda$readParams$0(InputSerializedData inputSerializedData, int i, boolean z) {
            return PhotoSize.TLdeserialize(this.id, 0L, 0L, inputSerializedData, i, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ dbd lambda$readParams$1(InputSerializedData inputSerializedData, int i, boolean z) {
            return uoe.a(this.id, 0L, inputSerializedData, i, z);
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
            this.sizes = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) { // from class: qoe
                public final /* synthetic */ TLRPC.TL_photo b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.Vector.TLDeserializer
                public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                    TLRPC.PhotoSize lambda$readParams$0;
                    dbd lambda$readParams$1;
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
                this.video_sizes = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer(this) { // from class: qoe
                    public final /* synthetic */ TLRPC.TL_photo b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.Vector.TLDeserializer
                    public final Object deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                        TLRPC.PhotoSize lambda$readParams$0;
                        dbd lambda$readParams$1;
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photoCachedSize extends PhotoSize {
        public static final int constructor = 35527382;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.bytes = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photoCachedSize_layer127 extends TL_photoCachedSize {
        public static final int constructor = -374917894;

        @Override // org.telegram.tgnet.TLRPC.TL_photoCachedSize, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.bytes = inputSerializedData.readByteArray(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_photoCachedSize, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photoPathSize extends PhotoSize {
        public static final int constructor = -668906175;
        public Path svgPath;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            byte[] readByteArray = inputSerializedData.readByteArray(z);
            this.bytes = readByteArray;
            this.h = 512;
            this.w = 512;
            this.svgPath = jjb.b(jjb.a(readByteArray));
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photoSize extends PhotoSize {
        public static final int constructor = 1976012384;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32(this.size);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photoSizeEmpty extends PhotoSize {
        public static final int constructor = 236446268;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photoSizeProgressive extends PhotoSize {
        public static final int constructor = -96535659;
        public ArrayList<Integer> sizes = new ArrayList<>();

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            ArrayList<Integer> deserializeInt = Vector.deserializeInt(inputSerializedData, z);
            this.sizes = deserializeInt;
            if (deserializeInt.isEmpty()) {
                return;
            }
            this.size = ((Integer) c50.g(1, this.sizes)).intValue();
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            Vector.serializeInt(outputSerializedData, this.sizes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photoSizeProgressive_layer127 extends TL_photoSizeProgressive {
        public static final int constructor = 1520986705;

        @Override // org.telegram.tgnet.TLRPC.TL_photoSizeProgressive, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            ArrayList<Integer> deserializeInt = Vector.deserializeInt(inputSerializedData, z);
            this.sizes = deserializeInt;
            if (deserializeInt.isEmpty()) {
                return;
            }
            this.size = ((Integer) c50.g(1, this.sizes)).intValue();
        }

        @Override // org.telegram.tgnet.TLRPC.TL_photoSizeProgressive, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            Vector.serializeInt(outputSerializedData, this.sizes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photoSize_layer127 extends TL_photoSize {
        public static final int constructor = 2009052699;

        @Override // org.telegram.tgnet.TLRPC.TL_photoSize, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_photoSize, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32(this.size);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photoStrippedSize extends PhotoSize {
        public static final int constructor = -525288402;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.bytes = inputSerializedData.readByteArray(z);
            this.h = 50;
            this.w = 50;
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
            outputSerializedData.writeByteArray(this.bytes);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photo_layer55 extends TL_photo {
        public static final int constructor = -840088834;

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photo_old extends TL_photo {
        public static final int constructor = 582313809;

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.caption = inputSerializedData.readString(z);
            this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_photo_old2 extends TL_photo {
        public static final int constructor = -1014792074;

        @Override // org.telegram.tgnet.TLRPC.TL_photo, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.user_id = inputSerializedData.readInt32(z);
            this.date = inputSerializedData.readInt32(z);
            this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.sizes = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_pollAnswerVoters_layer223 extends voc {
        public static final int constructor = 997055186;

        @Override // voc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.chosen = TLObject.hasFlag(readInt32, 1);
            this.correct = TLObject.hasFlag(this.flags, 2);
            this.option = inputSerializedData.readByteArray(z);
            this.voters = inputSerializedData.readInt32(z);
        }

        @Override // voc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.chosen);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.correct);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeByteArray(this.option);
            outputSerializedData.writeInt32(this.voters);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_poll_layer223 extends hpc {
        public static final int constructor = 1484026161;

        @Override // hpc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.closed = TLObject.hasFlag(readInt32, 1);
            this.public_voters = TLObject.hasFlag(this.flags, 2);
            this.multiple_choice = TLObject.hasFlag(this.flags, 4);
            this.open_answers = TLObject.hasFlag(this.flags, 64);
            this.revoting_disabled = TLObject.hasFlag(this.flags, 128);
            this.shuffle_answers = TLObject.hasFlag(this.flags, 256);
            this.hide_results_until_close = TLObject.hasFlag(this.flags, 512);
            this.quiz = TLObject.hasFlag(this.flags, 8);
            this.question = TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.answers = Vector.deserialize(inputSerializedData, new v8f((byte) 7), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.close_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.close_date = inputSerializedData.readInt32(z);
            }
        }

        @Override // hpc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            int flag = TLObject.setFlag(this.flags, 1, this.closed);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.public_voters);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.multiple_choice);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.quiz);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 64, this.open_answers);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 128, this.revoting_disabled);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 256, this.shuffle_answers);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 512, this.hide_results_until_close);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            this.question.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.answers);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.close_period);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.close_date);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_poll_toDelete extends hpc {
        public static final int constructor = -1351325818;

        @Override // hpc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.closed = TLObject.hasFlag(readInt32, 1);
            this.public_voters = TLObject.hasFlag(this.flags, 2);
            this.multiple_choice = TLObject.hasFlag(this.flags, 4);
            this.quiz = TLObject.hasFlag(this.flags, 8);
            TL_textWithEntities tL_textWithEntities = new TL_textWithEntities();
            this.question = tL_textWithEntities;
            tL_textWithEntities.text = inputSerializedData.readString(z);
            this.answers = Vector.deserialize(inputSerializedData, new v8f((byte) 7), z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.close_date = inputSerializedData.readInt32(z);
            }
        }

        @Override // hpc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.id);
            int flag = TLObject.setFlag(this.flags, 1, this.closed);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.public_voters);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.multiple_choice);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.quiz);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            TL_textWithEntities tL_textWithEntities = this.question;
            outputSerializedData.writeString(tL_textWithEntities == null ? "" : tL_textWithEntities.text);
            Vector.serialize(outputSerializedData, this.answers);
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.close_date);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_reactionCount_layer144 extends sqc {
        public static final int constructor = 1873957073;

        @Override // sqc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.reaction = qqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.count = inputSerializedData.readInt32(z);
        }

        @Override // sqc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            this.reaction.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.count);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_replyInlineMarkup extends ReplyMarkup {
        public static final int constructor = -1297000592;
        public ArrayList<TL_keyboard.KeyboardInlineButtonRow> rows = new ArrayList<>();

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.force_reply = TLObject.hasFlag(readInt32, 32);
            this.rows = Vector.deserialize(inputSerializedData, new une((byte) 12), z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.force_reply);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            Vector.serialize(outputSerializedData, this.rows);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_replyInlineMarkup_layer228 extends TL_replyInlineMarkup {
        public static final int constructor = 1218642516;

        @Override // org.telegram.tgnet.TLRPC.TL_replyInlineMarkup, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.rows = Vector.deserialize(inputSerializedData, new une((byte) 12), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_replyInlineMarkup, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            Vector.serialize(outputSerializedData, this.rows);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_replyInlineMarkup_layer228_old extends TL_replyInlineMarkup {
        public static final int constructor = 1492647094;

        @Override // org.telegram.tgnet.TLRPC.TL_replyInlineMarkup, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.force_reply = TLObject.hasFlag(readInt32, 32);
            this.rows = Vector.deserialize(inputSerializedData, new une((byte) 12), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_replyInlineMarkup, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.force_reply);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            Vector.serialize(outputSerializedData, this.rows);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_replyKeyboardForceReply extends ReplyMarkup {
        public static final int constructor = -2035021048;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.single_use = TLObject.hasFlag(readInt32, 2);
            this.selective = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.placeholder = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.single_use);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.selective);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.placeholder);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_replyKeyboardForceReply_layer129 extends TL_replyKeyboardForceReply {
        public static final int constructor = -200242528;

        @Override // org.telegram.tgnet.TLRPC.TL_replyKeyboardForceReply, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.single_use = TLObject.hasFlag(readInt32, 2);
            this.selective = TLObject.hasFlag(this.flags, 4);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_replyKeyboardForceReply, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.single_use);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.selective);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_replyKeyboardHide extends ReplyMarkup {
        public static final int constructor = -1606526075;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.selective = TLObject.hasFlag(readInt32, 4);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 4, this.selective);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_replyKeyboardMarkup extends ReplyMarkup {
        public static final int constructor = -2049074735;
        public ArrayList<g9c> rows = new ArrayList<>();

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.resize = TLObject.hasFlag(readInt32, 1);
            this.single_use = TLObject.hasFlag(this.flags, 2);
            this.selective = TLObject.hasFlag(this.flags, 4);
            this.is_persistent = TLObject.hasFlag(this.flags, 16);
            this.force_reply = TLObject.hasFlag(this.flags, 32);
            this.rows = Vector.deserialize(inputSerializedData, new une((byte) 13), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.placeholder = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.resize);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.single_use);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.selective);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.is_persistent);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.force_reply);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            Vector.serialize(outputSerializedData, this.rows);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.placeholder);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_replyKeyboardMarkup_layer129 extends TL_replyKeyboardMarkup {
        public static final int constructor = 889353612;

        @Override // org.telegram.tgnet.TLRPC.TL_replyKeyboardMarkup, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.resize = TLObject.hasFlag(readInt32, 1);
            this.single_use = TLObject.hasFlag(this.flags, 2);
            this.selective = TLObject.hasFlag(this.flags, 4);
            this.rows = Vector.deserialize(inputSerializedData, new une((byte) 13), z);
        }

        @Override // org.telegram.tgnet.TLRPC.TL_replyKeyboardMarkup, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.resize);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.single_use);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.selective);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            Vector.serialize(outputSerializedData, this.rows);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_requestPeerTypeBroadcast extends RequestPeerType {
        public static final int constructor = 865857388;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = Boolean.valueOf(TLObject.hasFlag(readInt32, 1));
            if (TLObject.hasFlag(this.flags, 8)) {
                this.has_username = Boolean.valueOf(inputSerializedData.readBool(z));
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.user_admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.bot_admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int i = this.flags;
            Boolean bool = this.creator;
            int flag = TLObject.setFlag(i, 1, bool != null && bool.booleanValue());
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.user_admin_rights != null);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.bot_admin_rights != null);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.has_username != null);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            Boolean bool2 = this.has_username;
            if (bool2 != null) {
                outputSerializedData.writeBool(bool2.booleanValue());
            }
            jqb jqbVar = this.user_admin_rights;
            if (jqbVar != null) {
                jqbVar.serializeToStream(outputSerializedData);
            }
            jqb jqbVar2 = this.bot_admin_rights;
            if (jqbVar2 != null) {
                jqbVar2.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_requestPeerTypeChat extends RequestPeerType {
        public static final int constructor = -906990053;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.bot_participant = Boolean.valueOf(TLObject.hasFlag(readInt32, 32));
            this.creator = Boolean.valueOf(TLObject.hasFlag(this.flags, 1));
            if (TLObject.hasFlag(this.flags, 8)) {
                this.has_username = Boolean.valueOf(inputSerializedData.readBool(z));
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.forum = Boolean.valueOf(inputSerializedData.readBool(z));
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.user_admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.bot_admin_rights = jqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int i = this.flags;
            Boolean bool = this.creator;
            boolean z = false;
            int flag = TLObject.setFlag(i, 1, bool != null && bool.booleanValue());
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.user_admin_rights != null);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.bot_admin_rights != null);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.has_username != null);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.forum != null);
            this.flags = flag5;
            Boolean bool2 = this.bot_participant;
            if (bool2 != null && bool2.booleanValue()) {
                z = true;
            }
            int flag6 = TLObject.setFlag(flag5, 32, z);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            Boolean bool3 = this.has_username;
            if (bool3 != null) {
                outputSerializedData.writeBool(bool3.booleanValue());
            }
            Boolean bool4 = this.forum;
            if (bool4 != null) {
                outputSerializedData.writeBool(bool4.booleanValue());
            }
            jqb jqbVar = this.user_admin_rights;
            if (jqbVar != null) {
                jqbVar.serializeToStream(outputSerializedData);
            }
            jqb jqbVar2 = this.bot_admin_rights;
            if (jqbVar2 != null) {
                jqbVar2.serializeToStream(outputSerializedData);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_requestPeerTypeCreateBot extends RequestPeerType {
        public static final int constructor = 1048699000;
        public boolean bot_managed;
        public String suggested_name;
        public String suggested_username;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.bot_managed = TLObject.hasFlag(readInt32, 1);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.suggested_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.suggested_username = inputSerializedData.readString(z);
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.bot_managed);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.suggested_name != null);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.suggested_username != null);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.suggested_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.suggested_username);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_requestPeerTypeUser extends RequestPeerType {
        public static final int constructor = 1597737472;
        public Boolean bot;
        public Boolean premium;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.bot = Boolean.valueOf(inputSerializedData.readBool(z));
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.premium = Boolean.valueOf(inputSerializedData.readBool(z));
            }
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 1, this.bot != null);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.premium != null);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            Boolean bool = this.bot;
            if (bool != null) {
                outputSerializedData.writeBool(bool.booleanValue());
            }
            Boolean bool2 = this.premium;
            if (bool2 != null) {
                outputSerializedData.writeBool(bool2.booleanValue());
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_stickerSet_layer121 extends yzc {
        public static final int constructor = -290164953;

        @Override // yzc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            PhotoSize TLdeserialize;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.archived = TLObject.hasFlag(readInt32, 2);
            this.official = TLObject.hasFlag(this.flags, 4);
            this.masks = TLObject.hasFlag(this.flags, 8);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.installed_date = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.short_name = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 16) && (TLdeserialize = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z)) != null) {
                this.thumbs.add(TLdeserialize);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.thumb_dc_id = inputSerializedData.readInt32(z);
            }
            this.count = inputSerializedData.readInt32(z);
            this.hash = inputSerializedData.readInt32(z);
        }

        @Override // yzc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.archived);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.official);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.masks);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.installed_date);
            }
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.short_name);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.thumbs.get(0).serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.thumb_dc_id);
            }
            outputSerializedData.writeInt32(this.count);
            outputSerializedData.writeInt32(this.hash);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_stickerSet_layer126 extends yzc {
        public static final int constructor = 1088567208;

        @Override // yzc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.archived = TLObject.hasFlag(readInt32, 2);
            this.official = TLObject.hasFlag(this.flags, 4);
            byte b = 8;
            this.masks = TLObject.hasFlag(this.flags, 8);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.installed_date = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.short_name = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.thumbs = Vector.deserialize(inputSerializedData, new une(b), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.thumb_dc_id = inputSerializedData.readInt32(z);
            }
            this.count = inputSerializedData.readInt32(z);
            this.hash = inputSerializedData.readInt32(z);
        }

        @Override // yzc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.archived);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.official);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.masks);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.installed_date);
            }
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.short_name);
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.thumbs);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.thumb_dc_id);
            }
            outputSerializedData.writeInt32(this.count);
            outputSerializedData.writeInt32(this.hash);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_stickerSet_layer75 extends yzc {
        public static final int constructor = -852477119;

        @Override // yzc, org.telegram.tgnet.TLObject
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

        @Override // yzc, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_stickerSet_layer97 extends yzc {
        public static final int constructor = 1787870391;

        @Override // yzc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            PhotoSize TLdeserialize;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.archived = TLObject.hasFlag(readInt32, 2);
            this.official = TLObject.hasFlag(this.flags, 4);
            this.masks = TLObject.hasFlag(this.flags, 8);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.installed_date = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt64(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.short_name = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 16) && (TLdeserialize = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z)) != null) {
                this.thumbs.add(TLdeserialize);
            }
            this.count = inputSerializedData.readInt32(z);
            this.hash = inputSerializedData.readInt32(z);
        }

        @Override // yzc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.archived);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.official);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 8, this.masks);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.installed_date);
            }
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.access_hash);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.short_name);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.thumbs.get(0).serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeInt32(this.count);
            outputSerializedData.writeInt32(this.hash);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_textWithEntities extends TLObject implements TLJsonBuilder.Serializable, TLJsonParser.Deserializable {
        public static final int constructor = 1964978502;
        public static final String constructorName = "textWithEntities";
        public String text = "";
        public ArrayList<fec> entities = new ArrayList<>();

        public static TL_textWithEntities TLJsonDeserialize(TLJsonParser tLJsonParser) {
            if (!TextUtils.equals(tLJsonParser.readString("_"), constructorName)) {
                return null;
            }
            try {
                TL_textWithEntities tL_textWithEntities = new TL_textWithEntities();
                tL_textWithEntities.deserializeFromJson(tLJsonParser);
                return tL_textWithEntities;
            } catch (Exception e) {
                qe4.g(e, true);
                return null;
            }
        }

        public static TL_textWithEntities TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (TL_textWithEntities) TLObject.TLdeserialize((Class<TL_textWithEntities>) TL_textWithEntities.class, 1964978502 != i ? null : new TL_textWithEntities(), inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.json.TLJsonParser.Deserializable
        public void deserializeFromJson(TLJsonParser tLJsonParser) {
            this.text = tLJsonParser.readString("text");
            ArrayList<fec> readVector = tLJsonParser.readVector("entities", new vb((byte) 12));
            this.entities = readVector;
            d0f.i(this.text, readVector);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TL_textWithEntities)) {
                return (obj instanceof String) && this.entities.isEmpty() && TextUtils.equals(this.text, (String) obj);
            }
            TL_textWithEntities tL_textWithEntities = (TL_textWithEntities) obj;
            return TextUtils.equals(this.text, tL_textWithEntities.text) && cw6.N(this.entities, tL_textWithEntities.entities);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.text = inputSerializedData.readString(z);
            ArrayList<fec> deserialize = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
            this.entities = deserialize;
            d0f.i(this.text, deserialize);
        }

        @Override // org.telegram.tgnet.json.TLJsonBuilder.Serializable
        public void serializeToJson(TLJsonBuilder tLJsonBuilder) {
            tLJsonBuilder.writeString("_", constructorName);
            tLJsonBuilder.writeString("text", this.text);
            tLJsonBuilder.writeVector("entities", this.entities);
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.text);
            Vector.serialize(outputSerializedData, this.entities);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_themeSettings_layer131 extends e1d {
        public static final int constructor = -1676371894;

        @Override // e1d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32;
            int readInt322;
            this.flags = inputSerializedData.readInt32(z);
            this.base_theme = dlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.accent_color = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1) && (readInt322 = inputSerializedData.readInt32(z)) != 0) {
                this.message_colors.add(Integer.valueOf(readInt322));
            }
            if (TLObject.hasFlag(this.flags, 1) && (readInt32 = inputSerializedData.readInt32(z)) != 0) {
                this.message_colors.add(0, Integer.valueOf(readInt32));
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.wallpaper = ibd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // e1d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt32(this.flags);
            this.base_theme.serializeToStream(outputSerializedData);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userContact_old extends TL_userContact_old2 {
        public static final int constructor = -218397927;

        @Override // org.telegram.tgnet.TLRPC.TL_userContact_old2, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userContact_old2 extends s8d {
        public static final int constructor = -894214632;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userDeleted_old2 extends s8d {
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userForeign_old extends TL_userForeign_old2 {
        public static final int constructor = 1377093789;

        @Override // org.telegram.tgnet.TLRPC.TL_userForeign_old2, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userForeign_old2 extends s8d {
        public static final int constructor = 123533224;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userFull_layer101 extends u8d {
        public static final int constructor = 1951750604;
        public TL_contacts_link_layer101 link;

        @Override // u8d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.link = TL_contacts_link_layer101.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = qlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // u8d, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userFull_layer123 extends u8d {
        public static final int constructor = -302941166;

        @Override // u8d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.has_scheduled = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.video_calls_available = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.settings = nnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = qlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.folder_id = inputSerializedData.readInt32(z);
            }
        }

        @Override // u8d, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userFull_layer131 extends u8d {
        public static final int constructor = 328899191;

        @Override // u8d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.has_scheduled = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.video_calls_available = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.settings = nnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = qlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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

        @Override // u8d, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userFull_layer134 extends u8d {
        public static final int constructor = -694681851;

        @Override // u8d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.has_scheduled = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
            this.video_calls_available = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.settings = nnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = qlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.theme = jbi.a(inputSerializedData.readString(z));
            }
        }

        @Override // u8d, org.telegram.tgnet.TLObject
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
            dtb dtbVar = this.theme;
            String str = dtbVar instanceof etb ? ((etb) dtbVar).emoticon : null;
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userFull_layer98 extends u8d {
        public static final int constructor = -1901811583;
        public TL_contacts_link_layer101 link;

        @Override // u8d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.blocked = TLObject.hasFlag(readInt32, 1);
            this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
            this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
            this.can_pin_message = TLObject.hasFlag(this.flags, 128);
            this.user = s8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.about = inputSerializedData.readString(z);
            }
            this.link = TL_contacts_link_layer101.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.profile_photo = Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.bot_info = qlb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.pinned_msg_id = inputSerializedData.readInt32(z);
            }
            this.common_chats_count = inputSerializedData.readInt32(z);
        }

        @Override // u8d, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userProfilePhoto_layer115 extends r9d {
        public static final int constructor = -321430132;

        @Override // r9d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // r9d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.photo_id);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.dc_id);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userProfilePhoto_layer126 extends r9d {
        public static final int constructor = 1775479590;

        @Override // r9d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_video = TLObject.hasFlag(readInt32, 1);
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // r9d, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userProfilePhoto_layer127 extends r9d {
        public static final int constructor = -865771401;

        @Override // r9d, org.telegram.tgnet.TLObject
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
                    this.strippedBitmap = new BitmapDrawable(sq5.B("b", this.stripped_thumb));
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            this.dc_id = inputSerializedData.readInt32(z);
        }

        @Override // r9d, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userProfilePhoto_layer97 extends r9d {
        public static final int constructor = -715532088;

        @Override // r9d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_id = inputSerializedData.readInt64(z);
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // r9d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeInt64(this.photo_id);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userProfilePhoto_old extends r9d {
        public static final int constructor = -1727196013;

        @Override // r9d, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.photo_small = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.photo_big = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // r9d, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.photo_small.serializeToStream(outputSerializedData);
            this.photo_big.serializeToStream(outputSerializedData);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userRequest_old extends TL_userRequest_old2 {
        public static final int constructor = 585682608;

        @Override // org.telegram.tgnet.TLRPC.TL_userRequest_old2, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userRequest_old2 extends s8d {
        public static final int constructor = -640891665;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.access_hash = inputSerializedData.readInt64(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userSelf_old extends TL_userSelf_old3 {
        public static final int constructor = 1912944108;
        private boolean inactive;

        @Override // org.telegram.tgnet.TLRPC.TL_userSelf_old3, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userSelf_old3 extends s8d {
        public static final int constructor = 476112392;

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt32(z);
            this.first_name = inputSerializedData.readString(z);
            this.last_name = inputSerializedData.readString(z);
            this.username = inputSerializedData.readString(z);
            this.phone = inputSerializedData.readString(z);
            this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_user_layer166 extends ead {
        public static final int constructor = -346018011;

        @Override // ead, org.telegram.tgnet.TLObject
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
            byte b = 4;
            this.close_friend = TLObject.hasFlag(this.flags2, 4);
            this.stories_hidden = TLObject.hasFlag(this.flags2, 8);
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
                this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.bot_info_version = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.restriction_reason = Vector.deserialize(inputSerializedData, new une(b), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
                this.bot_inline_placeholder = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
                this.lang_code = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
                this.emoji_status = rwb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 1)) {
                this.usernames = Vector.deserialize(inputSerializedData, new une((byte) 5), z);
            }
            try {
                if (TLObject.hasFlag(this.flags2, 32)) {
                    grc grcVar = new grc();
                    this.stories_max_id = grcVar;
                    grcVar.flags |= 2;
                    grcVar.max_id = inputSerializedData.readInt32(z);
                }
            } catch (Throwable th) {
                qe4.g(th, true);
            }
            if (TLObject.hasFlag(this.flags2, 128)) {
                fnc fncVar = new fnc();
                this.color = fncVar;
                fncVar.flags |= 1;
                fncVar.color = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                dnc dncVar = this.color;
                if (dncVar == null) {
                    dncVar = new fnc();
                    this.color = dncVar;
                }
                dncVar.background_emoji_id = inputSerializedData.readInt64(z);
            }
        }

        @Override // ead, org.telegram.tgnet.TLObject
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
                grc grcVar = this.stories_max_id;
                outputSerializedData.writeInt32(grcVar == null ? 0 : grcVar.max_id);
            }
            if (TLObject.hasFlag(this.flags2, 128)) {
                outputSerializedData.writeInt32(this.color.color);
            }
            if (TLObject.hasFlag(this.flags2, 64)) {
                outputSerializedData.writeInt64(this.color.background_emoji_id);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_user_layer185 extends ead {
        public static final int constructor = 1340722400;

        @Override // ead, org.telegram.tgnet.TLObject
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
            byte b = 4;
            this.close_friend = TLObject.hasFlag(this.flags2, 4);
            this.stories_hidden = TLObject.hasFlag(this.flags2, 8);
            this.stories_unavailable = TLObject.hasFlag(this.flags2, 16);
            this.contact_require_premium = TLObject.hasFlag(this.flags2, 1024);
            this.bot_business = TLObject.hasFlag(this.flags2, 2048);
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
                this.photo = q9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.status = t9d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
                this.bot_info_version = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.restriction_reason = Vector.deserialize(inputSerializedData, new une(b), z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
                this.bot_inline_placeholder = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
                this.lang_code = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
                this.emoji_status = rwb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 1)) {
                this.usernames = Vector.deserialize(inputSerializedData, new une((byte) 5), z);
            }
            try {
                if (TLObject.hasFlag(this.flags2, 32)) {
                    grc grcVar = new grc();
                    this.stories_max_id = grcVar;
                    grcVar.flags |= 2;
                    grcVar.max_id = inputSerializedData.readInt32(z);
                }
            } catch (Throwable th) {
                qe4.g(th, true);
            }
            if (TLObject.hasFlag(this.flags2, 256)) {
                this.color = dnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, 512)) {
                this.profile_color = dnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags2, TLObject.FLAG_12)) {
                this.bot_active_users = inputSerializedData.readInt32(z);
            }
        }

        @Override // ead, org.telegram.tgnet.TLObject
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
            int flag23 = TLObject.setFlag(flag22, 1024, this.contact_require_premium);
            this.flags2 = flag23;
            int flag24 = TLObject.setFlag(flag23, 2048, this.bot_business);
            this.flags2 = flag24;
            outputSerializedData.writeInt32(flag24);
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
                grc grcVar = this.stories_max_id;
                outputSerializedData.writeInt32(grcVar == null ? 0 : grcVar.max_id);
            }
            if (TLObject.hasFlag(this.flags2, 256)) {
                dnc dncVar = this.color;
                if (dncVar == null) {
                    dncVar = new fnc();
                    this.color = dncVar;
                }
                dncVar.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags2, 512)) {
                dnc dncVar2 = this.profile_color;
                if (dncVar2 == null) {
                    dncVar2 = new fnc();
                    this.profile_color = dncVar2;
                }
                dncVar2.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags2, TLObject.FLAG_12)) {
                outputSerializedData.writeInt32(this.bot_active_users);
            }
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
            this.thumb = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_videoSize_layer115 extends ebd {
        public static final int constructor = 1130084743;

        @Override // ebd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.type = inputSerializedData.readString(z);
            this.location = FileLocation.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
            this.size = inputSerializedData.readInt32(z);
        }

        @Override // ebd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            outputSerializedData.writeString(this.type);
            this.location.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
            outputSerializedData.writeInt32(this.size);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_videoSize_layer127 extends ebd {
        public static final int constructor = -399391402;

        @Override // ebd, org.telegram.tgnet.TLObject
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

        @Override // ebd, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
            this.thumb = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
            this.thumb = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
            this.thumb = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
            this.thumb = PhotoSize.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_wallPaper_layer94 extends mbd {
        public static final int constructor = -263220756;

        @Override // mbd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.creator = TLObject.hasFlag(readInt32, 1);
            this.isDefault = TLObject.hasFlag(this.flags, 2);
            this.access_hash = inputSerializedData.readInt64(z);
            this.slug = inputSerializedData.readString(z);
            this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override // mbd, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_webPageAttributeStarGiftAuction_layer219 extends wcd {
        public static final int constructor = 55150251;

        @Override // wcd, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.end_date = inputSerializedData.readInt32(z);
            this.center_color = inputSerializedData.readInt32(z);
            this.edge_color = inputSerializedData.readInt32(z);
            this.text_color = inputSerializedData.readInt32(z);
        }

        @Override // wcd, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            this.gift.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.end_date);
            outputSerializedData.writeInt32(this.center_color);
            outputSerializedData.writeInt32(this.edge_color);
            outputSerializedData.writeInt32(this.text_color);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_webPageUrlPending extends tcd {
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_webPage_layer107 extends edd {
        public static final int constructor = -94051982;

        @Override // edd, org.telegram.tgnet.TLObject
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
                this.document = Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                ArrayList deserialize = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
                bdd bddVar = new bdd();
                bddVar.documents.addAll(deserialize);
                this.attributes.add(bddVar);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.cached_page = vjc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override // edd, org.telegram.tgnet.TLObject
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
        public PhotoSize thumb;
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

    public static <T extends TLObject> T deserialize(T t, InputSerializedData inputSerializedData, boolean z) {
        t.readParams(inputSerializedData, z);
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static jqb mergeAdminRights(TL_channelAdminRights_layer92 tL_channelAdminRights_layer92) {
        if (tL_channelAdminRights_layer92 == null) {
            return null;
        }
        jqb jqbVar = new jqb();
        jqbVar.change_info = tL_channelAdminRights_layer92.change_info;
        jqbVar.post_messages = tL_channelAdminRights_layer92.post_messages;
        jqbVar.edit_messages = tL_channelAdminRights_layer92.edit_messages;
        jqbVar.delete_messages = tL_channelAdminRights_layer92.delete_messages;
        jqbVar.ban_users = tL_channelAdminRights_layer92.ban_users;
        jqbVar.invite_users = tL_channelAdminRights_layer92.invite_users;
        jqbVar.pin_messages = tL_channelAdminRights_layer92.pin_messages;
        jqbVar.add_admins = tL_channelAdminRights_layer92.add_admins;
        return jqbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TL_chatBannedRights mergeBannedRights(TL_channelBannedRights_layer92 tL_channelBannedRights_layer92) {
        if (tL_channelBannedRights_layer92 == null) {
            return null;
        }
        TL_chatBannedRights tL_chatBannedRights = new TL_chatBannedRights();
        tL_chatBannedRights.view_messages = tL_channelBannedRights_layer92.view_messages;
        tL_chatBannedRights.send_messages = tL_channelBannedRights_layer92.send_messages;
        boolean z = tL_channelBannedRights_layer92.send_media;
        tL_chatBannedRights.send_media = z;
        tL_chatBannedRights.send_stickers = tL_channelBannedRights_layer92.send_stickers;
        tL_chatBannedRights.send_gifs = tL_channelBannedRights_layer92.send_gifs;
        tL_chatBannedRights.send_games = tL_channelBannedRights_layer92.send_games;
        tL_chatBannedRights.send_inline = tL_channelBannedRights_layer92.send_inline;
        tL_chatBannedRights.embed_links = tL_channelBannedRights_layer92.embed_links;
        tL_chatBannedRights.send_polls = z;
        tL_chatBannedRights.change_info = true;
        tL_chatBannedRights.invite_users = true;
        tL_chatBannedRights.pin_messages = true;
        tL_chatBannedRights.until_date = tL_channelBannedRights_layer92.until_date;
        return tL_chatBannedRights;
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messages_sendEncryptedMultiMedia extends TLMethod<xod> {
        public static final int constructor = -892679478;
        public ArrayList<TL_decryptedMessage> messages = new ArrayList<>();
        public ArrayList<f1c> files = new ArrayList<>();

        @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
        public String getName() {
            return "messages.sendEncryptedMultiMedia";
        }

        @Override // org.telegram.tgnet.TLMethod
        public xod deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return xod.a(inputSerializedData, i, z);
        }

        @Override // org.telegram.tgnet.TLObject
        public void freeResources() {
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messages_sendMedia extends TLMethod<g8d> {
        public static final int constructor = 1471117002;
        public long allow_paid_stars;
        public boolean background;
        public boolean clear_draft;
        public long effect;
        public ArrayList<fec> entities = new ArrayList<>();
        public long ephemeralReceiverBotId;
        public int flags;
        public boolean invert_media;
        public v2c media;
        public String message;
        public boolean noforwards;
        public h4c peer;
        public i5c quick_reply_shortcut;
        public long random_id;
        public ReplyMarkup reply_markup;
        public l5c reply_to;
        public int schedule_date;
        public int schedule_repeat_period;
        public h4c send_as;
        public boolean silent;
        public b1d suggested_post;
        public boolean transcribed;
        public ArrayList<z1d> transcription_timestamps;
        public boolean update_stickersets_order;

        @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
        public String getName() {
            return "messages.sendMedia";
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            if (this.ephemeralReceiverBotId != 0) {
                this.peer = new p4c();
            }
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 32, this.silent);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.background);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.clear_draft);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_14, this.noforwards);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32768, this.update_stickersets_order);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 65536, this.invert_media);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_22, this.suggested_post != null);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 33554432, this.transcribed);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 67108864, this.transcription_timestamps != null);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.reply_to.serializeToStream(outputSerializedData);
            }
            this.media.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 67108864)) {
                Vector.serialize(outputSerializedData, this.transcription_timestamps);
            }
            outputSerializedData.writeInt64(this.random_id);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.schedule_date);
            }
            if (TLObject.hasFlag(this.flags, 16777216)) {
                outputSerializedData.writeInt32(this.schedule_repeat_period);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.send_as.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.quick_reply_shortcut.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                outputSerializedData.writeInt64(this.effect);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
                outputSerializedData.writeInt64(this.allow_paid_stars);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
                this.suggested_post.serializeToStream(outputSerializedData);
            }
        }

        @Override // org.telegram.tgnet.TLMethod
        public g8d deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return g8d.a(inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_messages_sendMessage extends TLMethod<g8d> {
        public static final int constructor = -17526942;
        public boolean allow_paid_floodskip;
        public long allow_paid_stars;
        public boolean background;
        public boolean clear_draft;
        public long effect;
        public ArrayList<fec> entities = new ArrayList<>();
        public long ephemeralReceiverBotId;
        public int flags;
        public boolean invert_media;
        public String message;
        public boolean no_webpage;
        public boolean noforwards;
        public h4c peer;
        public i5c quick_reply_shortcut;
        public long random_id;
        public ReplyMarkup reply_markup;
        public l5c reply_to;
        public w5c rich_message;
        public int schedule_date;
        public int schedule_repeat_period;
        public h4c send_as;
        public boolean silent;
        public b1d suggested_post;
        public boolean update_stickersets_order;

        @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
        public String getName() {
            return "messages.sendMessage";
        }

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            if (this.ephemeralReceiverBotId != 0) {
                this.peer = new p4c();
            }
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 32, this.silent);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.background);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 128, this.clear_draft);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_14, this.noforwards);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32768, this.update_stickersets_order);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 65536, this.invert_media);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_19, this.allow_paid_floodskip);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_22, this.suggested_post != null);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_23, this.rich_message != null);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.reply_to.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeString(this.message);
            outputSerializedData.writeInt64(this.random_id);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeInt32(this.schedule_date);
            }
            if (TLObject.hasFlag(this.flags, 16777216)) {
                outputSerializedData.writeInt32(this.schedule_repeat_period);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
                this.send_as.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.quick_reply_shortcut.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 262144)) {
                outputSerializedData.writeInt64(this.effect);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
                outputSerializedData.writeInt64(this.allow_paid_stars);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
                this.suggested_post.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
                this.rich_message.serializeToStream(outputSerializedData);
            }
        }

        @Override // org.telegram.tgnet.TLMethod
        public g8d deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return g8d.a(inputSerializedData, i, z);
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_documentAttributeSticker_old extends pvb {
        public static final int constructor = -83208409;

        @Override // pvb, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // pvb, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_sendMessageUploadAudioAction_old extends kvc {
        public static final int constructor = -424899985;

        @Override // kvc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // kvc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_sendMessageUploadDocumentAction_old extends lvc {
        public static final int constructor = -1884362354;

        @Override // lvc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // lvc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_sendMessageUploadPhotoAction_old extends mvc {
        public static final int constructor = -1727382502;

        @Override // mvc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // mvc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_sendMessageUploadRoundAction_layer66 extends nvc {
        public static final int constructor = -1150187996;

        @Override // nvc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // nvc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_sendMessageUploadVideoAction_old extends ovc {
        public static final int constructor = -1845219337;

        @Override // ovc, org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // ovc, org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class TL_userStatusHidden extends t9d {
        public static final int constructor = -813865807;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
        }

        @Override // org.telegram.tgnet.TLObject
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static abstract class PhotoSize extends TLObject {
        public byte[] bytes;
        public int gradientBottomColor;
        public int gradientTopColor;
        public int h;
        public FileLocation location;
        public int size;
        public String type;
        public int w;

        public static PhotoSize TLdeserialize(long j, long j2, long j3, InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_photoPathSize;
            switch (i) {
                case TL_photoPathSize.constructor /* -668906175 */:
                    tL_photoPathSize = new TL_photoPathSize();
                    break;
                case TL_photoStrippedSize.constructor /* -525288402 */:
                    tL_photoPathSize = new TL_photoStrippedSize();
                    break;
                case TL_photoCachedSize_layer127.constructor /* -374917894 */:
                    tL_photoPathSize = new TL_photoCachedSize_layer127();
                    break;
                case TL_photoSizeProgressive.constructor /* -96535659 */:
                    tL_photoPathSize = new TL_photoSizeProgressive();
                    break;
                case TL_photoCachedSize.constructor /* 35527382 */:
                    tL_photoPathSize = new TL_photoCachedSize();
                    break;
                case TL_photoSizeEmpty.constructor /* 236446268 */:
                    tL_photoPathSize = new TL_photoSizeEmpty();
                    break;
                case TL_photoSizeProgressive_layer127.constructor /* 1520986705 */:
                    tL_photoPathSize = new TL_photoSizeProgressive_layer127();
                    break;
                case TL_photoSize.constructor /* 1976012384 */:
                    tL_photoPathSize = new TL_photoSize();
                    break;
                case TL_photoSize_layer127.constructor /* 2009052699 */:
                    tL_photoPathSize = new TL_photoSize_layer127();
                    break;
                default:
                    tL_photoPathSize = null;
                    break;
            }
            PhotoSize photoSize = (PhotoSize) TLObject.TLdeserialize((Class<TLObject>) PhotoSize.class, tL_photoPathSize, inputSerializedData, i, z);
            if (photoSize != null && photoSize.location == null) {
                if (TextUtils.isEmpty(photoSize.type) || (j == 0 && j2 == 0 && j3 == 0)) {
                    photoSize.location = new TL_fileLocationUnavailable();
                } else {
                    TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TL_fileLocationToBeDeprecated();
                    photoSize.location = tL_fileLocationToBeDeprecated;
                    if (j != 0) {
                        tL_fileLocationToBeDeprecated.volume_id = -j;
                        tL_fileLocationToBeDeprecated.local_id = photoSize.type.charAt(0);
                        return photoSize;
                    }
                    if (j2 != 0) {
                        tL_fileLocationToBeDeprecated.volume_id = -j2;
                        tL_fileLocationToBeDeprecated.local_id = photoSize.type.charAt(0) + 1000;
                        return photoSize;
                    }
                    if (j3 != 0) {
                        tL_fileLocationToBeDeprecated.volume_id = -j3;
                        tL_fileLocationToBeDeprecated.local_id = photoSize.type.charAt(0) + 2000;
                        return photoSize;
                    }
                }
            }
            return photoSize;
        }

        public static PhotoSize TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLdeserialize(0L, 0L, 0L, inputSerializedData, i, z);
        }
    }
}
