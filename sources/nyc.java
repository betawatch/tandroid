// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class nyc extends TLObject {
    public int ads_proceeds_from_date;
    public int ads_proceeds_to_date;
    public byte[] bot_payload;
    public boolean business_transfer;
    public int date;
    public String description;
    public boolean failed;
    public int flags;
    public boolean floodskip;
    public int floodskip_number;
    public boolean gift;
    public int giveaway_post_id;
    public String id;
    public int msg_id;
    public boolean offer;
    public boolean paid_message;
    public int paid_messages;
    public oyc peer;
    public boolean pending;
    public boolean phonegroup_message;
    public scd photo;
    public boolean posts_search;
    public boolean premium_gift;
    public int premium_gift_months;
    public boolean reaction;
    public ylc received_by;
    public boolean refund;
    public ylc sent_by;
    public cwc stargift;
    public boolean stargift_auction_bid;
    public boolean stargift_drop_original_details;
    public boolean stargift_prepaid_upgrade;
    public boolean stargift_resale;
    public boolean stargift_upgrade;
    public ayc starref_amount;
    public int starref_commission_permille;
    public ylc starref_peer;
    public int story_id;
    public boolean subscription;
    public int subscription_period;
    public String title;
    public int transaction_date;
    public String transaction_url;
    public ayc amount = xci.b(0);
    public ArrayList<zdc> extended_media = new ArrayList<>();

    public static nyc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject fzcVar;
        switch (i) {
            case -1549805238:
                fzcVar = new fzc();
                break;
            case -1442789224:
                fzcVar = new yyc((byte) 1);
                break;
            case -865044046:
                fzcVar = new yyc((byte) 0);
                break;
            case -294313259:
                fzcVar = new bzc();
                break;
            case 178185410:
                fzcVar = new czc();
                break;
            case 325426864:
                fzcVar = new gzc();
                break;
            case 766853519:
                fzcVar = new zyc();
                break;
            case 903148150:
                fzcVar = new dzc();
                break;
            case 1093423351:
                fzcVar = new xyc();
                break;
            case 1127934763:
                fzcVar = new azc();
                break;
            case 1692387622:
                fzcVar = new ezc();
                break;
            default:
                fzcVar = null;
                break;
        }
        return (nyc) TLObject.TLdeserialize("StarsTransaction", fzcVar, inputSerializedData, i, z);
    }
}
