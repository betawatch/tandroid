// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class s1c extends TLObject {
    public static s1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (s1c) TLObject.TLdeserialize("BusinessAwayMessageSchedule", i != -1007487743 ? i != -910564679 ? i != -867328308 ? null : new u1c() : new t1c() : new v1c(), inputSerializedData, i, z);
    }
}
