// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class qvc extends TLObject {
    public static qvc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject wvcVar;
        switch (i) {
            case -1783830449:
                wvcVar = new wvc();
                break;
            case -336796051:
                wvcVar = new yvc();
                break;
            case 1069099867:
                wvcVar = new vvc();
                break;
            case 1689466081:
                wvcVar = new xvc();
                break;
            default:
                wvcVar = null;
                break;
        }
        return (qvc) TLObject.TLdeserialize("ShareTheme", wvcVar, inputSerializedData, i, z);
    }
}
