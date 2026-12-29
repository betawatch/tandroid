// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ukc extends TLObject {
    public long channel_id;
    public long chat_id;
    public long user_id;

    public static ukc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject mlcVar;
        switch (i) {
            case -1649296275:
                mlcVar = new mlc();
                break;
            case -1566230754:
                mlcVar = new hlc();
                break;
            case -1160714821:
                mlcVar = new klc();
                break;
            case -1109531342:
                mlcVar = new ilc();
                break;
            case 918946202:
                mlcVar = new jlc();
                break;
            case 1498486562:
                mlcVar = new llc();
                break;
            default:
                mlcVar = null;
                break;
        }
        return (ukc) TLObject.TLdeserialize("Peer", mlcVar, inputSerializedData, i, z);
    }
}
