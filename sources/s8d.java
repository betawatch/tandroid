// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class s8d extends TLObject {
    public long access_hash;
    public boolean apply_min_photo;
    public boolean bot;
    public int bot_active_users;
    public boolean bot_attach_menu;
    public boolean bot_business;
    public boolean bot_can_edit;
    public boolean bot_can_manage_bots;
    public boolean bot_chat_history;
    public boolean bot_forum_can_manage_topics;
    public boolean bot_forum_sidebar;
    public boolean bot_forum_view;
    public boolean bot_guard;
    public boolean bot_has_main_app;
    public int bot_info_version;
    public boolean bot_inline_geo;
    public String bot_inline_placeholder;
    public boolean bot_menu_webview;
    public boolean bot_nochats;
    public long bot_verification_icon;
    public boolean close_friend;
    public dnc color;
    public boolean contact;
    public boolean contact_require_premium;
    public boolean deleted;
    public rwb emoji_status;
    public boolean fake;
    public String first_name;
    public int flags;
    public int flags2;
    public long fromMessageDialogId;
    public int fromMessageId;
    public long id;
    public String last_name;
    public long linked_community_id;
    public boolean min;
    public boolean mutual_contact;
    public String phone;
    public q9d photo;
    public boolean premium;
    public dnc profile_color;
    public boolean scam;
    public boolean self;
    public long send_paid_messages_stars;
    public t9d status;
    public boolean stories_hidden;
    public grc stories_max_id;
    public boolean stories_unavailable;
    public boolean support;
    public String username;
    public boolean verified;
    public ArrayList<rrc> restriction_reason = new ArrayList<>();
    public ArrayList<sad> usernames = new ArrayList<>();

    public static s8d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject oadVar;
        switch (i) {
            case -2093920310:
                oadVar = new oad();
                break;
            case -1885878744:
                oadVar = new lad();
                break;
            case -1820043071:
                oadVar = new iad();
                break;
            case -1414139616:
                oadVar = new mad();
                break;
            case ead.constructor /* -1313289085 */:
                oadVar = new ead();
                break;
            case TLRPC.TL_userDeleted_old.constructor /* -1298475060 */:
                oadVar = new TLRPC.TL_userDeleted_old();
                break;
            case TLRPC.TL_userContact_old2.constructor /* -894214632 */:
                oadVar = new TLRPC.TL_userContact_old2();
                break;
            case -787638374:
                oadVar = new had((byte) 2);
                break;
            case -742634630:
                oadVar = new fad();
                break;
            case TLRPC.TL_userDeleted_old2.constructor /* -704549510 */:
                oadVar = new TLRPC.TL_userDeleted_old2();
                break;
            case TLRPC.TL_userRequest_old2.constructor /* -640891665 */:
                oadVar = new TLRPC.TL_userRequest_old2();
                break;
            case TLRPC.TL_user_layer166.constructor /* -346018011 */:
                oadVar = new TLRPC.TL_user_layer166();
                break;
            case TLRPC.TL_userContact_old.constructor /* -218397927 */:
                oadVar = new TLRPC.TL_userContact_old();
                break;
            case 34280482:
                oadVar = new qad();
                break;
            case TLRPC.TL_userForeign_old2.constructor /* 123533224 */:
                oadVar = new TLRPC.TL_userForeign_old2();
                break;
            case TLRPC.TL_userSelf_old3.constructor /* 476112392 */:
                oadVar = new TLRPC.TL_userSelf_old3();
                break;
            case 537022650:
                oadVar = new gad();
                break;
            case 559694904:
                oadVar = new nad();
                break;
            case 585404530:
                oadVar = new had((byte) 1);
                break;
            case TLRPC.TL_userRequest_old.constructor /* 585682608 */:
                oadVar = new TLRPC.TL_userRequest_old();
                break;
            case 773059779:
                oadVar = new had((byte) 0);
                break;
            case 829899656:
                oadVar = new rad();
                break;
            case 1073147056:
                oadVar = new jad();
                break;
            case 1262928766:
                oadVar = new pad();
                break;
            case TLRPC.TL_user_layer185.constructor /* 1340722400 */:
                oadVar = new TLRPC.TL_user_layer185();
                break;
            case TLRPC.TL_userForeign_old.constructor /* 1377093789 */:
                oadVar = new TLRPC.TL_userForeign_old();
                break;
            case 1570352622:
                oadVar = new kad();
                break;
            case TLRPC.TL_userSelf_old2.constructor /* 1879553105 */:
                oadVar = new TLRPC.TL_userSelf_old2();
                break;
            case TLRPC.TL_userSelf_old.constructor /* 1912944108 */:
                oadVar = new TLRPC.TL_userSelf_old();
                break;
            default:
                oadVar = null;
                break;
        }
        return (s8d) TLObject.TLdeserialize("User", oadVar, inputSerializedData, i, z);
    }
}
