// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class qlb extends TLObject {
    public klb app_settings;
    public ArrayList<nlb> commands = new ArrayList<>();
    public String description;
    public TLRPC.Document description_document;
    public TLRPC.Photo description_photo;
    public int flags;
    public boolean has_preview_medias;
    public tmb menu_button;
    public String privacy_policy_url;
    public long user_id;
    public bnb verifier_settings;

    public static qlb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject xlbVar;
        switch (i) {
            case -2109505932:
                xlbVar = new xlb();
                break;
            case -1892676777:
                xlbVar = new wlb();
                break;
            case -1729618630:
                xlbVar = new tlb();
                break;
            case -1154598962:
                xlbVar = new slb();
                break;
            case -468280483:
                xlbVar = new vlb();
                break;
            case 164583517:
                xlbVar = new zlb();
                break;
            case 460632885:
                xlbVar = new ulb();
                break;
            case 912290611:
                xlbVar = new ylb();
                break;
            case 1300890265:
                xlbVar = new rlb();
                break;
            default:
                xlbVar = null;
                break;
        }
        return (qlb) TLObject.TLdeserialize("BotInfo", xlbVar, inputSerializedData, i, z);
    }
}
