// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class dnc extends TLObject {
    public int flags;
    public ArrayList<String> library_versions = new ArrayList<>();
    public int max_layer;
    public int min_layer;
    public boolean udp_p2p;
    public boolean udp_reflector;

    public static dnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        dnc fncVar;
        if (i != -1564789301) {
            fncVar = i != -58224696 ? null : new enc();
        } else {
            fncVar = new fnc();
            fncVar.library_versions = new ArrayList<>();
        }
        return (dnc) TLObject.TLdeserialize("PhoneCallProtocol", fncVar, inputSerializedData, i, z);
    }
}
