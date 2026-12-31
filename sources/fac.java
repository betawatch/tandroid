// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class fac extends TLObject {
    public gac action;
    public int date;
    public int destroyTime;
    public long destroyTimeMillis;
    public long dialog_id;
    public int edit_date;
    public boolean edit_hide;
    public long effect;
    public int ephemeralAnchorMsgId;
    public long ephemeralReceiverBotId;
    public long errorAllowedPriceStars;
    public long errorNewPriceStars;
    public int expire_date;
    public uxb factcheck;
    public int flags;
    public int flags2;
    public int forwards;
    public int from_boosts_applied;
    public bnc from_id;
    public String from_rank;
    public boolean from_scheduled;
    public jfc fwd_from;
    public long grouped_id;
    public bnc guestchat_via_from;
    public int id;
    public boolean invert_media;
    public boolean isThreadMessage;
    public int layer;
    public boolean legacy;
    public mfc media;
    public boolean media_unread;
    public boolean mentioned;
    public String message;
    public boolean noforwards;
    public boolean offline;
    public String originalLanguage;
    public boolean out;
    public long paid_message_stars;
    public boolean paid_suggested_post_stars;
    public boolean paid_suggested_post_ton;
    public HashMap<String, String> params;
    public bnc peer_id;
    public boolean pinned;
    public SparseArray<String> pollMediaAttachPaths;
    public boolean post;
    public String post_author;
    public boolean preTranscriptionLayout;
    public boolean premiumEffectWasPlayed;
    public i5c quick_reply_shortcut;
    public int quick_reply_shortcut_id;
    public long random_id;
    public ygc reactions;
    public boolean reactions_are_possible;
    public int realId;
    public fhc replies;
    public fac replyMessage;
    public e0d replyStory;
    public TLRPC.ReplyMarkup reply_markup;
    public ihc reply_to;
    public int report_delivery_until_date;
    public int reqId;
    public trc rich_message;
    public bnc saved_peer_id;
    public int schedule_repeat_period;
    public int seq_in;
    public int seq_out;
    public boolean silent;
    public b1d suggested_post;
    public boolean summarizedOpen;
    public TLRPC.TL_textWithEntities summaryText;
    public String summary_from_language;
    public boolean transcribed;
    public ArrayList<z1d> transcription_timestamps;
    public ccf translatedPoll;
    public trc translatedRichMessage;
    public String translatedSummaryLanguage;
    public TLRPC.TL_textWithEntities translatedSummaryText;
    public TLRPC.TL_textWithEntities translatedText;
    public String translatedToLanguage;
    public TLRPC.TL_textWithEntities translatedVoiceTranscription;
    public int ttl;
    public int ttl_period;
    public boolean unread;
    public long via_bot_id;
    public String via_bot_name;
    public long via_business_bot_id;
    public String videoSpeechLanguage;
    public boolean video_processing_pending;
    public int views;
    public String voiceTranscription;
    public boolean voiceTranscriptionExpanded;
    public boolean voiceTranscriptionFinal;
    public boolean voiceTranscriptionForce;
    public long voiceTranscriptionId;
    public boolean voiceTranscriptionLocal;
    public boolean voiceTranscriptionOpen;
    public boolean voiceTranscriptionRated;
    public int[] voiceTranscriptionWords;
    public boolean welcomeTemplateFirst;
    public boolean with_my_score;
    public ArrayList<fec> entities = new ArrayList<>();
    public ArrayList<rrc> restriction_reason = new ArrayList<>();
    public int send_state = 0;
    public int fwd_msg_id = 0;
    public String attachPath = "";
    public int local_id = 0;
    public int stickerVerified = 1;
    public int translatedUntranslatedStart = -1;

    public static fac TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        fac vhcVar;
        byte b = 1;
        switch (i) {
            case -2082087340:
                vhcVar = new vhc();
                break;
            case -2049520670:
                vhcVar = new aic();
                break;
            case -1868117372:
                vhcVar = new uhc();
                break;
            case TLRPC.TL_message_layer72.constructor /* -1864508399 */:
                vhcVar = new TLRPC.TL_message_layer72();
                break;
            case -1808510398:
                vhcVar = new hic();
                break;
            case -1779470549:
                vhcVar = new oic();
                break;
            case -1761756183:
                vhcVar = new iic();
                break;
            case -1743401272:
                vhcVar = new kic();
                break;
            case -1665888023:
                vhcVar = new mic();
                break;
            case -1642487306:
                vhcVar = new xhc((byte) 0);
                break;
            case TLRPC.TL_messageService_old.constructor /* -1618124613 */:
                vhcVar = new TLRPC.TL_messageService_old();
                break;
            case TLRPC.TL_messageForwarded_old2.constructor /* -1553471722 */:
                vhcVar = new TLRPC.TL_messageForwarded_old2();
                break;
            case -1502839044:
                vhcVar = new eic();
                break;
            case TLRPC.TL_message_old3.constructor /* -1481959023 */:
                vhcVar = new TLRPC.TL_message_old3();
                break;
            case -1188071729:
                vhcVar = new lic();
                break;
            case -1125940270:
                vhcVar = new zhc();
                break;
            case -1109353426:
                vhcVar = new gic();
                break;
            case -1066691065:
                vhcVar = new xhc((byte) 4);
                break;
            case TLRPC.TL_message_layer68.constructor /* -1063525281 */:
                vhcVar = new TLRPC.TL_message_layer68();
                break;
            case TLRPC.TL_message_old4.constructor /* -1023016155 */:
                vhcVar = new TLRPC.TL_message_old4();
                break;
            case TLRPC.TL_message_layer47.constructor /* -913120932 */:
                vhcVar = new TLRPC.TL_message_layer47();
                break;
            case -741178048:
                vhcVar = new xhc((byte) 3);
                break;
            case -356721331:
                vhcVar = new jic();
                break;
            case TLRPC.TL_message_old5.constructor /* -260565816 */:
                vhcVar = new TLRPC.TL_message_old5();
                break;
            case thc.constructor /* -117332866 */:
                vhcVar = new thc();
                break;
            case TLRPC.TL_messageForwarded_old.constructor /* 99903492 */:
                vhcVar = new TLRPC.TL_messageForwarded_old();
                break;
            case TLRPC.TL_messageService_old2.constructor /* 495384334 */:
                vhcVar = new TLRPC.TL_messageService_old2();
                break;
            case 508332649:
                vhcVar = new dic();
                break;
            case TLRPC.TL_message_old.constructor /* 585853626 */:
                vhcVar = new TLRPC.TL_message_old();
                break;
            case 592953125:
                vhcVar = new fic();
                break;
            case 678405636:
                vhcVar = new xhc(b);
                break;
            case 721967202:
                vhcVar = new xhc((byte) 2);
                break;
            case TLRPC.TL_message_old6.constructor /* 736885382 */:
                vhcVar = new TLRPC.TL_message_old6();
                break;
            case 940666592:
                vhcVar = new bic();
                break;
            case 988112002:
                vhcVar = new nic();
                break;
            case TLRPC.TL_message_layer104.constructor /* 1157215293 */:
                vhcVar = new TLRPC.TL_message_layer104();
                break;
            case TLRPC.TL_message_layer117.constructor /* 1160515173 */:
                vhcVar = new TLRPC.TL_message_layer117();
                break;
            case TLRPC.TL_message_secret_old.constructor /* 1431655928 */:
                vhcVar = new TLRPC.TL_message_secret_old();
                break;
            case TLRPC.TL_message_secret_layer72.constructor /* 1431655929 */:
                vhcVar = new TLRPC.TL_message_secret_layer72();
                break;
            case TLRPC.TL_message_secret.constructor /* 1431655930 */:
                vhcVar = new TLRPC.TL_message_secret();
                break;
            case TLRPC.TL_message_old2.constructor /* 1450613171 */:
                vhcVar = new TLRPC.TL_message_old2();
                break;
            case 1487813065:
                vhcVar = new yhc();
                break;
            case TLRPC.TL_message_old7.constructor /* 1537633299 */:
                vhcVar = new TLRPC.TL_message_old7();
                break;
            case 1979759059:
                vhcVar = new pic();
                vhcVar.preTranscriptionLayout = true;
                break;
            case 1992213009:
                vhcVar = new cic();
                break;
            case whc.constructor /* 2055212554 */:
                vhcVar = new whc();
                break;
            default:
                vhcVar = null;
                break;
        }
        fac facVar = (fac) TLObject.TLdeserialize("Message", vhcVar, inputSerializedData, i, z);
        if (facVar != null) {
            if ((facVar instanceof uhc) && (facVar.flags & 1) == 0) {
                facVar.peer_id = new wnc();
            }
            if (facVar.from_id == null) {
                if (facVar.id < 0 && facVar.random_id == 0) {
                    facVar.from_id = new wnc();
                    return facVar;
                }
                facVar.from_id = facVar.peer_id;
            }
        }
        return facVar;
    }
}
