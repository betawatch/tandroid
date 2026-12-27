// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class c6c extends TLObject {
    public static c6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject e6cVar;
        switch (i) {
            case -2096391452:
                e6cVar = new e6c();
                break;
            case -1746354498:
                e6cVar = new d6c();
                break;
            case -9666487:
                e6cVar = new g6c();
                break;
            case 1863070943:
                e6cVar = new f6c();
                break;
            default:
                e6cVar = null;
                break;
        }
        return (c6c) TLObject.TLdeserialize("NotificationSound", e6cVar, inputSerializedData, i, z);
    }
}
