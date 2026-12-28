// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class tqb extends TLObject {
    public String address;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public String first_name;
    public t0c geo;
    public int heading;
    public boolean invert_media;
    public String last_name;
    public String message;
    public boolean no_webpage;
    public int period;
    public String phone_number;
    public String provider;
    public int proximity_notification_radius;
    public TLRPC.ReplyMarkup reply_markup;
    public ylc rich_message;
    public String title;
    public String vcard;
    public String venue_id;
    public String venue_type;

    public static tqb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject brbVar;
        switch (i) {
            case -2137335386:
                brbVar = new brb();
                break;
            case arb.constructor /* -1970903652 */:
                brbVar = new arb();
                break;
            case -1937807902:
                brbVar = new drb();
                break;
            case -1222451611:
                brbVar = new xqb();
                break;
            case -1163823052:
                brbVar = new erb();
                break;
            case 85477117:
                brbVar = new wqb();
                break;
            case 174161531:
                brbVar = new crb();
                break;
            case TLRPC.TL_botInlineMessageMediaAuto_layer74.constructor /* 175419739 */:
                brbVar = new TLRPC.TL_botInlineMessageMediaAuto_layer74();
                break;
            case vqb.constructor /* 416402882 */:
                brbVar = new vqb();
                break;
            case 894081801:
                brbVar = new zqb();
                break;
            case TLRPC.TL_botInlineMessageMediaContact_layer81.constructor /* 904770772 */:
                brbVar = new TLRPC.TL_botInlineMessageMediaContact_layer81();
                break;
            case 982505656:
                brbVar = new yqb();
                break;
            case TLRPC.TL_botInlineMessageMediaVenue_layer77.constructor /* 1130767150 */:
                brbVar = new TLRPC.TL_botInlineMessageMediaVenue_layer77();
                break;
            case uqb.constructor /* 1984755728 */:
                brbVar = new uqb();
                break;
            default:
                brbVar = null;
                break;
        }
        return (tqb) TLObject.TLdeserialize("BotInlineMessage", brbVar, inputSerializedData, i, z);
    }
}
