// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class oqb extends TLObject {
    public TL_bots.botAppSettings app_settings;
    public ArrayList<lqb> commands = new ArrayList<>();
    public String description;
    public TLRPC.Document description_document;
    public TLRPC.Photo description_photo;
    public int flags;
    public boolean has_preview_medias;
    public jrb menu_button;
    public String privacy_policy_url;
    public long user_id;
    public TL_bots.BotVerifierSettings verifier_settings;

    public static oqb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject rqbVar;
        switch (i) {
            case -2109505932:
                rqbVar = new rqb();
                break;
            case -1892676777:
                rqbVar = new qqb();
                break;
            case TL_bots.TL_botInfo_layer131.constructor /* -1729618630 */:
                rqbVar = new TL_bots.TL_botInfo_layer131();
                break;
            case TL_bots.TL_botInfoEmpty_layer48.constructor /* -1154598962 */:
                rqbVar = new TL_bots.TL_botInfoEmpty_layer48();
                break;
            case TL_bots.TL_botInfo_layer140.constructor /* -468280483 */:
                rqbVar = new TL_bots.TL_botInfo_layer140();
                break;
            case TL_bots.TL_botInfo_layer48.constructor /* 164583517 */:
                rqbVar = new TL_bots.TL_botInfo_layer48();
                break;
            case TL_bots.TL_botInfo_layer139.constructor /* 460632885 */:
                rqbVar = new TL_bots.TL_botInfo_layer139();
                break;
            case 912290611:
                rqbVar = new sqb();
                break;
            case pqb.constructor /* 1300890265 */:
                rqbVar = new pqb();
                break;
            default:
                rqbVar = null;
                break;
        }
        return (oqb) TLObject.TLdeserialize("BotInfo", rqbVar, inputSerializedData, i, z);
    }
}
