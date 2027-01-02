// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class kwc extends TLObject {
    public static kwc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject nwcVar;
        switch (i) {
            case -822614104:
                nwcVar = new nwc();
                break;
            case -607231095:
                nwcVar = new pwc();
                break;
            case -259174037:
                nwcVar = new owc();
                break;
            case 910391095:
                nwcVar = new lwc();
                break;
            case 2029777832:
                nwcVar = new mwc();
                break;
            default:
                nwcVar = null;
                break;
        }
        return (kwc) TLObject.TLdeserialize("StarGiftAttributeRarity", nwcVar, inputSerializedData, i, z);
    }
}
