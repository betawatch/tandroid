// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class a9c extends TLObject {
    public b9c action;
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
    public mvb factcheck;
    public int flags;
    public int flags2;
    public int forwards;
    public int from_boosts_applied;
    public ylc from_id;
    public String from_rank;
    public boolean from_scheduled;
    public cec fwd_from;
    public long grouped_id;
    public ylc guestchat_via_from;
    public int id;
    public boolean invert_media;
    public boolean isThreadMessage;
    public int layer;
    public boolean legacy;
    public fec media;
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
    public ylc peer_id;
    public boolean pinned;
    public SparseArray<String> pollMediaAttachPaths;
    public boolean post;
    public String post_author;
    public boolean preTranscriptionLayout;
    public boolean premiumEffectWasPlayed;
    public s3c quick_reply_shortcut;
    public int quick_reply_shortcut_id;
    public long random_id;
    public sfc reactions;
    public boolean reactions_are_possible;
    public int realId;
    public xfc replies;
    public a9c replyMessage;
    public i0d replyStory;
    public rqc reply_markup;
    public agc reply_to;
    public int report_delivery_until_date;
    public int reqId;
    public prc rich_message;
    public ylc saved_peer_id;
    public int schedule_repeat_period;
    public int seq_in;
    public int seq_out;
    public boolean silent;
    public g1d suggested_post;
    public boolean summarizedOpen;
    public h1d summaryText;
    public String summary_from_language;
    public boolean transcribed;
    public ArrayList<d2d> transcription_timestamps;
    public dcf translatedPoll;
    public prc translatedRichMessage;
    public String translatedSummaryLanguage;
    public h1d translatedSummaryText;
    public h1d translatedText;
    public String translatedToLanguage;
    public h1d translatedVoiceTranscription;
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
    public ArrayList<wcc> entities = new ArrayList<>();
    public ArrayList<nrc> restriction_reason = new ArrayList<>();
    public int send_state = 0;
    public int fwd_msg_id = 0;
    public String attachPath = "";
    public int local_id = 0;
    public int stickerVerified = 1;
    public int translatedUntranslatedStart = -1;

    public static a9c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        a9c ngcVar;
        byte b = 1;
        switch (i) {
            case -2082087340:
                ngcVar = new ngc();
                break;
            case -2049520670:
                ngcVar = new sgc();
                break;
            case -1868117372:
                ngcVar = new mgc();
                break;
            case TLRPC.TL_message_layer72.constructor /* -1864508399 */:
                ngcVar = new TLRPC.TL_message_layer72();
                break;
            case -1808510398:
                ngcVar = new zgc();
                break;
            case -1779470549:
                ngcVar = new ghc();
                break;
            case -1761756183:
                ngcVar = new ahc();
                break;
            case -1743401272:
                ngcVar = new chc();
                break;
            case -1665888023:
                ngcVar = new ehc();
                break;
            case -1642487306:
                ngcVar = new pgc((byte) 0);
                break;
            case TLRPC.TL_messageService_old.constructor /* -1618124613 */:
                ngcVar = new TLRPC.TL_messageService_old();
                break;
            case TLRPC.TL_messageForwarded_old2.constructor /* -1553471722 */:
                ngcVar = new TLRPC.TL_messageForwarded_old2();
                break;
            case -1502839044:
                ngcVar = new wgc();
                break;
            case TLRPC.TL_message_old3.constructor /* -1481959023 */:
                ngcVar = new TLRPC.TL_message_old3();
                break;
            case -1188071729:
                ngcVar = new dhc();
                break;
            case -1125940270:
                ngcVar = new rgc();
                break;
            case -1109353426:
                ngcVar = new ygc();
                break;
            case -1066691065:
                ngcVar = new pgc((byte) 4);
                break;
            case TLRPC.TL_message_layer68.constructor /* -1063525281 */:
                ngcVar = new TLRPC.TL_message_layer68();
                break;
            case TLRPC.TL_message_old4.constructor /* -1023016155 */:
                ngcVar = new TLRPC.TL_message_old4();
                break;
            case TLRPC.TL_message_layer47.constructor /* -913120932 */:
                ngcVar = new TLRPC.TL_message_layer47();
                break;
            case -741178048:
                ngcVar = new pgc((byte) 3);
                break;
            case -356721331:
                ngcVar = new bhc();
                break;
            case TLRPC.TL_message_old5.constructor /* -260565816 */:
                ngcVar = new TLRPC.TL_message_old5();
                break;
            case lgc.constructor /* -117332866 */:
                ngcVar = new lgc();
                break;
            case TLRPC.TL_messageForwarded_old.constructor /* 99903492 */:
                ngcVar = new TLRPC.TL_messageForwarded_old();
                break;
            case TLRPC.TL_messageService_old2.constructor /* 495384334 */:
                ngcVar = new TLRPC.TL_messageService_old2();
                break;
            case 508332649:
                ngcVar = new vgc();
                break;
            case TLRPC.TL_message_old.constructor /* 585853626 */:
                ngcVar = new TLRPC.TL_message_old();
                break;
            case 592953125:
                ngcVar = new xgc();
                break;
            case 678405636:
                ngcVar = new pgc(b);
                break;
            case 721967202:
                ngcVar = new pgc((byte) 2);
                break;
            case TLRPC.TL_message_old6.constructor /* 736885382 */:
                ngcVar = new TLRPC.TL_message_old6();
                break;
            case 940666592:
                ngcVar = new tgc();
                break;
            case 988112002:
                ngcVar = new fhc();
                break;
            case TLRPC.TL_message_layer104.constructor /* 1157215293 */:
                ngcVar = new TLRPC.TL_message_layer104();
                break;
            case TLRPC.TL_message_layer117.constructor /* 1160515173 */:
                ngcVar = new TLRPC.TL_message_layer117();
                break;
            case TLRPC.TL_message_secret_old.constructor /* 1431655928 */:
                ngcVar = new TLRPC.TL_message_secret_old();
                break;
            case TLRPC.TL_message_secret_layer72.constructor /* 1431655929 */:
                ngcVar = new TLRPC.TL_message_secret_layer72();
                break;
            case TLRPC.TL_message_secret.constructor /* 1431655930 */:
                ngcVar = new TLRPC.TL_message_secret();
                break;
            case TLRPC.TL_message_old2.constructor /* 1450613171 */:
                ngcVar = new TLRPC.TL_message_old2();
                break;
            case 1487813065:
                ngcVar = new qgc();
                break;
            case TLRPC.TL_message_old7.constructor /* 1537633299 */:
                ngcVar = new TLRPC.TL_message_old7();
                break;
            case 1979759059:
                ngcVar = new hhc();
                ngcVar.preTranscriptionLayout = true;
                break;
            case 1992213009:
                ngcVar = new ugc();
                break;
            case ogc.constructor /* 2055212554 */:
                ngcVar = new ogc();
                break;
            default:
                ngcVar = null;
                break;
        }
        a9c a9cVar = (a9c) TLObject.TLdeserialize("Message", ngcVar, inputSerializedData, i, z);
        if (a9cVar != null) {
            if ((a9cVar instanceof mgc) && (a9cVar.flags & 1) == 0) {
                a9cVar.peer_id = new umc();
            }
            if (a9cVar.from_id == null) {
                if (a9cVar.id < 0 && a9cVar.random_id == 0) {
                    a9cVar.from_id = new umc();
                    return a9cVar;
                }
                a9cVar.from_id = a9cVar.peer_id;
            }
        }
        return a9cVar;
    }
}
