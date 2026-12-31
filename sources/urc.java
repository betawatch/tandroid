// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class urc extends TLObject {
    public String email;
    public urc parentRichText;
    public urc text;
    public ArrayList<urc> texts = new ArrayList<>();
    public String url;
    public long webpage_id;

    public static urc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject gscVar;
        switch (i) {
            case -1769551024:
                gscVar = new gsc();
                break;
            case -1678197867:
                gscVar = new usc();
                break;
            case -1657885545:
                gscVar = new osc();
                break;
            case -1570679104:
                gscVar = new esc();
                break;
            case -1514906069:
                gscVar = new fsc();
                break;
            case -1402305622:
                gscVar = new yrc();
                break;
            case TL_iv.textButton.constructor /* -1345872682 */:
                gscVar = new TL_iv.textButton();
                break;
            case -1185513171:
                gscVar = new zrc();
                break;
            case -1054465340:
                gscVar = new ysc();
                break;
            case -984177571:
                gscVar = new wrc();
                break;
            case -939827711:
                gscVar = new wsc();
                break;
            case -853225660:
                gscVar = new psc();
                break;
            case -653089380:
                gscVar = new msc();
                break;
            case -599948721:
                gscVar = new isc();
                break;
            case -564523562:
                gscVar = new hsc();
                break;
            case -311786236:
                gscVar = new vsc();
                break;
            case 27917308:
                gscVar = new qsc();
                break;
            case 50276819:
                gscVar = new bsc();
                break;
            case 55281185:
                gscVar = new nsc();
                break;
            case 136105807:
                gscVar = new lsc();
                break;
            case 483104362:
                gscVar = new rsc();
                break;
            case 616720265:
                gscVar = new xrc();
                break;
            case 894777186:
                gscVar = new vrc();
                break;
            case 1009288385:
                gscVar = new zsc();
                break;
            case 1020437354:
                gscVar = new xsc();
                break;
            case 1277844834:
                gscVar = new tsc();
                break;
            case 1368728810:
                gscVar = new ksc();
                break;
            case 1730456516:
                gscVar = new asc();
                break;
            case 1816074681:
                gscVar = new jsc();
                break;
            case 1950782688:
                gscVar = new ssc();
                break;
            case 2073958401:
                gscVar = new csc();
                break;
            case 2120376535:
                gscVar = new dsc();
                break;
            default:
                gscVar = null;
                break;
        }
        return (urc) TLObject.TLdeserialize("RichText", gscVar, inputSerializedData, i, z);
    }
}
