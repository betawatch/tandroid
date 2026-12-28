// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class bnc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static bnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        cnc cncVar;
        if (i == -2103600678) {
            cncVar = new cnc();
        } else if (i != 41187252) {
            cncVar = null;
        } else {
            dnc dncVar = new dnc();
            dncVar.types = new ArrayList<>();
            cncVar = dncVar;
        }
        return (bnc) TLObject.TLdeserialize("SecureRequiredType", cncVar, inputSerializedData, i, z);
    }
}
