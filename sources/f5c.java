// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class f5c extends TLObject {
    public static f5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (f5c) TLObject.TLdeserialize("PasswordKdfAlgo", i != -732254058 ? i != 982592842 ? null : new g5c() : new h5c(), inputSerializedData, i, z);
    }
}
