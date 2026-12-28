// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class dmc extends TLObject {
    public int can_craft_at;
    public int can_export_at;
    public int can_resell_at;
    public int can_transfer_at;
    public boolean can_upgrade;
    public ArrayList<Integer> collection_id = new ArrayList<>();
    public long convert_stars;
    public int date;
    public long drop_original_details_stars;
    public int flags;
    public cic from_id;
    public TL_stars.StarGift gift;
    public int gift_num;
    public TLRPC.TL_textWithEntities message;
    public int msg_id;
    public boolean name_hidden;
    public boolean pinned_to_top;
    public String prepaid_upgrade_hash;
    public boolean refunded;
    public long saved_id;
    public long transfer_stars;
    public boolean unsaved;
    public boolean upgrade_separate;
    public long upgrade_stars;

    public static dmc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject jmcVar;
        switch (i) {
            case -1987861422:
                jmcVar = new jmc();
                break;
            case -539360103:
                jmcVar = new gmc();
                break;
            case -355041186:
                jmcVar = new kmc();
                break;
            case 430552434:
                jmcVar = new imc();
                break;
            case 514213599:
                jmcVar = new hmc();
                break;
            case TL_stars.TL_savedStarGift_layer221_2.constructor /* 949728281 */:
                jmcVar = new TL_stars.TL_savedStarGift_layer221_2();
                break;
            case emc.constructor /* 1105150972 */:
                jmcVar = new emc();
                break;
            case 1616305061:
                jmcVar = new fmc();
                break;
            default:
                jmcVar = null;
                break;
        }
        return (dmc) TLObject.TLdeserialize("SavedStarGift", jmcVar, inputSerializedData, i, z);
    }
}
