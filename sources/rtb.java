// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class rtb extends TLObject {
    public static rtb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rtb) TLObject.TLdeserialize("BotMenuButton", i != -944407322 ? i != 1113113093 ? i != 1966318984 ? null : new ttb((byte) 1) : new ttb((byte) 0) : new stb(), inputSerializedData, i, z);
    }
}
