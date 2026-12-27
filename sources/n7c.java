// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class n7c extends TLObject {
    public static n7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i == -1917633461) {
            tLObject = new q7c();
        } else if (i != -253435722) {
            tLObject = i != 1862904881 ? null : new o7c();
        } else {
            p7c p7cVar = new p7c();
            p7cVar.options = new ArrayList<>();
            tLObject = p7cVar;
        }
        return (n7c) TLObject.TLdeserialize("ReportResult", tLObject, inputSerializedData, i, z);
    }
}
