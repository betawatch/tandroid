// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class dxb extends TLObject {
    public String about;
    public int admins_count;
    public boolean antispam;
    public int available_min_id;
    public int banned_count;
    public boolean blocked;
    public int boosts_applied;
    public int boosts_unrestrict;
    public wtb bot_verification;
    public y6c call;
    public boolean can_delete_channel;
    public boolean can_set_location;
    public boolean can_set_stickers;
    public boolean can_set_username;
    public boolean can_view_participants;
    public boolean can_view_revenue;
    public boolean can_view_stars_revenue;
    public boolean can_view_stats;
    public TLRPC.Photo chat_photo;
    public ukc default_send_as;
    public TLRPC.StickerSet emojiset;
    public o2c exported_invite;
    public int flags;
    public int flags2;
    public int folder_id;
    public ukc groupcall_default_join_as;
    public long guard_bot_id;
    public boolean has_scheduled;
    public boolean has_welcome_messages;
    public boolean hidden_prehistory;
    public long id;
    public long inviterId;
    public int invitesCount;
    public int kicked_count;
    public long linked_chat_id;
    public qwb location;
    public pnc main_tab;
    public long migrated_from_chat_id;
    public int migrated_from_max_id;
    public zkc notify_settings;
    public int online_count;
    public boolean paid_media_allowed;
    public boolean paid_messages_available;
    public boolean paid_reactions_available;
    public tyb participants;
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
    public hrc share_theme;
    public int slowmode_next_send_date;
    public int slowmode_seconds;
    public boolean stargifts_available;
    public int stargifts_count;
    public int stats_dc;
    public TLRPC.StickerSet stickerset;
    public flc stories;
    public boolean stories_pinned_available;
    public String theme_emoticon;
    public boolean translations_disabled;
    public int ttl_period;
    public int unread_count;
    public boolean view_forum_as_messages;
    public m4d wallpaper;
    public ArrayList<wsb> bot_info = new ArrayList<>();
    public ArrayList<Long> recent_requesters = new ArrayList<>();
    public yyb available_reactions = new azb();
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public ArrayList<uzb> linked_peers = new ArrayList<>();

    public static dxb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject dybVar;
        switch (i) {
            case -1977734781:
                dybVar = new dyb();
                break;
            case TLRPC.TL_channelFull_layer70.constructor /* -1781833897 */:
                dybVar = new TLRPC.TL_channelFull_layer70();
                break;
            case TLRPC.TL_channelFull_layer52.constructor /* -1749097118 */:
                dybVar = new TLRPC.TL_channelFull_layer52();
                break;
            case TLRPC.TL_channelFull_layer101.constructor /* -1736252138 */:
                dybVar = new TLRPC.TL_channelFull_layer101();
                break;
            case TLRPC.TL_channelFull_layer48.constructor /* -1640751649 */:
                dybVar = new TLRPC.TL_channelFull_layer48();
                break;
            case -1611417512:
                dybVar = new txb();
                break;
            case -1605464774:
                dybVar = new xxb();
                break;
            case -1146407795:
                dybVar = new sxb();
                break;
            case TLRPC.TL_channelFull_layer67.constructor /* -1009430225 */:
                dybVar = new TLRPC.TL_channelFull_layer67();
                break;
            case exb.constructor /* -993731264 */:
                dybVar = new exb();
                break;
            case -908914376:
                dybVar = new hyb();
                break;
            case TLRPC.TL_channelFull_layer89.constructor /* -877254512 */:
                dybVar = new TLRPC.TL_channelFull_layer89();
                break;
            case -877157113:
                dybVar = new kyb();
                break;
            case TLRPC.TL_chatFull_layer144.constructor /* -779165146 */:
                dybVar = new TLRPC.TL_chatFull_layer144();
                break;
            case -529258018:
                dybVar = new vxb();
                break;
            case TLRPC.TL_channelFull_layer139.constructor /* -516145888 */:
                dybVar = new TLRPC.TL_channelFull_layer139();
                break;
            case -455036259:
                dybVar = new wxb();
                break;
            case -374179305:
                dybVar = new lxb();
                break;
            case TLRPC.TL_channelFull_layer144.constructor /* -362240487 */:
                dybVar = new TLRPC.TL_channelFull_layer144();
                break;
            case TLRPC.TL_chatFull_layer92.constructor /* -304961647 */:
                dybVar = new TLRPC.TL_chatFull_layer92();
                break;
            case -281384243:
                dybVar = new gxb();
                break;
            case -261341160:
                dybVar = new cyb();
                break;
            case -253335766:
                dybVar = new fxb();
                break;
            case -231385849:
                dybVar = new oxb();
                break;
            case -213431562:
                dybVar = new byb();
                break;
            case TLRPC.TL_channelFull_old.constructor /* -88925533 */:
                dybVar = new TLRPC.TL_channelFull_old();
                break;
            case TLRPC.TL_channelFull_layer99.constructor /* 56920439 */:
                dybVar = new TLRPC.TL_channelFull_layer99();
                break;
            case 231260545:
                dybVar = new ayb();
                break;
            case 254528367:
                dybVar = new qxb();
                break;
            case TLRPC.TL_channelFull_layer103.constructor /* 277964371 */:
                dybVar = new TLRPC.TL_channelFull_layer103();
                break;
            case TLRPC.TL_channelFull_layer71.constructor /* 401891279 */:
                dybVar = new TLRPC.TL_channelFull_layer71();
                break;
            case 461151667:
                dybVar = new zxb();
                break;
            case TLRPC.TL_channelFull_layer98.constructor /* 478652186 */:
                dybVar = new TLRPC.TL_channelFull_layer98();
                break;
            case 581055962:
                dybVar = new iyb();
                break;
            case 625524791:
                dybVar = new ixb();
                break;
            case yxb.constructor /* 640893467 */:
                dybVar = new yxb();
                break;
            case TLRPC.TL_channelFull_layer110.constructor /* 763976820 */:
                dybVar = new TLRPC.TL_channelFull_layer110();
                break;
            case TLRPC.TL_chatFull_layer87.constructor /* 771925524 */:
                dybVar = new TLRPC.TL_chatFull_layer87();
                break;
            case 793980732:
                dybVar = new kxb();
                break;
            case 1153455271:
                dybVar = new rxb();
                break;
            case 1185349556:
                dybVar = new gyb();
                break;
            case 1235264985:
                dybVar = new eyb();
                break;
            case 1304281241:
                dybVar = new fyb();
                break;
            case 1389789291:
                dybVar = new uxb();
                break;
            case 1418477459:
                dybVar = new jxb();
                break;
            case 1449537070:
                dybVar = new nxb();
                break;
            case 1506802019:
                dybVar = new mxb();
                break;
            case TLRPC.TL_channelFull_layer176.constructor /* 1745581884 */:
                dybVar = new TLRPC.TL_channelFull_layer176();
                break;
            case 1885799163:
                dybVar = new jyb();
                break;
            case 1915758525:
                dybVar = new pxb();
                break;
            case TLRPC.TL_channelFull_layer72.constructor /* 1991201921 */:
                dybVar = new TLRPC.TL_channelFull_layer72();
                break;
            case 2055070967:
                dybVar = new hxb();
                break;
            default:
                dybVar = null;
                break;
        }
        return (dxb) TLObject.TLdeserialize("ChatFull", dybVar, inputSerializedData, i, z);
    }
}
