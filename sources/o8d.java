// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class o8d extends TLObject {
    public static o8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i == -1445536993) {
            tLObject = new q8d();
        } else if (i != -1110810265) {
            tLObject = i != 1648005024 ? null : new p8d();
        } else {
            r8d r8dVar = new r8d();
            r8dVar.match_codes = new ArrayList<>();
            tLObject = r8dVar;
        }
        return (o8d) TLObject.TLdeserialize("UrlAuthResult", tLObject, inputSerializedData, i, z);
    }
}
