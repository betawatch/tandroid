// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class igb extends TLObject {
    public cgb app_settings;
    public ArrayList<fgb> commands = new ArrayList<>();
    public String description;
    public dsb description_document;
    public TLRPC.Photo description_photo;
    public boolean has_preview_medias;
    public khb menu_button;
    public String privacy_policy_url;
    public long user_id;
    public shb verifier_settings;

    public static igb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject pgbVar;
        switch (i) {
            case -2109505932:
                pgbVar = new pgb();
                break;
            case -1892676777:
                pgbVar = new ogb();
                break;
            case -1729618630:
                pgbVar = new lgb();
                break;
            case -1154598962:
                pgbVar = new kgb();
                break;
            case -468280483:
                pgbVar = new ngb();
                break;
            case 164583517:
                pgbVar = new rgb();
                break;
            case 460632885:
                pgbVar = new mgb();
                break;
            case 912290611:
                pgbVar = new qgb();
                break;
            case 1300890265:
                pgbVar = new jgb();
                break;
            default:
                pgbVar = null;
                break;
        }
        return (igb) TLObject.TLdeserialize("BotInfo", pgbVar, inputSerializedData, i, z);
    }
}
