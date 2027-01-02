// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class sib extends TLObject {
    public static sib TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1895328189:
                tLObject = new jkb();
                break;
            case -1374254839:
                tLObject = new njb();
                break;
            case -1347021750:
                tLObject = new yjb();
                break;
            case -1312568665:
                tLObject = new fjb();
                break;
            case -1102180616:
                tLObject = new uib();
                break;
            case -988285058:
                tLObject = new lkb();
                break;
            case -886388890:
                tLObject = new pkb();
                break;
            case -714643696:
                tLObject = new ckb();
                break;
            case -610299584:
                tLObject = new ojb();
                break;
            case -484690728:
                tLObject = new vjb();
                break;
            case -431740480:
                tLObject = new ekb();
                break;
            case -422036098:
                tLObject = new dkb();
                break;
            case -421545947:
                tLObject = new gjb();
                break;
            case -384910503:
                tLObject = new sjb();
                break;
            case -370660328:
                tLObject = new ukb();
                break;
            case -263212119:
                ijb ijbVar = new ijb();
                ijbVar.prev_value = new ArrayList<>();
                ijbVar.new_value = new ArrayList<>();
                tLObject = ijbVar;
                break;
            case -261103096:
                tLObject = new qjb();
                break;
            case -124291086:
                tLObject = new zjb();
                break;
            case -115071790:
                tLObject = new akb();
                break;
            case TLRPC.TL_channelAdminLogEventActionChangeTheme.constructor /* -26672755 */:
                tLObject = new TLRPC.TL_channelAdminLogEventActionChangeTheme();
                break;
            case -23084712:
                tLObject = new xjb();
                break;
            case 46949251:
                tLObject = new mkb();
                break;
            case 84703944:
                tLObject = new ajb();
                break;
            case 241923758:
                tLObject = new bjb();
                break;
            case 405815507:
                tLObject = new wjb();
                break;
            case 460916654:
                tLObject = new okb();
                break;
            case 589338437:
                tLObject = new ikb();
                break;
            case 648939889:
                tLObject = new skb();
                break;
            case 663693416:
                tLObject = new hkb();
                break;
            case 771095562:
                tLObject = new ljb();
                break;
            case 834362706:
                tLObject = new jjb();
                break;
            case 1009460347:
                tLObject = new wib();
                break;
            case 1048537159:
                tLObject = new fkb();
                break;
            case 1051328177:
                tLObject = new xib();
                break;
            case 1091179342:
                tLObject = new tjb();
                break;
            case 1121994683:
                tLObject = new mjb();
                break;
            case 1129042607:
                tLObject = new djb();
                break;
            case 1147126836:
                tLObject = new vib();
                break;
            case 1188577451:
                tLObject = new yib();
                break;
            case 1401984889:
                tLObject = new tkb();
                break;
            case 1427671598:
                tLObject = new tib();
                break;
            case 1456906823:
                tLObject = new nkb();
                break;
            case 1469507456:
                tLObject = new cjb();
                break;
            case 1476834540:
                tLObject = new ujb();
                break;
            case 1483767080:
                tLObject = new kjb();
                break;
            case 1515256996:
                tLObject = new rjb();
                break;
            case 1569535291:
                tLObject = new gkb();
                break;
            case 1581742885:
                tLObject = new ejb();
                break;
            case 1599903217:
                tLObject = new qkb();
                break;
            case 1621597305:
                tLObject = new rkb();
                break;
            case 1684286899:
                tLObject = new bkb();
                break;
            case 1693675004:
                tLObject = new kkb();
                break;
            case 1783299128:
                tLObject = new hjb();
                break;
            case 1855199800:
                tLObject = new zib();
                break;
            case 1889215493:
                tLObject = new pjb();
                break;
            default:
                tLObject = null;
                break;
        }
        return (sib) TLObject.TLdeserialize("ChannelAdminLogEventAction", tLObject, inputSerializedData, i, z);
    }
}
