// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class kyc extends TLObject {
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
    public lyc peer;
    public boolean pending;
    public boolean phonegroup_message;
    public ocd photo;
    public boolean posts_search;
    public boolean premium_gift;
    public int premium_gift_months;
    public boolean reaction;
    public bnc received_by;
    public boolean refund;
    public bnc sent_by;
    public fwc stargift;
    public boolean stargift_auction_bid;
    public boolean stargift_drop_original_details;
    public boolean stargift_prepaid_upgrade;
    public boolean stargift_resale;
    public boolean stargift_upgrade;
    public xxc starref_amount;
    public int starref_commission_permille;
    public bnc starref_peer;
    public int story_id;
    public boolean subscription;
    public int subscription_period;
    public String title;
    public int transaction_date;
    public String transaction_url;
    public xxc amount = zbi.b(0);
    public ArrayList<gfc> extended_media = new ArrayList<>();

    public static kyc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject czcVar;
        switch (i) {
            case -1549805238:
                czcVar = new czc();
                break;
            case -1442789224:
                czcVar = new vyc((byte) 1);
                break;
            case -865044046:
                czcVar = new vyc((byte) 0);
                break;
            case TL_stars.TL_starsTransaction_layer199_2.constructor /* -321582812 */:
                czcVar = new TL_stars.TL_starsTransaction_layer199_2();
                break;
            case -294313259:
                czcVar = new yyc();
                break;
            case 178185410:
                czcVar = new zyc();
                break;
            case 325426864:
                czcVar = new dzc();
                break;
            case 766853519:
                czcVar = new wyc();
                break;
            case 903148150:
                czcVar = new azc();
                break;
            case uyc.constructor /* 1093423351 */:
                czcVar = new uyc();
                break;
            case 1127934763:
                czcVar = new xyc();
                break;
            case 1692387622:
                czcVar = new bzc();
                break;
            default:
                czcVar = null;
                break;
        }
        return (kyc) TLObject.TLdeserialize("StarsTransaction", czcVar, inputSerializedData, i, z);
    }
}
