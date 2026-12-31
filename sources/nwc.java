// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class nwc extends TLObject {
    public static nwc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject qwcVar;
        switch (i) {
            case -822614104:
                qwcVar = new qwc();
                break;
            case -607231095:
                qwcVar = new swc();
                break;
            case -259174037:
                qwcVar = new rwc();
                break;
            case 910391095:
                qwcVar = new owc();
                break;
            case 2029777832:
                qwcVar = new pwc();
                break;
            default:
                qwcVar = null;
                break;
        }
        return (nwc) TLObject.TLdeserialize("StarGiftAttributeRarity", qwcVar, inputSerializedData, i, z);
    }
}
