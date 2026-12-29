// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class btb extends TLObject {
    public String address;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public String first_name;
    public k3c geo;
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
    public qoc rich_message;
    public String title;
    public String vcard;
    public String venue_id;
    public String venue_type;

    public static btb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject jtbVar;
        switch (i) {
            case -2137335386:
                jtbVar = new jtb();
                break;
            case itb.constructor /* -1970903652 */:
                jtbVar = new itb();
                break;
            case -1937807902:
                jtbVar = new ltb();
                break;
            case -1222451611:
                jtbVar = new ftb();
                break;
            case -1163823052:
                jtbVar = new mtb();
                break;
            case 85477117:
                jtbVar = new etb();
                break;
            case 174161531:
                jtbVar = new ktb();
                break;
            case TLRPC.TL_botInlineMessageMediaAuto_layer74.constructor /* 175419739 */:
                jtbVar = new TLRPC.TL_botInlineMessageMediaAuto_layer74();
                break;
            case dtb.constructor /* 416402882 */:
                jtbVar = new dtb();
                break;
            case 894081801:
                jtbVar = new htb();
                break;
            case TLRPC.TL_botInlineMessageMediaContact_layer81.constructor /* 904770772 */:
                jtbVar = new TLRPC.TL_botInlineMessageMediaContact_layer81();
                break;
            case 982505656:
                jtbVar = new gtb();
                break;
            case TLRPC.TL_botInlineMessageMediaVenue_layer77.constructor /* 1130767150 */:
                jtbVar = new TLRPC.TL_botInlineMessageMediaVenue_layer77();
                break;
            case ctb.constructor /* 1984755728 */:
                jtbVar = new ctb();
                break;
            default:
                jtbVar = null;
                break;
        }
        return (btb) TLObject.TLdeserialize("BotInlineMessage", jtbVar, inputSerializedData, i, z);
    }
}
