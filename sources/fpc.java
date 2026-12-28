// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class fpc extends TLObject {
    public String name;
    public lpc rarity;

    public static fpc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject stargiftattributebackdrop_layer202;
        switch (i) {
            case TL_stars.starGiftAttributeBackdrop_layer202.constructor /* -1809377438 */:
                stargiftattributebackdrop_layer202 = new TL_stars.starGiftAttributeBackdrop_layer202();
                break;
            case rpc.constructor /* -1624963868 */:
                stargiftattributebackdrop_layer202 = new rpc();
                break;
            case -1070837941:
                stargiftattributebackdrop_layer202 = new wpc();
                break;
            case -650279524:
                stargiftattributebackdrop_layer202 = new spc();
                break;
            case -524291476:
                stargiftattributebackdrop_layer202 = new vpc();
                break;
            case 330104601:
                stargiftattributebackdrop_layer202 = new ypc();
                break;
            case 970559507:
                stargiftattributebackdrop_layer202 = new upc();
                break;
            case 1315997162:
                stargiftattributebackdrop_layer202 = new xpc();
                break;
            case 1448235490:
                stargiftattributebackdrop_layer202 = new tpc();
                break;
            default:
                stargiftattributebackdrop_layer202 = null;
                break;
        }
        return (fpc) TLObject.TLdeserialize("StarGiftAttribute", stargiftattributebackdrop_layer202, inputSerializedData, i, z);
    }
}
