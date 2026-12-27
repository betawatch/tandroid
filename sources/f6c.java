// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class f6c extends TLObject {
    public static f6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        f6c f6cVar;
        if (i == -1917633461) {
            f6cVar = new i6c();
        } else if (i != -253435722) {
            f6cVar = i != 1862904881 ? null : new g6c();
        } else {
            h6c h6cVar = new h6c();
            h6cVar.options = new ArrayList<>();
            f6cVar = h6cVar;
        }
        return (f6c) TLObject.TLdeserialize("ReportResult", f6cVar, inputSerializedData, i, z);
    }
}
