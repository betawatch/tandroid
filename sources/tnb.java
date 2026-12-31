// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class tnb extends TLObject {
    public static tnb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1895328189:
                tLObject = new kpb();
                break;
            case -1374254839:
                tLObject = new oob();
                break;
            case -1347021750:
                tLObject = new zob();
                break;
            case -1312568665:
                tLObject = new gob();
                break;
            case -1102180616:
                tLObject = new vnb();
                break;
            case -988285058:
                tLObject = new mpb();
                break;
            case -886388890:
                tLObject = new qpb();
                break;
            case -714643696:
                tLObject = new dpb();
                break;
            case -610299584:
                tLObject = new pob();
                break;
            case -484690728:
                tLObject = new wob();
                break;
            case -431740480:
                tLObject = new fpb();
                break;
            case -422036098:
                tLObject = new epb();
                break;
            case -421545947:
                tLObject = new hob();
                break;
            case -384910503:
                tLObject = new tob();
                break;
            case -370660328:
                tLObject = new vpb();
                break;
            case -263212119:
                job jobVar = new job();
                jobVar.prev_value = new ArrayList<>();
                jobVar.new_value = new ArrayList<>();
                tLObject = jobVar;
                break;
            case -261103096:
                tLObject = new rob();
                break;
            case -124291086:
                tLObject = new apb();
                break;
            case -115071790:
                tLObject = new bpb();
                break;
            case TLRPC.TL_channelAdminLogEventActionChangeTheme.constructor /* -26672755 */:
                tLObject = new TLRPC.TL_channelAdminLogEventActionChangeTheme();
                break;
            case -23084712:
                tLObject = new yob();
                break;
            case 46949251:
                tLObject = new npb();
                break;
            case 84703944:
                tLObject = new bob();
                break;
            case 241923758:
                tLObject = new cob();
                break;
            case 405815507:
                tLObject = new xob();
                break;
            case 460916654:
                tLObject = new ppb();
                break;
            case 589338437:
                tLObject = new jpb();
                break;
            case 648939889:
                tLObject = new tpb();
                break;
            case 663693416:
                tLObject = new ipb();
                break;
            case 771095562:
                tLObject = new mob();
                break;
            case 834362706:
                tLObject = new kob();
                break;
            case 1009460347:
                tLObject = new xnb();
                break;
            case 1048537159:
                tLObject = new gpb();
                break;
            case 1051328177:
                tLObject = new ynb();
                break;
            case 1091179342:
                tLObject = new uob();
                break;
            case 1121994683:
                tLObject = new nob();
                break;
            case 1129042607:
                tLObject = new eob();
                break;
            case 1147126836:
                tLObject = new wnb();
                break;
            case 1188577451:
                tLObject = new znb();
                break;
            case 1401984889:
                tLObject = new upb();
                break;
            case 1427671598:
                tLObject = new unb();
                break;
            case 1456906823:
                tLObject = new opb();
                break;
            case 1469507456:
                tLObject = new dob();
                break;
            case 1476834540:
                tLObject = new vob();
                break;
            case 1483767080:
                tLObject = new lob();
                break;
            case 1515256996:
                tLObject = new sob();
                break;
            case 1569535291:
                tLObject = new hpb();
                break;
            case 1581742885:
                tLObject = new fob();
                break;
            case 1599903217:
                tLObject = new rpb();
                break;
            case 1621597305:
                tLObject = new spb();
                break;
            case 1684286899:
                tLObject = new cpb();
                break;
            case 1693675004:
                tLObject = new lpb();
                break;
            case 1783299128:
                tLObject = new iob();
                break;
            case 1855199800:
                tLObject = new aob();
                break;
            case 1889215493:
                tLObject = new qob();
                break;
            default:
                tLObject = null;
                break;
        }
        return (tnb) TLObject.TLdeserialize("ChannelAdminLogEventAction", tLObject, inputSerializedData, i, z);
    }
}
