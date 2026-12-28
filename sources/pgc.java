// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class pgc extends TLObject {
    public static pgc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject rgcVar;
        switch (i) {
            case -2096391452:
                rgcVar = new rgc();
                break;
            case -1746354498:
                rgcVar = new qgc();
                break;
            case -9666487:
                rgcVar = new tgc();
                break;
            case 1863070943:
                rgcVar = new sgc();
                break;
            default:
                rgcVar = null;
                break;
        }
        return (pgc) TLObject.TLdeserialize("NotificationSound", rgcVar, inputSerializedData, i, z);
    }
}
