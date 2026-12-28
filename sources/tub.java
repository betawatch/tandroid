// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class tub extends TLObject {
    public long access_hash;
    public TLRPC.TL_chatAdminRights admin_rights;
    public boolean autotranslation;
    public TLRPC.TL_chatBannedRights banned_rights;
    public long bot_verification_icon;
    public boolean broadcast;
    public boolean broadcast_messages_allowed;
    public boolean call_active;
    public boolean call_not_empty;
    public boolean collapsed_in_dialogs;
    public TLRPC.PeerColor color;
    public boolean creator;
    public int date;
    public boolean deactivated;
    public TLRPC.TL_chatBannedRights default_banned_rights;
    public TLRPC.EmojiStatus emoji_status;
    public boolean fake;
    public int flags;
    public int flags2;
    public boolean forum;
    public boolean forum_sidebar;
    public boolean forum_tabs;
    public long fromMessageDialogId;
    public int fromMessageId;
    public boolean gigagroup;
    public boolean has_geo;
    public boolean has_link;
    public long id;
    public boolean in_news;
    public boolean join_request;
    public boolean join_to_send;
    public boolean kicked;
    public boolean left;
    public int level;
    public long linked_community_id;
    public long linked_monoforum_id;
    public boolean megagroup;
    public h2c migrated_to;
    public boolean min;
    public boolean monoforum;
    public boolean noforwards;
    public int participants_count;
    public TLRPC.ChatPhoto photo;
    public int pinned_msg_id;
    public TLRPC.PeerColor profile_color;
    public boolean restricted;
    public boolean scam;
    public long send_paid_messages_stars;
    public boolean signature_profiles;
    public boolean signatures;
    public boolean slowmode_enabled;
    public boolean stories_hidden;
    public boolean stories_hidden_min;
    public llc stories_max_id;
    public boolean stories_unavailable;
    public String title;
    public String username;
    public boolean verified;
    public int version;
    public ArrayList<wlc> restriction_reason = new ArrayList<>();
    public ArrayList<g1d> usernames = new ArrayList<>();

    public static tub TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject axbVar;
        switch (i) {
            case -2107528095:
                axbVar = new axb();
                break;
            case -2094689180:
                axbVar = new bxb();
                break;
            case -2059962289:
                axbVar = new zwb((byte) 2);
                break;
            case TLRPC.TL_channel_layer167.constructor /* -1903702824 */:
                axbVar = new TLRPC.TL_channel_layer167();
                break;
            case TLRPC.TL_channel_layer165.constructor /* -1795845413 */:
                axbVar = new TLRPC.TL_channel_layer165();
                break;
            case -1683826688:
                axbVar = new gxb();
                break;
            case TLRPC.TL_channel_layer67.constructor /* -1588737454 */:
                axbVar = new TLRPC.TL_channel_layer67();
                break;
            case TLRPC.TL_channel_layer92.constructor /* -930515796 */:
                axbVar = new TLRPC.TL_channel_layer92();
                break;
            case TLRPC.TL_channel_layer131.constructor /* -753232354 */:
                axbVar = new TLRPC.TL_channel_layer131();
                break;
            case -727763770:
                axbVar = new dxb();
                break;
            case TLRPC.TL_chat_layer92.constructor /* -652419756 */:
                axbVar = new TLRPC.TL_chat_layer92();
                break;
            case TLRPC.TL_channel_layer199.constructor /* -536241993 */:
                axbVar = new TLRPC.TL_channel_layer199();
                break;
            case TLRPC.TL_chatForbidden_old.constructor /* -83047359 */:
                axbVar = new TLRPC.TL_chatForbidden_old();
                break;
            case -46343496:
                axbVar = new kxb();
                break;
            case TLRPC.TL_channel_layer195.constructor /* -29067075 */:
                axbVar = new TLRPC.TL_channel_layer195();
                break;
            case TLRPC.TL_channel_layer216.constructor /* -26717355 */:
                axbVar = new TLRPC.TL_channel_layer216();
                break;
            case 120753115:
                axbVar = new ixb();
                break;
            case TLRPC.TL_channel_layer185.constructor /* 179174543 */:
                axbVar = new TLRPC.TL_channel_layer185();
                break;
            case TLRPC.TL_channel_layer72.constructor /* 213142300 */:
                axbVar = new TLRPC.TL_channel_layer72();
                break;
            case 399807445:
                axbVar = new ywb();
                break;
            case TLRPC.TL_channel_layer166.constructor /* 427944574 */:
                axbVar = new TLRPC.TL_channel_layer166();
                break;
            case 473084188:
                axbVar = new cxb();
                break;
            case 681420594:
                axbVar = new zwb((byte) 0);
                break;
            case 693512293:
                axbVar = new fxb();
                break;
            case 763724588:
                axbVar = new zwb((byte) 1);
                break;
            case TLRPC.TL_chat_layer131.constructor /* 1004149726 */:
                axbVar = new TLRPC.TL_chat_layer131();
                break;
            case exb.constructor /* 1103884886 */:
                axbVar = new exb();
                break;
            case TLRPC.TL_channel_layer77.constructor /* 1158377749 */:
                axbVar = new TLRPC.TL_channel_layer77();
                break;
            case TLRPC.TL_channel_layer48.constructor /* 1260090630 */:
                axbVar = new TLRPC.TL_channel_layer48();
                break;
            case TLRPC.TL_channel_layer104.constructor /* 1307772980 */:
                axbVar = new TLRPC.TL_channel_layer104();
                break;
            case hxb.constructor /* 1704108455 */:
                axbVar = new hxb();
                break;
            case 1710221652:
                axbVar = new jxb();
                break;
            case TLRPC.TL_channel_old.constructor /* 1737397639 */:
                axbVar = new TLRPC.TL_channel_old();
                break;
            case TLRPC.TL_chat_old.constructor /* 1855757255 */:
                axbVar = new TLRPC.TL_chat_old();
                break;
            case TLRPC.TL_chat_old2.constructor /* 1930607688 */:
                axbVar = new TLRPC.TL_chat_old2();
                break;
            case TLRPC.TL_channel_layer203.constructor /* 1954681982 */:
                axbVar = new TLRPC.TL_channel_layer203();
                break;
            case xwb.constructor /* 2060538432 */:
                axbVar = new xwb();
                break;
            default:
                axbVar = null;
                break;
        }
        return (tub) TLObject.TLdeserialize("Chat", axbVar, inputSerializedData, i, z);
    }
}
