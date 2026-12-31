// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class lqb extends TLObject {
    public String about;
    public int admins_count;
    public boolean antispam;
    public int available_min_id;
    public int banned_count;
    public boolean blocked;
    public int boosts_applied;
    public int boosts_unrestrict;
    public ymb bot_verification;
    public c2c call;
    public boolean can_delete_channel;
    public boolean can_set_location;
    public boolean can_set_stickers;
    public boolean can_set_username;
    public boolean can_view_participants;
    public boolean can_view_revenue;
    public boolean can_view_stars_revenue;
    public boolean can_view_stats;
    public TLRPC.Photo chat_photo;
    public bnc default_send_as;
    public rzc emojiset;
    public kxb exported_invite;
    public int flags;
    public int flags2;
    public int folder_id;
    public bnc groupcall_default_join_as;
    public long guard_bot_id;
    public boolean has_scheduled;
    public boolean has_welcome_messages;
    public boolean hidden_prehistory;
    public long id;
    public long inviterId;
    public int invitesCount;
    public int kicked_count;
    public long linked_chat_id;
    public xpb location;
    public lqc main_tab;
    public long migrated_from_chat_id;
    public int migrated_from_max_id;
    public knc notify_settings;
    public int online_count;
    public boolean paid_media_allowed;
    public boolean paid_messages_available;
    public boolean paid_reactions_available;
    public rsb participants;
    public int participants_count;
    public boolean participants_hidden;
    public int pinned_msg_id;
    public int pts;
    public int reactions_limit;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int requests_pending;
    public boolean restricted_sponsored;
    public long send_paid_messages_stars;
    public qvc share_theme;
    public int slowmode_next_send_date;
    public int slowmode_seconds;
    public boolean stargifts_available;
    public int stargifts_count;
    public int stats_dc;
    public rzc stickerset;
    public qnc stories;
    public boolean stories_pinned_available;
    public String theme_emoticon;
    public boolean translations_disabled;
    public int ttl_period;
    public int unread_count;
    public boolean view_forum_as_messages;
    public ibd wallpaper;
    public ArrayList<qlb> bot_info = new ArrayList<>();
    public ArrayList<Long> recent_requesters = new ArrayList<>();
    public zsb available_reactions = new btb();
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public ArrayList<eub> linked_peers = new ArrayList<>();

    public static lqb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        lqb qrbVar;
        switch (i) {
            case -1977734781:
                qrbVar = new qrb();
                break;
            case -1781833897:
                qrbVar = new irb();
                qrbVar.pts = 0;
                break;
            case TLRPC.TL_channelFull_layer52.constructor /* -1749097118 */:
                qrbVar = new TLRPC.TL_channelFull_layer52();
                break;
            case TLRPC.TL_channelFull_layer101.constructor /* -1736252138 */:
                qrbVar = new TLRPC.TL_channelFull_layer101();
                break;
            case TLRPC.TL_channelFull_layer48.constructor /* -1640751649 */:
                qrbVar = new TLRPC.TL_channelFull_layer48();
                break;
            case -1611417512:
                qrbVar = new drb();
                break;
            case -1605464774:
                qrbVar = new hrb();
                break;
            case -1146407795:
                qrbVar = new crb();
                break;
            case TLRPC.TL_channelFull_layer67.constructor /* -1009430225 */:
                qrbVar = new TLRPC.TL_channelFull_layer67();
                break;
            case mqb.constructor /* -993731264 */:
                qrbVar = new mqb();
                break;
            case -908914376:
                qrbVar = new vrb();
                break;
            case TLRPC.TL_channelFull_layer89.constructor /* -877254512 */:
                qrbVar = new TLRPC.TL_channelFull_layer89();
                break;
            case -877157113:
                qrbVar = new asb();
                break;
            case -779165146:
                qrbVar = new urb();
                break;
            case -529258018:
                qrbVar = new frb();
                break;
            case -516145888:
                qrbVar = new wqb();
                break;
            case -455036259:
                qrbVar = new grb();
                break;
            case -374179305:
                qrbVar = new tqb();
                break;
            case -362240487:
                qrbVar = new xqb();
                break;
            case -304961647:
                qrbVar = new xrb();
                qrbVar.about = "";
                break;
            case -281384243:
                qrbVar = new oqb();
                break;
            case -261341160:
                qrbVar = new prb();
                break;
            case -253335766:
                qrbVar = new nqb();
                break;
            case -231385849:
                qrbVar = new yqb();
                break;
            case -213431562:
                qrbVar = new orb();
                break;
            case TLRPC.TL_channelFull_old.constructor /* -88925533 */:
                qrbVar = new TLRPC.TL_channelFull_old();
                break;
            case TLRPC.TL_channelFull_layer99.constructor /* 56920439 */:
                qrbVar = new TLRPC.TL_channelFull_layer99();
                break;
            case 231260545:
                qrbVar = new nrb();
                break;
            case 254528367:
                qrbVar = new arb();
                break;
            case TLRPC.TL_channelFull_layer103.constructor /* 277964371 */:
                qrbVar = new TLRPC.TL_channelFull_layer103();
                break;
            case 401891279:
                qrbVar = new jrb();
                qrbVar.pts = 0;
                break;
            case 461151667:
                qrbVar = new mrb();
                break;
            case TLRPC.TL_channelFull_layer98.constructor /* 478652186 */:
                qrbVar = new TLRPC.TL_channelFull_layer98();
                break;
            case 581055962:
                qrbVar = new yrb();
                break;
            case 625524791:
                qrbVar = new qqb();
                break;
            case 640893467:
                qrbVar = new lrb();
                break;
            case TLRPC.TL_channelFull_layer110.constructor /* 763976820 */:
                qrbVar = new TLRPC.TL_channelFull_layer110();
                break;
            case 771925524:
                qrbVar = new wrb();
                qrbVar.about = "";
                break;
            case 793980732:
                qrbVar = new sqb();
                break;
            case 1153455271:
                qrbVar = new brb();
                break;
            case 1185349556:
                qrbVar = new trb();
                break;
            case 1235264985:
                qrbVar = new rrb();
                break;
            case 1304281241:
                qrbVar = new srb();
                break;
            case 1389789291:
                qrbVar = new erb();
                break;
            case 1418477459:
                qrbVar = new rqb();
                break;
            case 1449537070:
                qrbVar = new vqb();
                break;
            case 1506802019:
                qrbVar = new uqb();
                break;
            case TLRPC.TL_channelFull_layer176.constructor /* 1745581884 */:
                qrbVar = new TLRPC.TL_channelFull_layer176();
                break;
            case 1885799163:
                qrbVar = new zrb();
                break;
            case 1915758525:
                qrbVar = new zqb();
                break;
            case 1991201921:
                qrbVar = new krb();
                qrbVar.pts = 0;
                break;
            case 2055070967:
                qrbVar = new pqb();
                break;
            default:
                qrbVar = null;
                break;
        }
        return (lqb) TLObject.TLdeserialize("ChatFull", qrbVar, inputSerializedData, i, z);
    }
}
