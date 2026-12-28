// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class cjc extends TLObject {
    public int flags;
    public ArrayList<String> library_versions = new ArrayList<>();
    public int max_layer;
    public int min_layer;
    public boolean udp_p2p;
    public boolean udp_reflector;

    public static cjc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (cjc) TLObject.TLdeserialize("PhoneCallProtocol", i != -1564789301 ? i != -58224696 ? null : new djc() : new TL_phone.TL_phoneCallProtocol_layer110(), inputSerializedData, i, z);
    }
}
