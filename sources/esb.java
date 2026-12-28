// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class esb extends TLObject {
    public static esb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        esb esbVar;
        switch (i) {
            case -1895328189:
                esbVar = new vtb();
                break;
            case -1374254839:
                esbVar = new zsb();
                break;
            case -1347021750:
                esbVar = new ktb();
                break;
            case -1312568665:
                esbVar = new rsb();
                break;
            case -1102180616:
                esbVar = new gsb();
                break;
            case -988285058:
                esbVar = new xtb();
                break;
            case -886388890:
                esbVar = new bub();
                break;
            case -714643696:
                esbVar = new otb();
                break;
            case -610299584:
                esbVar = new atb();
                break;
            case -484690728:
                esbVar = new htb();
                break;
            case -431740480:
                esbVar = new qtb();
                break;
            case -422036098:
                esbVar = new ptb();
                break;
            case -421545947:
                esbVar = new ssb();
                break;
            case -384910503:
                esbVar = new etb();
                break;
            case -370660328:
                esbVar = new gub();
                break;
            case -263212119:
                usb usbVar = new usb();
                usbVar.prev_value = new ArrayList<>();
                usbVar.new_value = new ArrayList<>();
                esbVar = usbVar;
                break;
            case -261103096:
                esbVar = new ctb();
                break;
            case -124291086:
                esbVar = new ltb();
                break;
            case -115071790:
                esbVar = new mtb();
                break;
            case TLRPC.TL_channelAdminLogEventActionChangeTheme.constructor /* -26672755 */:
                esbVar = new TLRPC.TL_channelAdminLogEventActionChangeTheme();
                break;
            case -23084712:
                esbVar = new jtb();
                break;
            case 46949251:
                esbVar = new ytb();
                break;
            case 84703944:
                esbVar = new msb();
                break;
            case 241923758:
                esbVar = new nsb();
                break;
            case 405815507:
                esbVar = new itb();
                break;
            case 460916654:
                esbVar = new aub();
                break;
            case 589338437:
                esbVar = new utb();
                break;
            case 648939889:
                esbVar = new eub();
                break;
            case 663693416:
                esbVar = new ttb();
                break;
            case 771095562:
                esbVar = new xsb();
                break;
            case 834362706:
                esbVar = new vsb();
                break;
            case 1009460347:
                esbVar = new isb();
                break;
            case 1048537159:
                esbVar = new rtb();
                break;
            case 1051328177:
                esbVar = new jsb();
                break;
            case 1091179342:
                esbVar = new ftb();
                break;
            case 1121994683:
                esbVar = new ysb();
                break;
            case 1129042607:
                esbVar = new psb();
                break;
            case 1147126836:
                esbVar = new hsb();
                break;
            case 1188577451:
                esbVar = new ksb();
                break;
            case 1401984889:
                esbVar = new fub();
                break;
            case 1427671598:
                esbVar = new fsb();
                break;
            case 1456906823:
                esbVar = new ztb();
                break;
            case 1469507456:
                esbVar = new osb();
                break;
            case 1476834540:
                esbVar = new gtb();
                break;
            case 1483767080:
                esbVar = new wsb();
                break;
            case 1515256996:
                esbVar = new dtb();
                break;
            case 1569535291:
                esbVar = new stb();
                break;
            case 1581742885:
                esbVar = new qsb();
                break;
            case 1599903217:
                esbVar = new cub();
                break;
            case 1621597305:
                esbVar = new dub();
                break;
            case 1684286899:
                esbVar = new ntb();
                break;
            case 1693675004:
                esbVar = new wtb();
                break;
            case 1783299128:
                esbVar = new tsb();
                break;
            case 1855199800:
                esbVar = new lsb();
                break;
            case 1889215493:
                esbVar = new btb();
                break;
            default:
                esbVar = null;
                break;
        }
        return (esb) TLObject.TLdeserialize("ChannelAdminLogEventAction", esbVar, inputSerializedData, i, z);
    }
}
