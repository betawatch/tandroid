// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class l0c extends TLObject {
    public static l0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (l0c) TLObject.TLdeserialize("BusinessAwayMessageSchedule", i != -1007487743 ? i != -910564679 ? i != -867328308 ? null : new n0c() : new m0c() : new o0c(), inputSerializedData, i, z);
    }
}
