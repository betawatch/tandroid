// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class tpc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static tpc a(InputSerializedData inputSerializedData, int i, boolean z) {
        upc upcVar;
        if (i == -2103600678) {
            upcVar = new upc();
        } else if (i != 41187252) {
            upcVar = null;
        } else {
            vpc vpcVar = new vpc();
            vpcVar.types = new ArrayList<>();
            upcVar = vpcVar;
        }
        return (tpc) TLObject.TLdeserialize("SecureRequiredType", upcVar, inputSerializedData, i, z);
    }
}
