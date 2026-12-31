// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class hwc extends TLObject {
    public String name;
    public nwc rarity;

    public static hwc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject uwcVar;
        switch (i) {
            case -1809377438:
                uwcVar = new uwc((byte) 0);
                break;
            case -1624963868:
                uwcVar = new twc();
                break;
            case -1070837941:
                uwcVar = new ywc();
                break;
            case -650279524:
                uwcVar = new uwc((byte) 1);
                break;
            case -524291476:
                uwcVar = new xwc();
                break;
            case 330104601:
                uwcVar = new axc();
                break;
            case 970559507:
                uwcVar = new wwc();
                break;
            case 1315997162:
                uwcVar = new zwc();
                break;
            case 1448235490:
                uwcVar = new vwc();
                break;
            default:
                uwcVar = null;
                break;
        }
        return (hwc) TLObject.TLdeserialize("StarGiftAttribute", uwcVar, inputSerializedData, i, z);
    }
}
