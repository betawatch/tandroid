// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class amb extends TLObject {
    public String address;
    public ArrayList<fec> entities = new ArrayList<>();
    public String first_name;
    public lyb geo;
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
    public trc rich_message;
    public String title;
    public String vcard;
    public String venue_id;
    public String venue_type;

    public static amb a(InputSerializedData inputSerializedData, int i, boolean z) {
        amb lmbVar;
        amb embVar;
        switch (i) {
            case -2137335386:
                lmbVar = new lmb();
                break;
            case -1970903652:
                lmbVar = new jmb();
                break;
            case -1937807902:
                lmbVar = new nmb();
                break;
            case -1222451611:
                lmbVar = new gmb();
                break;
            case -1163823052:
                lmbVar = new omb();
                break;
            case 85477117:
                lmbVar = new fmb();
                break;
            case 174161531:
                lmbVar = new mmb();
                break;
            case 175419739:
                lmbVar = new cmb();
                break;
            case 416402882:
                lmbVar = new dmb();
                break;
            case 894081801:
                lmbVar = new imb();
                break;
            case 904770772:
                embVar = new emb();
                embVar.vcard = "";
                lmbVar = embVar;
                break;
            case 982505656:
                lmbVar = new hmb();
                break;
            case 1130767150:
                embVar = new kmb();
                embVar.venue_type = "";
                lmbVar = embVar;
                break;
            case 1984755728:
                lmbVar = new bmb();
                break;
            default:
                lmbVar = null;
                break;
        }
        return (amb) TLObject.TLdeserialize("BotInlineMessage", lmbVar, inputSerializedData, i, z);
    }
}
