// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class czb extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static czb a(InputSerializedData inputSerializedData, int i, boolean z) {
        dzb dzbVar;
        if (i == -1008731132) {
            dzbVar = new dzb();
        } else if (i != 878246344) {
            dzbVar = null;
        } else {
            ezb ezbVar = new ezb();
            ezbVar.theme_settings = new ArrayList<>();
            dzbVar = ezbVar;
        }
        return (czb) TLObject.TLdeserialize("ChatTheme", dzbVar, inputSerializedData, i, z);
    }
}
