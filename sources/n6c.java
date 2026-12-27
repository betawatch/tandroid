// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class n6c extends TLObject {
    public static n6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (n6c) TLObject.TLdeserialize("PasswordKdfAlgo", i != -732254058 ? i != 982592842 ? null : new o6c() : new p6c(), inputSerializedData, i, z);
    }
}
