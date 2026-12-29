// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class c8d extends TLObject {
    public static c8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (c8d) TLObject.TLdeserialize("auth.Authorization", i != 782418132 ? i != 872119224 ? i != 1148485274 ? null : new e8d() : new f8d() : new d8d(), inputSerializedData, i, z);
    }
}
