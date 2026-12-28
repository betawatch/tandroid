// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class rzc extends TLObject {
    public String about;
    public gqb birthday;
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public TLRPC.TL_chatAdminRights bot_broadcast_admin_rights;
    public boolean bot_can_manage_emoji_status;
    public TLRPC.TL_chatAdminRights bot_group_admin_rights;
    public oqb bot_info;
    public long bot_manager_id;
    public nrb bot_profile_widget;
    public orb bot_verification;
    public qrb business_away_message;
    public xrb business_greeting_message;
    public yrb business_intro;
    public zrb business_location;
    public csb business_work_hours;
    public boolean can_pin_message;
    public boolean can_view_revenue;
    public int common_chats_count;
    public boolean contact_require_premium;
    public lyb disallowed_stargifts;
    public boolean display_gifts_button;
    public TLRPC.Photo fallback_photo;
    public int flags;
    public int flags2;
    public int folder_id;
    public boolean has_scheduled;
    public long id;
    public xkc main_tab;
    public boolean noforwards_my_enabled;
    public boolean noforwards_peer_enabled;
    public TLRPC.TL_textWithEntities note;
    public hic notify_settings;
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
    public kic settings;
    public poc share_theme;
    public boolean sponsored_enabled;
    public int stargifts_count;
    public kqc starref_program;
    public oqc stars_my_pending_rating;
    public int stars_my_pending_rating_date;
    public oqc stars_rating;
    public nic stories;
    public boolean stories_pinned_available;
    public uwb theme;
    public boolean translations_disabled;
    public int ttl_period;
    public boolean unofficial_security_risk;
    public qzc user;
    public boolean video_calls_available;
    public boolean voice_messages_forbidden;
    public TL_wallet.card wallet_card;
    public s1d wallpaper;
    public boolean wallpaper_overridden;

    public static rzc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject uzcVar;
        switch (i) {
            case -1938625919:
                uzcVar = new uzc();
                break;
            case TLRPC.TL_userFull_layer98.constructor /* -1901811583 */:
                uzcVar = new TLRPC.TL_userFull_layer98();
                break;
            case -1813324973:
                uzcVar = new xzc();
                break;
            case -1751309450:
                uzcVar = new c0d();
                break;
            case -1712881595:
                uzcVar = new f0d();
                break;
            case -1607745218:
                uzcVar = new k0d();
                break;
            case -1190384899:
                uzcVar = new m0d();
                break;
            case -1179571092:
                uzcVar = new yzc();
                break;
            case -994968513:
                uzcVar = new vzc();
                break;
            case -982010451:
                uzcVar = new j0d();
                break;
            case -862357728:
                uzcVar = new a0d();
                break;
            case -818518751:
                uzcVar = new tzc();
                break;
            case -769438048:
                uzcVar = new e0d();
                break;
            case TLRPC.TL_userFull_layer134.constructor /* -694681851 */:
                uzcVar = new TLRPC.TL_userFull_layer134();
                break;
            case TLRPC.TL_userFull_layer123.constructor /* -302941166 */:
                uzcVar = new TLRPC.TL_userFull_layer123();
                break;
            case -120378643:
                uzcVar = new wzc();
                break;
            case 114026053:
                uzcVar = new l0d();
                break;
            case szc.constructor /* 315061421 */:
                uzcVar = new szc();
                break;
            case TLRPC.TL_userFull_layer131.constructor /* 328899191 */:
                uzcVar = new TLRPC.TL_userFull_layer131();
                break;
            case 525919081:
                uzcVar = new b0d();
                break;
            case 587153029:
                uzcVar = new zzc();
                break;
            case 702447806:
                uzcVar = new g0d();
                break;
            case 1071128104:
                uzcVar = new i0d();
                break;
            case 1301765052:
                uzcVar = new d0d();
                break;
            case TLRPC.TL_userFull_layer162.constructor /* 1340198022 */:
                uzcVar = new TLRPC.TL_userFull_layer162();
                break;
            case TLRPC.TL_userFull_layer101.constructor /* 1951750604 */:
                uzcVar = new TLRPC.TL_userFull_layer101();
                break;
            case 2120470047:
                uzcVar = new h0d();
                break;
            default:
                uzcVar = null;
                break;
        }
        return (rzc) TLObject.TLdeserialize("UserFull", uzcVar, inputSerializedData, i, z);
    }
}
