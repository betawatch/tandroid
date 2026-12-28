// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class lpc extends TLObject {
    public static lpc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject opcVar;
        switch (i) {
            case -822614104:
                opcVar = new opc();
                break;
            case -607231095:
                opcVar = new qpc();
                break;
            case -259174037:
                opcVar = new ppc();
                break;
            case 910391095:
                opcVar = new mpc();
                break;
            case 2029777832:
                opcVar = new npc();
                break;
            default:
                opcVar = null;
                break;
        }
        return (lpc) TLObject.TLdeserialize("StarGiftAttributeRarity", opcVar, inputSerializedData, i, z);
    }
}
