// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class hjc extends TLObject {
    public static hjc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject jjcVar;
        switch (i) {
            case -2096391452:
                jjcVar = new jjc();
                break;
            case -1746354498:
                jjcVar = new ijc();
                break;
            case -9666487:
                jjcVar = new ljc();
                break;
            case 1863070943:
                jjcVar = new kjc();
                break;
            default:
                jjcVar = null;
                break;
        }
        return (hjc) TLObject.TLdeserialize("NotificationSound", jjcVar, inputSerializedData, i, z);
    }
}
