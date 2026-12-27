// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class u4c extends TLObject {
    public static u4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject w4cVar;
        switch (i) {
            case -2096391452:
                w4cVar = new w4c();
                break;
            case -1746354498:
                w4cVar = new v4c();
                break;
            case -9666487:
                w4cVar = new y4c();
                break;
            case 1863070943:
                w4cVar = new x4c();
                break;
            default:
                w4cVar = null;
                break;
        }
        return (u4c) TLObject.TLdeserialize("NotificationSound", w4cVar, inputSerializedData, i, z);
    }
}
