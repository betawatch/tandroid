// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class fwc extends TLObject {
    public ArrayList<hwc> attributes = new ArrayList<>();
    public boolean auction;
    public String auction_slug;
    public int auction_start_date;
    public int availability_issued;
    public int availability_remains;
    public long availability_resale;
    public int availability_total;
    public jxc background;
    public boolean birthday;
    public boolean burned;
    public boolean can_upgrade;
    public long convert_stars;
    public int craft_chance_permille;
    public boolean crafted;
    public int fee_bps;
    public int first_sale_date;
    public boolean fixed_sale;
    public int flags;
    public String gift_address;
    public long gift_id;
    public int gifts_per_round;
    public bnc host_id;
    public long id;
    public boolean is_new;
    public int last_sale_date;
    public boolean limited;
    public boolean limited_per_user;
    public int locked_until_date;
    public boolean my_sale;
    public int num;
    public long offer_min_amount;
    public int offer_min_stars;
    public boolean onchain_sale;
    public String owner_address;
    public bnc owner_id;
    public String owner_name;
    public dnc peer_color;
    public boolean peer_color_available;
    public int per_user_remains;
    public int per_user_total;
    public bnc released_by;
    public boolean require_premium;
    public boolean resale_ton_only;
    public ArrayList<xxc> resell_amount;
    public long resell_min_stars;
    public String slug;
    public boolean sold_out;
    public long stars;
    public TLRPC.Document sticker;
    public boolean theme_available;
    public bnc theme_peer;
    public String title;
    public long upgrade_stars;
    public int upgrade_variants;
    public long value_amount;
    public String value_currency;
    public long value_usd_amount;
    public long value_week_ago_usd_amount;

    public static fwc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vxcVar;
        switch (i) {
            case -2136190013:
                vxcVar = new vxc();
                break;
            case TL_stars.TL_starGiftUnique_layer233.constructor /* -2047825459 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer233();
                break;
            case -2027863662:
                vxcVar = new pxc();
                break;
            case TL_stars.TL_starGift_layer190.constructor /* -1365150482 */:
                vxcVar = new TL_stars.TL_starGift_layer190();
                break;
            case TL_stars.TL_starGiftUnique_layer219.constructor /* -1329630181 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer219();
                break;
            case -970274264:
                vxcVar = new sxc();
                break;
            case nxc.constructor /* -957108301 */:
                vxcVar = new nxc();
                break;
            case TL_stars.TL_starGiftUnique_layer198.constructor /* -218202550 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer198();
                break;
            case TL_stars.TL_starGiftUnique_layer210.constructor /* -164136786 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer210();
                break;
            case 12386139:
                vxcVar = new uxc();
                break;
            case 46953416:
                vxcVar = new rxc();
                break;
            case TL_stars.TL_starGift_layer219.constructor /* 463097215 */:
                vxcVar = new TL_stars.TL_starGift_layer219();
                break;
            case TL_stars.TL_starGiftUnique_layer214.constructor /* 468707429 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer214();
                break;
            case TL_stars.TL_starGiftUnique_layer213.constructor /* 648369470 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer213();
                break;
            case mxc.constructor /* 825922887 */:
                vxcVar = new mxc();
                break;
            case TL_stars.TL_starGiftUnique_layer197.constructor /* 880997154 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer197();
                break;
            case TL_stars.TL_starGiftUnique_layer215.constructor /* 973640632 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer215();
                break;
            case TL_stars.TL_starGiftUnique_layer211.constructor /* 975654224 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer211();
                break;
            case 1237678029:
                vxcVar = new qxc();
                break;
            case TL_stars.TL_starGiftUnique_layer234_old.constructor /* 1413083032 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer234_old();
                break;
            case 1453155529:
                vxcVar = new oxc();
                break;
            case TL_stars.TL_starGiftUnique_layer202.constructor /* 1549979985 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer202();
                break;
            case TL_stars.TL_starGiftUnique_layer206.constructor /* 1678891913 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer206();
                break;
            case TL_stars.TL_starGiftUnique_layer196.constructor /* 1779697613 */:
                vxcVar = new TL_stars.TL_starGiftUnique_layer196();
                break;
            case 2139438098:
                vxcVar = new txc();
                break;
            default:
                vxcVar = null;
                break;
        }
        return (fwc) TLObject.TLdeserialize("StarGift", vxcVar, inputSerializedData, i, z);
    }
}
