// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ipc extends TLObject {
    public static ipc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ipc) TLObject.TLdeserialize("SecureFile", i != -534283678 ? i != 1679398724 ? i != 2097791614 ? null : new jpc() : new kpc() : new lpc(), inputSerializedData, i, z);
    }
}
