// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class mub extends TLObject {
    public static mub TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1895328189:
                tLObject = new dwb();
                break;
            case -1374254839:
                tLObject = new hvb();
                break;
            case -1347021750:
                tLObject = new svb();
                break;
            case -1312568665:
                tLObject = new zub();
                break;
            case -1102180616:
                tLObject = new oub();
                break;
            case -988285058:
                tLObject = new fwb();
                break;
            case -886388890:
                tLObject = new jwb();
                break;
            case -714643696:
                tLObject = new wvb();
                break;
            case -610299584:
                tLObject = new ivb();
                break;
            case -484690728:
                tLObject = new pvb();
                break;
            case -431740480:
                tLObject = new yvb();
                break;
            case -422036098:
                tLObject = new xvb();
                break;
            case -421545947:
                tLObject = new avb();
                break;
            case -384910503:
                tLObject = new mvb();
                break;
            case -370660328:
                tLObject = new owb();
                break;
            case -263212119:
                cvb cvbVar = new cvb();
                cvbVar.prev_value = new ArrayList<>();
                cvbVar.new_value = new ArrayList<>();
                tLObject = cvbVar;
                break;
            case -261103096:
                tLObject = new kvb();
                break;
            case -124291086:
                tLObject = new tvb();
                break;
            case -115071790:
                tLObject = new uvb();
                break;
            case TLRPC.TL_channelAdminLogEventActionChangeTheme.constructor /* -26672755 */:
                tLObject = new TLRPC.TL_channelAdminLogEventActionChangeTheme();
                break;
            case -23084712:
                tLObject = new rvb();
                break;
            case 46949251:
                tLObject = new gwb();
                break;
            case 84703944:
                tLObject = new uub();
                break;
            case 241923758:
                tLObject = new vub();
                break;
            case 405815507:
                tLObject = new qvb();
                break;
            case 460916654:
                tLObject = new iwb();
                break;
            case 589338437:
                tLObject = new cwb();
                break;
            case 648939889:
                tLObject = new mwb();
                break;
            case 663693416:
                tLObject = new bwb();
                break;
            case 771095562:
                tLObject = new fvb();
                break;
            case 834362706:
                tLObject = new dvb();
                break;
            case 1009460347:
                tLObject = new qub();
                break;
            case 1048537159:
                tLObject = new zvb();
                break;
            case 1051328177:
                tLObject = new rub();
                break;
            case 1091179342:
                tLObject = new nvb();
                break;
            case 1121994683:
                tLObject = new gvb();
                break;
            case 1129042607:
                tLObject = new xub();
                break;
            case 1147126836:
                tLObject = new pub();
                break;
            case 1188577451:
                tLObject = new sub();
                break;
            case 1401984889:
                tLObject = new nwb();
                break;
            case 1427671598:
                tLObject = new nub();
                break;
            case 1456906823:
                tLObject = new hwb();
                break;
            case 1469507456:
                tLObject = new wub();
                break;
            case 1476834540:
                tLObject = new ovb();
                break;
            case 1483767080:
                tLObject = new evb();
                break;
            case 1515256996:
                tLObject = new lvb();
                break;
            case 1569535291:
                tLObject = new awb();
                break;
            case 1581742885:
                tLObject = new yub();
                break;
            case 1599903217:
                tLObject = new kwb();
                break;
            case 1621597305:
                tLObject = new lwb();
                break;
            case 1684286899:
                tLObject = new vvb();
                break;
            case 1693675004:
                tLObject = new ewb();
                break;
            case 1783299128:
                tLObject = new bvb();
                break;
            case 1855199800:
                tLObject = new tub();
                break;
            case 1889215493:
                tLObject = new jvb();
                break;
            default:
                tLObject = null;
                break;
        }
        return (mub) TLObject.TLdeserialize("ChannelAdminLogEventAction", tLObject, inputSerializedData, i, z);
    }
}
