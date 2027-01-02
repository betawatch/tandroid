// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class cwc extends TLObject {
    public ArrayList<ewc> attributes = new ArrayList<>();
    public boolean auction;
    public String auction_slug;
    public int auction_start_date;
    public int availability_issued;
    public int availability_remains;
    public long availability_resale;
    public int availability_total;
    public gxc background;
    public boolean birthday;
    public boolean burned;
    public boolean can_upgrade;
    public long convert_stars;
    public int craft_chance_permille;
    public boolean crafted;
    public int first_sale_date;
    public boolean fixed_sale;
    public int flags;
    public String gift_address;
    public long gift_id;
    public int gifts_per_round;
    public ylc host_id;
    public long id;
    public boolean is_new;
    public int last_sale_date;
    public boolean limited;
    public boolean limited_per_user;
    public int locked_until_date;
    public int num;
    public String owner_address;
    public ylc owner_id;
    public boolean peer_color_available;
    public int per_user_remains;
    public int per_user_total;
    public ylc released_by;
    public boolean require_premium;
    public boolean resale_ton_only;
    public ArrayList<ayc> resell_amount;
    public long resell_min_stars;
    public String slug;
    public boolean sold_out;
    public long stars;
    public dsb sticker;
    public ylc theme_peer;
    public String title;
    public long upgrade_stars;
    public int upgrade_variants;
    public long value_amount;
    public String value_currency;
    public long value_usd_amount;

    public static cwc a(InputSerializedData inputSerializedData, int i, boolean z) {
        cwc yxcVar;
        switch (i) {
            case -2136190013:
                yxcVar = new yxc((byte) 6, false);
                break;
            case -2047825459:
                yxcVar = new wxc();
                break;
            case -2027863662:
                yxcVar = new xxc();
                break;
            case -1365150482:
                yxcVar = new yxc((byte) 0);
                break;
            case -1329630181:
                yxcVar = new uxc();
                yxcVar.value_usd_amount = 0L;
                break;
            case -970274264:
                yxcVar = new yxc((byte) 3, false);
                break;
            case -957108301:
                yxcVar = new kxc();
                break;
            case -218202550:
                yxcVar = new nxc();
                yxcVar.gift_id = 0L;
                break;
            case -164136786:
                yxcVar = new qxc();
                yxcVar.gift_id = 0L;
                break;
            case 12386139:
                yxcVar = new yxc((byte) 5, false);
                break;
            case 46953416:
                yxcVar = new yxc((byte) 2, false);
                break;
            case 463097215:
                yxcVar = new yxc((byte) 7);
                break;
            case 468707429:
                yxcVar = new txc();
                yxcVar.value_usd_amount = 0L;
                break;
            case 648369470:
                yxcVar = new sxc();
                yxcVar.value_usd_amount = 0L;
                break;
            case 825922887:
                yxcVar = new jxc();
                break;
            case 880997154:
                yxcVar = new mxc();
                yxcVar.gift_id = 0L;
                break;
            case 975654224:
                yxcVar = new rxc();
                yxcVar.gift_id = 0L;
                break;
            case 1237678029:
                yxcVar = new yxc((byte) 1, false);
                break;
            case 1453155529:
                yxcVar = new vxc();
                break;
            case 1549979985:
                yxcVar = new oxc();
                yxcVar.gift_id = 0L;
                break;
            case 1678891913:
                yxcVar = new pxc();
                yxcVar.gift_id = 0L;
                break;
            case 1779697613:
                yxcVar = new lxc();
                yxcVar.gift_id = 0L;
                yxcVar.slug = "";
                break;
            case 2139438098:
                yxcVar = new yxc((byte) 4, false);
                break;
            default:
                yxcVar = null;
                break;
        }
        return (cwc) TLObject.TLdeserialize("StarGift", yxcVar, inputSerializedData, i, z);
    }
}
