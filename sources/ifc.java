// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ifc extends TLObject {
    public static ifc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ifc) TLObject.TLdeserialize("WidgetQueryType", i != -12897356 ? i != 383307531 ? i != 421545948 ? null : new lfc() : new jfc() : new kfc(), inputSerializedData, i, z);
    }
}
