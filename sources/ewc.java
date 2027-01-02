// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ewc extends TLObject {
    public String name;
    public kwc rarity;

    public static ewc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject rwcVar;
        switch (i) {
            case -1809377438:
                rwcVar = new rwc((byte) 0);
                break;
            case -1624963868:
                rwcVar = new qwc();
                break;
            case -1070837941:
                rwcVar = new vwc();
                break;
            case -650279524:
                rwcVar = new rwc((byte) 1);
                break;
            case -524291476:
                rwcVar = new uwc();
                break;
            case 330104601:
                rwcVar = new xwc();
                break;
            case 970559507:
                rwcVar = new twc();
                break;
            case 1315997162:
                rwcVar = new wwc();
                break;
            case 1448235490:
                rwcVar = new swc();
                break;
            default:
                rwcVar = null;
                break;
        }
        return (ewc) TLObject.TLdeserialize("StarGiftAttribute", rwcVar, inputSerializedData, i, z);
    }
}
