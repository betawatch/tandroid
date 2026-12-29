// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class red extends TLObject {
    public static red a(InputSerializedData inputSerializedData, int i, boolean z) {
        red redVar;
        if (i != -1103615738) {
            redVar = i != -958657434 ? null : new ted();
        } else {
            sed sedVar = new sed();
            sedVar.sets = new ArrayList<>();
            sedVar.unread = new ArrayList<>();
            redVar = sedVar;
        }
        return (red) TLObject.TLdeserialize("messages.FeaturedStickers", redVar, inputSerializedData, i, z);
    }
}
