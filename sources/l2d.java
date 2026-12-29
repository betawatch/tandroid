// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class l2d extends TLObject {
    public String about;
    public osb birthday;
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public TLRPC.TL_chatAdminRights bot_broadcast_admin_rights;
    public boolean bot_can_manage_emoji_status;
    public TLRPC.TL_chatAdminRights bot_group_admin_rights;
    public wsb bot_info;
    public long bot_manager_id;
    public vtb bot_profile_widget;
    public wtb bot_verification;
    public ytb business_away_message;
    public fub business_greeting_message;
    public gub business_intro;
    public hub business_location;
    public kub business_work_hours;
    public boolean can_pin_message;
    public boolean can_view_revenue;
    public int common_chats_count;
    public boolean contact_require_premium;
    public t0c disallowed_stargifts;
    public boolean display_gifts_button;
    public TLRPC.Photo fallback_photo;
    public int flags;
    public int flags2;
    public int folder_id;
    public boolean has_scheduled;
    public long id;
    public pnc main_tab;
    public boolean noforwards_my_enabled;
    public boolean noforwards_peer_enabled;
    public TLRPC.TL_textWithEntities note;
    public zkc notify_settings;
    public long personal_channel_id;
    public int personal_channel_message;
    public TLRPC.Photo personal_photo;
    public boolean phone_calls_available;
    public boolean phone_calls_private;
    public int pinned_msg_id;
    public String private_forward_name;
    public TLRPC.Photo profile_photo;
    public boolean read_dates_private;
    public TLRPC.Document saved_music;
    public long send_paid_messages_stars;
    public clc settings;
    public hrc share_theme;
    public boolean sponsored_enabled;
    public int stargifts_count;
    public ctc starref_program;
    public gtc stars_my_pending_rating;
    public int stars_my_pending_rating_date;
    public gtc stars_rating;
    public flc stories;
    public boolean stories_pinned_available;
    public czb theme;
    public boolean translations_disabled;
    public int ttl_period;
    public boolean unofficial_security_risk;
    public k2d user;
    public boolean video_calls_available;
    public boolean voice_messages_forbidden;
    public TL_wallet.card wallet_card;
    public m4d wallpaper;
    public boolean wallpaper_overridden;

    public static l2d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject o2dVar;
        switch (i) {
            case -1938625919:
                o2dVar = new o2d();
                break;
            case TLRPC.TL_userFull_layer98.constructor /* -1901811583 */:
                o2dVar = new TLRPC.TL_userFull_layer98();
                break;
            case -1813324973:
                o2dVar = new r2d();
                break;
            case -1751309450:
                o2dVar = new w2d();
                break;
            case -1712881595:
                o2dVar = new z2d();
                break;
            case -1607745218:
                o2dVar = new e3d();
                break;
            case -1190384899:
                o2dVar = new g3d();
                break;
            case -1179571092:
                o2dVar = new s2d();
                break;
            case -994968513:
                o2dVar = new p2d();
                break;
            case -982010451:
                o2dVar = new d3d();
                break;
            case -862357728:
                o2dVar = new u2d();
                break;
            case -818518751:
                o2dVar = new n2d();
                break;
            case -769438048:
                o2dVar = new y2d();
                break;
            case TLRPC.TL_userFull_layer134.constructor /* -694681851 */:
                o2dVar = new TLRPC.TL_userFull_layer134();
                break;
            case TLRPC.TL_userFull_layer123.constructor /* -302941166 */:
                o2dVar = new TLRPC.TL_userFull_layer123();
                break;
            case -120378643:
                o2dVar = new q2d();
                break;
            case 114026053:
                o2dVar = new f3d();
                break;
            case m2d.constructor /* 315061421 */:
                o2dVar = new m2d();
                break;
            case TLRPC.TL_userFull_layer131.constructor /* 328899191 */:
                o2dVar = new TLRPC.TL_userFull_layer131();
                break;
            case 525919081:
                o2dVar = new v2d();
                break;
            case 587153029:
                o2dVar = new t2d();
                break;
            case 702447806:
                o2dVar = new a3d();
                break;
            case 1071128104:
                o2dVar = new c3d();
                break;
            case 1301765052:
                o2dVar = new x2d();
                break;
            case TLRPC.TL_userFull_layer162.constructor /* 1340198022 */:
                o2dVar = new TLRPC.TL_userFull_layer162();
                break;
            case TLRPC.TL_userFull_layer101.constructor /* 1951750604 */:
                o2dVar = new TLRPC.TL_userFull_layer101();
                break;
            case 2120470047:
                o2dVar = new b3d();
                break;
            default:
                o2dVar = null;
                break;
        }
        return (l2d) TLObject.TLdeserialize("UserFull", o2dVar, inputSerializedData, i, z);
    }
}
