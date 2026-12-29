// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class u4d extends TLObject {
    public static u4d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (u4d) TLObject.TLdeserialize("WalletState", i != -1782238101 ? i != -1665551636 ? null : new w4d() : new v4d(), inputSerializedData, i, z);
    }
}
