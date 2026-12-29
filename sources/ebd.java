// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ebd extends TLObject {
    public static ebd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ebd) TLObject.TLdeserialize("help.AppConfig", i != -585598930 ? i != 2094949405 ? null : new gbd() : new fbd(), inputSerializedData, i, z);
    }
}
