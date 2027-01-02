// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class jlb extends TLObject {
    public long access_hash;
    public klb admin_rights;
    public boolean autotranslation;
    public mlb banned_rights;
    public long bot_verification_icon;
    public boolean broadcast;
    public boolean broadcast_messages_allowed;
    public boolean call_active;
    public boolean call_not_empty;
    public boolean collapsed_in_dialogs;
    public amc color;
    public boolean creator;
    public int date;
    public boolean deactivated;
    public mlb default_banned_rights;
    public xtb emoji_status;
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
    public hyb migrated_to;
    public boolean min;
    public boolean monoforum;
    public boolean noforwards;
    public int participants_count;
    public cob photo;
    public int pinned_msg_id;
    public amc profile_color;
    public boolean restricted;
    public boolean scam;
    public long send_paid_messages_stars;
    public boolean signature_profiles;
    public boolean signatures;
    public boolean slowmode_enabled;
    public boolean stories_hidden;
    public boolean stories_hidden_min;
    public pqc stories_max_id;
    public boolean stories_unavailable;
    public String title;
    public String username;
    public boolean verified;
    public int version;
    public ArrayList<nrc> restriction_reason = new ArrayList<>();
    public ArrayList<wad> usernames = new ArrayList<>();

    public static jlb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject robVar;
        switch (i) {
            case -2107528095:
                robVar = new rob();
                break;
            case -2094689180:
                robVar = new sob();
                break;
            case -2059962289:
                robVar = new oob((byte) 2);
                break;
            case -1903702824:
                robVar = new uob();
                break;
            case -1795845413:
                robVar = new tob();
                break;
            case -1683826688:
                robVar = new epb();
                break;
            case TLRPC.TL_channel_layer67.constructor /* -1588737454 */:
                robVar = new TLRPC.TL_channel_layer67();
                break;
            case TLRPC.TL_channel_layer92.constructor /* -930515796 */:
                robVar = new TLRPC.TL_channel_layer92();
                break;
            case -753232354:
                robVar = new qob();
                break;
            case -727763770:
                robVar = new bpb();
                break;
            case TLRPC.TL_chat_layer92.constructor /* -652419756 */:
                robVar = new TLRPC.TL_chat_layer92();
                break;
            case -536241993:
                robVar = new xob();
                break;
            case -83047359:
                robVar = new gpb((byte) 1);
                break;
            case -46343496:
                robVar = new ipb();
                break;
            case -29067075:
                robVar = new wob();
                break;
            case -26717355:
                robVar = new zob();
                break;
            case 120753115:
                robVar = new gpb((byte) 0);
                break;
            case 179174543:
                robVar = new vob();
                break;
            case TLRPC.TL_channel_layer72.constructor /* 213142300 */:
                robVar = new TLRPC.TL_channel_layer72();
                break;
            case 399807445:
                robVar = new nob();
                break;
            case TLRPC.TL_channel_layer166.constructor /* 427944574 */:
                robVar = new TLRPC.TL_channel_layer166();
                break;
            case 473084188:
                robVar = new apb();
                break;
            case 681420594:
                robVar = new oob((byte) 0);
                break;
            case 693512293:
                robVar = new dpb();
                break;
            case 763724588:
                robVar = new oob((byte) 1);
                break;
            case TLRPC.TL_chat_layer131.constructor /* 1004149726 */:
                robVar = new TLRPC.TL_chat_layer131();
                break;
            case cpb.constructor /* 1103884886 */:
                robVar = new cpb();
                break;
            case TLRPC.TL_channel_layer77.constructor /* 1158377749 */:
                robVar = new TLRPC.TL_channel_layer77();
                break;
            case TLRPC.TL_channel_layer48.constructor /* 1260090630 */:
                robVar = new TLRPC.TL_channel_layer48();
                break;
            case 1307772980:
                robVar = new pob();
                break;
            case 1704108455:
                robVar = new fpb();
                break;
            case 1710221652:
                robVar = new hpb();
                break;
            case TLRPC.TL_channel_old.constructor /* 1737397639 */:
                robVar = new TLRPC.TL_channel_old();
                break;
            case TLRPC.TL_chat_old.constructor /* 1855757255 */:
                robVar = new TLRPC.TL_chat_old();
                break;
            case TLRPC.TL_chat_old2.constructor /* 1930607688 */:
                robVar = new TLRPC.TL_chat_old2();
                break;
            case 1954681982:
                robVar = new yob();
                break;
            case mob.constructor /* 2060538432 */:
                robVar = new mob();
                break;
            default:
                robVar = null;
                break;
        }
        return (jlb) TLObject.TLdeserialize("Chat", robVar, inputSerializedData, i, z);
    }
}
