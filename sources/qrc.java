// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class qrc extends TLObject {
    public qrc parentRichText;
    public qrc text;
    public ArrayList<qrc> texts = new ArrayList<>();

    public static qrc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject dscVar;
        switch (i) {
            case -1769551024:
                dscVar = new dsc();
                break;
            case -1678197867:
                dscVar = new rsc();
                break;
            case -1657885545:
                dscVar = new lsc();
                break;
            case -1570679104:
                dscVar = new bsc();
                break;
            case -1514906069:
                dscVar = new csc();
                break;
            case -1402305622:
                dscVar = new urc();
                break;
            case -1345872682:
                dscVar = new yrc();
                break;
            case -1185513171:
                dscVar = new vrc();
                break;
            case -1054465340:
                dscVar = new vsc();
                break;
            case -984177571:
                dscVar = new src();
                break;
            case -939827711:
                dscVar = new tsc();
                break;
            case -853225660:
                dscVar = new msc();
                break;
            case -653089380:
                dscVar = new jsc();
                break;
            case -599948721:
                dscVar = new fsc();
                break;
            case -564523562:
                dscVar = new esc();
                break;
            case -311786236:
                dscVar = new ssc();
                break;
            case 27917308:
                dscVar = new nsc();
                break;
            case 50276819:
                dscVar = new xrc();
                break;
            case 55281185:
                dscVar = new ksc();
                break;
            case 136105807:
                dscVar = new isc();
                break;
            case 483104362:
                dscVar = new osc();
                break;
            case 616720265:
                dscVar = new trc();
                break;
            case 894777186:
                dscVar = new rrc();
                break;
            case 1009288385:
                dscVar = new wsc();
                break;
            case 1020437354:
                dscVar = new usc();
                break;
            case 1277844834:
                dscVar = new qsc();
                break;
            case 1368728810:
                dscVar = new hsc();
                break;
            case 1730456516:
                dscVar = new wrc();
                break;
            case 1816074681:
                dscVar = new gsc();
                break;
            case 1950782688:
                dscVar = new psc();
                break;
            case 2073958401:
                dscVar = new zrc();
                break;
            case 2120376535:
                dscVar = new asc();
                break;
            default:
                dscVar = null;
                break;
        }
        return (qrc) TLObject.TLdeserialize("RichText", dscVar, inputSerializedData, i, z);
    }
}
