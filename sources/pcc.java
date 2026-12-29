// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class pcc extends TLObject {
    public static pcc a(InputSerializedData inputSerializedData, int i, boolean z) {
        pcc pccVar;
        switch (i) {
            case -1715350371:
                pccVar = new ucc();
                break;
            case -1222740358:
                pccVar = new vcc();
                break;
            case -952869270:
                pccVar = new rcc();
                break;
            case -146520221:
                qcc qccVar = new qcc();
                qccVar.value = new ArrayList<>();
                pccVar = qccVar;
                break;
            case 736157604:
                pccVar = new tcc();
                break;
            case 1064139624:
                pccVar = new scc();
                break;
            default:
                pccVar = null;
                break;
        }
        return (pcc) TLObject.TLdeserialize("JSONValue", pccVar, inputSerializedData, i, z);
    }
}
