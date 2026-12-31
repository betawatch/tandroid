// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class cuc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static cuc a(InputSerializedData inputSerializedData, int i, boolean z) {
        duc ducVar;
        if (i == -2103600678) {
            ducVar = new duc();
        } else if (i != 41187252) {
            ducVar = null;
        } else {
            euc eucVar = new euc();
            eucVar.types = new ArrayList<>();
            ducVar = eucVar;
        }
        return (cuc) TLObject.TLdeserialize("SecureRequiredType", ducVar, inputSerializedData, i, z);
    }
}
