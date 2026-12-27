// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class d8c extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static d8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        e8c e8cVar;
        if (i == -2103600678) {
            e8cVar = new e8c();
        } else if (i != 41187252) {
            e8cVar = null;
        } else {
            f8c f8cVar = new f8c();
            f8cVar.types = new ArrayList<>();
            e8cVar = f8cVar;
        }
        return (d8c) TLObject.TLdeserialize("SecureRequiredType", e8cVar, inputSerializedData, i, z);
    }
}
