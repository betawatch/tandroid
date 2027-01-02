// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class nlb extends TLObject {
    public String about;
    public int admins_count;
    public boolean antispam;
    public int banned_count;
    public boolean blocked;
    public int boosts_applied;
    public int boosts_unrestrict;
    public phb bot_verification;
    public j0c call;
    public boolean can_delete_channel;
    public boolean can_set_location;
    public boolean can_set_stickers;
    public boolean can_set_username;
    public boolean can_view_participants;
    public boolean can_view_revenue;
    public boolean can_view_stars_revenue;
    public boolean can_view_stats;
    public TLRPC.Photo chat_photo;
    public ylc default_send_as;
    public uzc emojiset;
    public cvb exported_invite;
    public int flags;
    public int flags2;
    public int folder_id;
    public ylc groupcall_default_join_as;
    public long guard_bot_id;
    public boolean has_scheduled;
    public boolean has_welcome_messages;
    public boolean hidden_prehistory;
    public long id;
    public long inviterId;
    public int invitesCount;
    public int kicked_count;
    public long linked_chat_id;
    public ykb location;
    public upc main_tab;
    public long migrated_from_chat_id;
    public int migrated_from_max_id;
    public hmc notify_settings;
    public int online_count;
    public boolean paid_media_allowed;
    public boolean paid_messages_available;
    public boolean paid_reactions_available;
    public xnb participants;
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
    public nvc share_theme;
    public int slowmode_next_send_date;
    public int slowmode_seconds;
    public boolean stargifts_available;
    public int stargifts_count;
    public int stats_dc;
    public uzc stickerset;
    public nmc stories;
    public boolean stories_pinned_available;
    public String theme_emoticon;
    public boolean translations_disabled;
    public int ttl_period;
    public int unread_count;
    public boolean view_forum_as_messages;
    public mbd wallpaper;
    public ArrayList<igb> bot_info = new ArrayList<>();
    public ArrayList<Long> recent_requesters = new ArrayList<>();
    public fob available_reactions = new hob();
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public ArrayList<kpb> linked_peers = new ArrayList<>();

    public static nlb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        nlb wmbVar;
        switch (i) {
            case -1977734781:
                wmbVar = new wmb();
                break;
            case -1781833897:
                wmbVar = new omb();
                wmbVar.pts = 0;
                break;
            case -1749097118:
                wmbVar = new mmb();
                wmbVar.banned_count = 0;
                wmbVar.read_outbox_max_id = 0;
                wmbVar.pts = 0;
                break;
            case TLRPC.TL_channelFull_layer101.constructor /* -1736252138 */:
                wmbVar = new TLRPC.TL_channelFull_layer101();
                break;
            case -1640751649:
                wmbVar = new lmb();
                wmbVar.banned_count = 0;
                wmbVar.read_outbox_max_id = 0;
                wmbVar.pts = 0;
                break;
            case -1611417512:
                wmbVar = new fmb();
                break;
            case -1605464774:
                wmbVar = new jmb();
                break;
            case -1146407795:
                wmbVar = new emb();
                break;
            case -1009430225:
                wmbVar = new nmb();
                wmbVar.banned_count = 0;
                wmbVar.pts = 0;
                break;
            case olb.constructor /* -993731264 */:
                wmbVar = new olb();
                break;
            case -908914376:
                wmbVar = new bnb();
                break;
            case TLRPC.TL_channelFull_layer89.constructor /* -877254512 */:
                wmbVar = new TLRPC.TL_channelFull_layer89();
                break;
            case -877157113:
                wmbVar = new gnb();
                break;
            case -779165146:
                wmbVar = new anb();
                break;
            case -529258018:
                wmbVar = new hmb();
                break;
            case -516145888:
                wmbVar = new ylb();
                break;
            case -455036259:
                wmbVar = new imb();
                break;
            case -374179305:
                wmbVar = new vlb();
                break;
            case -362240487:
                wmbVar = new zlb();
                break;
            case -304961647:
                wmbVar = new dnb();
                wmbVar.about = "";
                break;
            case -281384243:
                wmbVar = new qlb();
                break;
            case -261341160:
                wmbVar = new vmb();
                break;
            case -253335766:
                wmbVar = new plb();
                break;
            case -231385849:
                wmbVar = new amb();
                break;
            case -213431562:
                wmbVar = new umb();
                break;
            case -88925533:
                wmbVar = new kmb();
                wmbVar.banned_count = 0;
                wmbVar.read_outbox_max_id = 0;
                wmbVar.bot_info = new ArrayList<>();
                wmbVar.pts = 0;
                break;
            case TLRPC.TL_channelFull_layer99.constructor /* 56920439 */:
                wmbVar = new TLRPC.TL_channelFull_layer99();
                break;
            case 231260545:
                wmbVar = new tmb();
                break;
            case 254528367:
                wmbVar = new cmb();
                break;
            case TLRPC.TL_channelFull_layer103.constructor /* 277964371 */:
                wmbVar = new TLRPC.TL_channelFull_layer103();
                break;
            case 401891279:
                wmbVar = new pmb();
                wmbVar.pts = 0;
                break;
            case 461151667:
                wmbVar = new smb();
                break;
            case TLRPC.TL_channelFull_layer98.constructor /* 478652186 */:
                wmbVar = new TLRPC.TL_channelFull_layer98();
                break;
            case 581055962:
                wmbVar = new enb();
                break;
            case 625524791:
                wmbVar = new slb();
                break;
            case 640893467:
                wmbVar = new rmb();
                break;
            case TLRPC.TL_channelFull_layer110.constructor /* 763976820 */:
                wmbVar = new TLRPC.TL_channelFull_layer110();
                break;
            case 771925524:
                wmbVar = new cnb();
                wmbVar.about = "";
                break;
            case 793980732:
                wmbVar = new ulb();
                break;
            case 1153455271:
                wmbVar = new dmb();
                break;
            case 1185349556:
                wmbVar = new zmb();
                break;
            case 1235264985:
                wmbVar = new xmb();
                break;
            case 1304281241:
                wmbVar = new ymb();
                break;
            case 1389789291:
                wmbVar = new gmb();
                break;
            case 1418477459:
                wmbVar = new tlb();
                break;
            case 1449537070:
                wmbVar = new xlb();
                break;
            case 1506802019:
                wmbVar = new wlb();
                break;
            case 1885799163:
                wmbVar = new fnb();
                break;
            case 1915758525:
                wmbVar = new bmb();
                break;
            case 1991201921:
                wmbVar = new qmb();
                wmbVar.pts = 0;
                break;
            case 2055070967:
                wmbVar = new rlb();
                break;
            default:
                wmbVar = null;
                break;
        }
        return (nlb) TLObject.TLdeserialize("ChatFull", wmbVar, inputSerializedData, i, z);
    }
}
