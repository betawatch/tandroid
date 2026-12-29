// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class l8d extends TLObject {
    public g8d next_type;
    public String phone_code_hash;
    public int timeout;
    public m8d type;

    public static l8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (l8d) TLObject.TLdeserialize("auth.SentCode", i != -125665601 ? i != 596704836 ? i != 1577067778 ? null : new y8d() : new a9d() : new z8d(), inputSerializedData, i, z);
    }
}
