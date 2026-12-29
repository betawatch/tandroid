// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class qpc extends TLObject {
    public static qpc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qpc) TLObject.TLdeserialize("SecurePlainData", i != 569137759 ? i != 2103482845 ? null : new spc() : new rpc(), inputSerializedData, i, z);
    }
}
