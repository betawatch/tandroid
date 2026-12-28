// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class cic extends TLObject {
    public long channel_id;
    public long chat_id;
    public long user_id;

    public static cic a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject uicVar;
        switch (i) {
            case -1649296275:
                uicVar = new uic();
                break;
            case -1566230754:
                uicVar = new pic();
                break;
            case -1160714821:
                uicVar = new sic();
                break;
            case -1109531342:
                uicVar = new qic();
                break;
            case 918946202:
                uicVar = new ric();
                break;
            case 1498486562:
                uicVar = new tic();
                break;
            default:
                uicVar = null;
                break;
        }
        return (cic) TLObject.TLdeserialize("Peer", uicVar, inputSerializedData, i, z);
    }
}
