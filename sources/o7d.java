// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class o7d extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static o7d a(InputSerializedData inputSerializedData, int i, boolean z) {
        q7d q7dVar;
        if (i == -1021538482) {
            q7dVar = new q7d();
        } else if (i != 2045480115) {
            q7dVar = null;
        } else {
            p7d p7dVar = new p7d();
            p7dVar.external_exceptions = new ArrayList<>();
            p7dVar.inapp_exceptions = new ArrayList<>();
            q7dVar = p7dVar;
        }
        return (o7d) TLObject.TLdeserialize("account.WebBrowserSettings", q7dVar, inputSerializedData, i, z);
    }
}
