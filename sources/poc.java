// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class poc extends TLObject {
    public static poc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vocVar;
        switch (i) {
            case -1783830449:
                vocVar = new voc();
                break;
            case -336796051:
                vocVar = new xoc();
                break;
            case 1069099867:
                vocVar = new uoc();
                break;
            case 1689466081:
                vocVar = new woc();
                break;
            default:
                vocVar = null;
                break;
        }
        return (poc) TLObject.TLdeserialize("ShareTheme", vocVar, inputSerializedData, i, z);
    }
}
