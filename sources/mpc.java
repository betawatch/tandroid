// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class mpc extends TLObject {
    public static mpc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (mpc) TLObject.TLdeserialize("SecurePasswordKdfAlgo", i != -2042159726 ? i != -1141711456 ? i != 4883767 ? null : new ppc() : new npc() : new opc(), inputSerializedData, i, z);
    }
}
