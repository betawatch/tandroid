// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class s6c extends TLObject {
    public static s6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (s6c) TLObject.TLdeserialize("SecurePlainData", i != 569137759 ? i != 2103482845 ? null : new u6c() : new t6c(), inputSerializedData, i, z);
    }
}
