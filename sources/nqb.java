// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class nqb extends TLObject {
    public double _long;
    public long access_hash;
    public String address;
    public ArrayList<esb> attributes = new ArrayList<>();
    public String caption;
    public int date;
    public int dc_id;
    public int duration;
    public String file_name;
    public String first_name;
    public int h;
    public long id;
    public byte[] iv;
    public byte[] key;
    public String last_name;
    public double lat;
    public String mime_type;
    public String phone_number;
    public String provider;
    public long size;
    public int thumb_h;
    public int thumb_w;
    public String title;
    public String url;
    public long user_id;
    public String venue_id;
    public int w;

    public static nqb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject zqbVar;
        switch (i) {
            case -1978796689:
                zqbVar = new zqb();
                break;
            case -1760785394:
                zqbVar = new arb();
                break;
            case -1332395189:
                zqbVar = new tqb();
                break;
            case -452652584:
                zqbVar = new crb();
                break;
            case -235238024:
                zqbVar = new xqb();
                break;
            case -90853155:
                zqbVar = new vqb();
                break;
            case 144661578:
                zqbVar = new uqb();
                break;
            case 846826124:
                zqbVar = new yqb();
                break;
            case 893913689:
                zqbVar = new wqb();
                break;
            case 1290694387:
                zqbVar = new brb((byte) 1);
                break;
            case 1380598109:
                zqbVar = new brb((byte) 0);
                break;
            case 1474341323:
                zqbVar = new oqb();
                break;
            case 1485441687:
                zqbVar = new qqb();
                break;
            case 1619031439:
                zqbVar = new pqb();
                break;
            case 1790809986:
                zqbVar = new rqb();
                break;
            case 2063502050:
                zqbVar = new sqb();
                break;
            default:
                zqbVar = null;
                break;
        }
        return (nqb) TLObject.TLdeserialize("DecryptedMessageMedia", zqbVar, inputSerializedData, i, z);
    }
}
