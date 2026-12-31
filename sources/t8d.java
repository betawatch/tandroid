// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class t8d extends TLObject {
    public String about;
    public elb birthday;
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public jqb bot_broadcast_admin_rights;
    public boolean bot_can_manage_emoji_status;
    public jqb bot_group_admin_rights;
    public qlb bot_info;
    public long bot_manager_id;
    public xmb bot_profile_widget;
    public ymb bot_verification;
    public enb business_away_message;
    public mnb business_greeting_message;
    public nnb business_intro;
    public onb business_location;
    public rnb business_work_hours;
    public boolean can_pin_message;
    public boolean can_view_revenue;
    public int common_chats_count;
    public boolean contact_require_premium;
    public ivb disallowed_stargifts;
    public boolean display_gifts_button;
    public TLRPC.Photo fallback_photo;
    public int flags;
    public int flags2;
    public int folder_id;
    public boolean has_scheduled;
    public long id;
    public lqc main_tab;
    public boolean noforwards_my_enabled;
    public boolean noforwards_peer_enabled;
    public TLRPC.TL_textWithEntities note;
    public knc notify_settings;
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
    public nnc settings;
    public qvc share_theme;
    public boolean sponsored_enabled;
    public int stargifts_count;
    public wxc starref_program;
    public dyc stars_my_pending_rating;
    public int stars_my_pending_rating_date;
    public dyc stars_rating;
    public qnc stories;
    public boolean stories_pinned_available;
    public dtb theme;
    public boolean translations_disabled;
    public int ttl_period;
    public boolean unofficial_security_risk;
    public s8d user;
    public boolean video_calls_available;
    public boolean voice_messages_forbidden;
    public oud wallet_card;
    public ibd wallpaper;
    public boolean wallpaper_overridden;

    public static t8d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject w8dVar;
        switch (i) {
            case -1938625919:
                w8dVar = new w8d();
                break;
            case TLRPC.TL_userFull_layer98.constructor /* -1901811583 */:
                w8dVar = new TLRPC.TL_userFull_layer98();
                break;
            case -1813324973:
                w8dVar = new z8d();
                break;
            case -1751309450:
                w8dVar = new f9d();
                break;
            case -1712881595:
                w8dVar = new i9d();
                break;
            case -1607745218:
                w8dVar = new n9d();
                break;
            case -1190384899:
                w8dVar = new p9d();
                break;
            case -1179571092:
                w8dVar = new b9d();
                break;
            case -994968513:
                w8dVar = new x8d();
                break;
            case -982010451:
                w8dVar = new m9d();
                break;
            case -862357728:
                w8dVar = new d9d();
                break;
            case -818518751:
                w8dVar = new v8d();
                break;
            case -769438048:
                w8dVar = new h9d();
                break;
            case TLRPC.TL_userFull_layer134.constructor /* -694681851 */:
                w8dVar = new TLRPC.TL_userFull_layer134();
                break;
            case TLRPC.TL_userFull_layer123.constructor /* -302941166 */:
                w8dVar = new TLRPC.TL_userFull_layer123();
                break;
            case -120378643:
                w8dVar = new y8d();
                break;
            case 114026053:
                w8dVar = new o9d();
                break;
            case u8d.constructor /* 315061421 */:
                w8dVar = new u8d();
                break;
            case TLRPC.TL_userFull_layer131.constructor /* 328899191 */:
                w8dVar = new TLRPC.TL_userFull_layer131();
                break;
            case 525919081:
                w8dVar = new e9d();
                break;
            case 587153029:
                w8dVar = new c9d();
                break;
            case 702447806:
                w8dVar = new j9d();
                break;
            case 1071128104:
                w8dVar = new l9d();
                break;
            case 1301765052:
                w8dVar = new g9d();
                break;
            case 1340198022:
                w8dVar = new a9d();
                break;
            case TLRPC.TL_userFull_layer101.constructor /* 1951750604 */:
                w8dVar = new TLRPC.TL_userFull_layer101();
                break;
            case 2120470047:
                w8dVar = new k9d();
                break;
            default:
                w8dVar = null;
                break;
        }
        return (t8d) TLObject.TLdeserialize("UserFull", w8dVar, inputSerializedData, i, z);
    }
}
