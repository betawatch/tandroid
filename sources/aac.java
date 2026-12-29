// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class aac extends TLObject {
    public static aac a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (aac) TLObject.TLdeserialize("InputSecureFile", i != 859091184 ? i != 1399317950 ? null : new bac() : new cac(), inputSerializedData, i, z);
    }
}
