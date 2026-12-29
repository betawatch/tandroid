// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class m0c extends TLObject {
    public static m0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (m0c) TLObject.TLdeserialize("DialogPeer", i != -445792507 ? i != 795199716 ? i != 1363483106 ? null : new p0c() : new o0c() : new n0c(), inputSerializedData, i, z);
    }
}
