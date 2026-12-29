// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class goc extends TLObject {
    public static goc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i == -1917633461) {
            tLObject = new joc();
        } else if (i != -253435722) {
            tLObject = i != 1862904881 ? null : new hoc();
        } else {
            ioc iocVar = new ioc();
            iocVar.options = new ArrayList<>();
            tLObject = iocVar;
        }
        return (goc) TLObject.TLdeserialize("ReportResult", tLObject, inputSerializedData, i, z);
    }
}
