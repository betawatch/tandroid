// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class iqb extends TLObject {
    public long access_hash;
    public jqb admin_rights;
    public boolean autotranslation;
    public TLRPC.TL_chatBannedRights banned_rights;
    public long bot_verification_icon;
    public boolean broadcast;
    public boolean broadcast_messages_allowed;
    public boolean call_active;
    public boolean call_not_empty;
    public boolean collapsed_in_dialogs;
    public dnc color;
    public boolean creator;
    public int date;
    public boolean deactivated;
    public TLRPC.TL_chatBannedRights default_banned_rights;
    public rwb emoji_status;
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
    public c0c migrated_to;
    public boolean min;
    public boolean monoforum;
    public boolean noforwards;
    public int participants_count;
    public wsb photo;
    public int pinned_msg_id;
    public dnc profile_color;
    public boolean restricted;
    public boolean scam;
    public long send_paid_messages_stars;
    public boolean signature_profiles;
    public boolean signatures;
    public boolean slowmode_enabled;
    public boolean stories_hidden;
    public boolean stories_hidden_min;
    public grc stories_max_id;
    public boolean stories_unavailable;
    public String title;
    public String username;
    public boolean verified;
    public int version;
    public ArrayList<rrc> restriction_reason = new ArrayList<>();
    public ArrayList<sad> usernames = new ArrayList<>();

    public static iqb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject ltbVar;
        switch (i) {
            case -2107528095:
                ltbVar = new ltb();
                break;
            case -2094689180:
                ltbVar = new mtb();
                break;
            case -2059962289:
                ltbVar = new itb((byte) 2);
                break;
            case -1903702824:
                ltbVar = new otb();
                break;
            case -1795845413:
                ltbVar = new ntb();
                break;
            case -1683826688:
                ltbVar = new ytb();
                break;
            case TLRPC.TL_channel_layer67.constructor /* -1588737454 */:
                ltbVar = new TLRPC.TL_channel_layer67();
                break;
            case TLRPC.TL_channel_layer92.constructor /* -930515796 */:
                ltbVar = new TLRPC.TL_channel_layer92();
                break;
            case -753232354:
                ltbVar = new ktb();
                break;
            case -727763770:
                ltbVar = new vtb();
                break;
            case TLRPC.TL_chat_layer92.constructor /* -652419756 */:
                ltbVar = new TLRPC.TL_chat_layer92();
                break;
            case -536241993:
                ltbVar = new rtb();
                break;
            case -83047359:
                ltbVar = new aub((byte) 1);
                break;
            case -46343496:
                ltbVar = new cub();
                break;
            case -29067075:
                ltbVar = new qtb();
                break;
            case -26717355:
                ltbVar = new ttb();
                break;
            case 120753115:
                ltbVar = new aub((byte) 0);
                break;
            case 179174543:
                ltbVar = new ptb();
                break;
            case TLRPC.TL_channel_layer72.constructor /* 213142300 */:
                ltbVar = new TLRPC.TL_channel_layer72();
                break;
            case 399807445:
                ltbVar = new htb();
                break;
            case TLRPC.TL_channel_layer166.constructor /* 427944574 */:
                ltbVar = new TLRPC.TL_channel_layer166();
                break;
            case 473084188:
                ltbVar = new utb();
                break;
            case 681420594:
                ltbVar = new itb((byte) 0);
                break;
            case 693512293:
                ltbVar = new xtb();
                break;
            case 763724588:
                ltbVar = new itb((byte) 1);
                break;
            case TLRPC.TL_chat_layer131.constructor /* 1004149726 */:
                ltbVar = new TLRPC.TL_chat_layer131();
                break;
            case wtb.constructor /* 1103884886 */:
                ltbVar = new wtb();
                break;
            case TLRPC.TL_channel_layer77.constructor /* 1158377749 */:
                ltbVar = new TLRPC.TL_channel_layer77();
                break;
            case TLRPC.TL_channel_layer48.constructor /* 1260090630 */:
                ltbVar = new TLRPC.TL_channel_layer48();
                break;
            case 1307772980:
                ltbVar = new jtb();
                break;
            case 1704108455:
                ltbVar = new ztb();
                break;
            case 1710221652:
                ltbVar = new bub();
                break;
            case TLRPC.TL_channel_old.constructor /* 1737397639 */:
                ltbVar = new TLRPC.TL_channel_old();
                break;
            case TLRPC.TL_chat_old.constructor /* 1855757255 */:
                ltbVar = new TLRPC.TL_chat_old();
                break;
            case TLRPC.TL_chat_old2.constructor /* 1930607688 */:
                ltbVar = new TLRPC.TL_chat_old2();
                break;
            case 1954681982:
                ltbVar = new stb();
                break;
            case gtb.constructor /* 2060538432 */:
                ltbVar = new gtb();
                break;
            default:
                ltbVar = null;
                break;
        }
        return (iqb) TLObject.TLdeserialize("Chat", ltbVar, inputSerializedData, i, z);
    }
}
