// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class a8c extends TLObject {
    public static a8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (a8c) TLObject.TLdeserialize("SecurePlainData", i != 569137759 ? i != 2103482845 ? null : new c8c() : new b8c(), inputSerializedData, i, z);
    }
}
