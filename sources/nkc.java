// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class nkc extends TLObject {
    public static nkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (nkc) TLObject.TLdeserialize("PasswordKdfAlgo", i != -732254058 ? i != 982592842 ? null : new okc() : new pkc(), inputSerializedData, i, z);
    }
}
