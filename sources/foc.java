// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class foc extends TLObject {
    public int flags;
    public ArrayList<String> library_versions = new ArrayList<>();
    public int max_layer;
    public int min_layer;
    public boolean udp_p2p;
    public boolean udp_reflector;

    public static foc a(InputSerializedData inputSerializedData, int i, boolean z) {
        goc hocVar;
        if (i != -1564789301) {
            hocVar = i != -58224696 ? null : new goc();
        } else {
            hocVar = new hoc();
            hocVar.library_versions = new ArrayList<>();
        }
        return (foc) TLObject.TLdeserialize("PhoneCallProtocol", hocVar, inputSerializedData, i, z);
    }
}
