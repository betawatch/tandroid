// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class oic extends TLObject {
    public boolean bottom;
    public int cachedHeight;
    public int cachedWidth;
    public rkc caption;
    public boolean first;
    public int groupId;
    public int level;
    public int mid;
    public int quoteLevels;
    public qrc text;
    public qnc thumb;
    public TLObject thumbObject;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [oic] */
    /* JADX WARN: Type inference failed for: r1v3, types: [vjc] */
    /* JADX WARN: Type inference failed for: r1v4, types: [yjc] */
    public static oic a(InputSerializedData inputSerializedData, int i, boolean z) {
        oic oicVar;
        byte b = 0;
        int i2 = 0;
        ?? r1 = 0;
        switch (i) {
            case -2143067670:
                oicVar = new ric();
                break;
            case -1879401953:
                oicVar = new jkc();
                break;
            case -1702174239:
                oicVar = new zjc();
                break;
            case -1538310410:
                oicVar = new wjc();
                break;
            case -1468953147:
                oicVar = new hjc();
                break;
            case -1254983893:
                oicVar = new rjc();
                break;
            case -1162877472:
                oicVar = new tic();
                break;
            case -1157691601:
                oicVar = new ojc();
                break;
            case -1085412734:
                oicVar = new kkc();
                break;
            case -1076861716:
                oicVar = new njc();
                break;
            case -1066346178:
                oicVar = new dkc();
                break;
            case -840826671:
                oicVar = new kjc((byte) 1);
                break;
            case -837994576:
                oicVar = new qic();
                break;
            case -650782469:
                oicVar = new kjc(b);
                break;
            case -640214938:
                oicVar = new pkc();
                break;
            case -618614392:
                oicVar = new fjc();
                break;
            case -608277398:
                oicVar = new sjc();
                break;
            case -454524911:
                oicVar = new vjc();
                break;
            case -372860542:
                oicVar = new ckc();
                break;
            case -283684427:
                oicVar = new ajc();
                break;
            case -248793375:
                oicVar = new ikc();
                break;
            case -229005301:
                oicVar = new ijc();
                break;
            case 52401552:
                oicVar = new gkc();
                break;
            case 145955919:
                oicVar = new cjc();
                break;
            case 158018284:
                oicVar = new pjc();
                break;
            case 242108356:
                oicVar = new xic();
                break;
            case 319588707:
                oicVar = new hkc();
                break;
            case 324435594:
                oicVar = new nkc();
                break;
            case 370236054:
                fkc fkcVar = new fkc();
                fkcVar.articles = new ArrayList<>();
                oicVar = fkcVar;
                break;
            case 391759200:
                oicVar = new bkc();
                break;
            case 504660880:
                oicVar = new ujc();
                break;
            case 534181569:
                oicVar = new yjc();
                break;
            case 638843030:
                oicVar = new wic();
                break;
            case 641563686:
                oicVar = new yic();
                break;
            case 690781161:
                oicVar = new jjc();
                break;
            case 834148991:
                oicVar = new sic();
                break;
            case 864221827:
                mjc mjcVar = new mjc();
                mjcVar.blocks = new ArrayList<>();
                oicVar = mjcVar;
                break;
            case 955923363:
                oicVar = new gjc();
                break;
            case 972174080:
                oicVar = new djc();
                break;
            case 1009361890:
                oicVar = new lkc();
                break;
            case 1029399794:
                oicVar = new uic();
                break;
            case 1182402406:
                oicVar = new akc();
                break;
            case 1216809369:
                oicVar = new ljc();
                break;
            case 1329878739:
                oicVar = new ekc();
                break;
            case 1464557951:
                oicVar = new pic();
                break;
            case 1493699616:
                oicVar = new xjc();
                break;
            case 1705048653:
                oicVar = new bjc();
                break;
            case 1724999435:
                oicVar = new vic();
                break;
            case 1743204781:
                oicVar = new qjc();
                break;
            case 1747599785:
                oicVar = new tjc();
                break;
            case 1835270936:
                oicVar = new zic();
                break;
            case 1890305021:
                oicVar = new mkc();
                break;
            case 1987480557:
                oicVar = new ejc();
                break;
            case 2089805750:
                oicVar = new okc();
                break;
            default:
                oicVar = null;
                break;
        }
        if (oicVar == null) {
            if (i == 978896884) {
                boolean readBool = inputSerializedData.readBool(z);
                ArrayList deserialize = Vector.deserialize(inputSerializedData, new bl9(b), z);
                if (readBool) {
                    r1 = new yjc();
                    int size = deserialize.size();
                    while (i2 < size) {
                        Object obj = deserialize.get(i2);
                        i2++;
                        alc alcVar = new alc();
                        alcVar.text = (qrc) obj;
                        r1.items.add(alcVar);
                    }
                } else {
                    r1 = new vjc();
                    int size2 = deserialize.size();
                    while (b < size2) {
                        Object obj2 = deserialize.get(b);
                        vkc vkcVar = new vkc();
                        vkcVar.text = (qrc) obj2;
                        r1.items.add(vkcVar);
                        b++;
                    }
                }
            }
            if (r1 != 0) {
                return r1;
            }
        }
        return (oic) TLObject.TLdeserialize("PageBlock", oicVar, inputSerializedData, i, z);
    }
}
