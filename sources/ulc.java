// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ulc extends TLObject {
    public int flags;
    public ArrayList<String> library_versions = new ArrayList<>();
    public int max_layer;
    public int min_layer;
    public boolean udp_p2p;
    public boolean udp_reflector;

    public static ulc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ulc) TLObject.TLdeserialize("PhoneCallProtocol", i != -1564789301 ? i != -58224696 ? null : new vlc() : new TL_phone.TL_phoneCallProtocol_layer110(), inputSerializedData, i, z);
    }
}
