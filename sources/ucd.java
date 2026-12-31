// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ucd extends TLObject {
    public int flags;

    public static ucd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        ucd ucdVar;
        switch (i) {
            case -1818605967:
                ucdVar = new add();
                break;
            case -814781000:
                ucdVar = new cdd();
                break;
            case wcd.constructor /* 29770178 */:
                ucdVar = new wcd();
                break;
            case TLRPC.TL_webPageAttributeStarGiftAuction_layer219.constructor /* 55150251 */:
                ucdVar = new TLRPC.TL_webPageAttributeStarGiftAuction_layer219();
                break;
            case 781501415:
                ucdVar = new zcd();
                break;
            case 835375875:
                xcd xcdVar = new xcd();
                xcdVar.icons = new ArrayList<>();
                ucdVar = xcdVar;
                break;
            case 1355547603:
                ycd ycdVar = new ycd();
                ycdVar.stickers = new ArrayList<>();
                ucdVar = ycdVar;
                break;
            case 1421174295:
                ucdVar = new bdd();
                break;
            case 2005007896:
                ucdVar = new vcd();
                break;
            default:
                ucdVar = null;
                break;
        }
        return (ucd) TLObject.TLdeserialize("WebPageAttribute", ucdVar, inputSerializedData, i, z);
    }
}
