// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class g2d extends TLObject {
    public static g2d a(InputSerializedData inputSerializedData, int i, boolean z) {
        g2d g2dVar;
        if (i == -1445536993) {
            g2dVar = new i2d();
        } else if (i != -1110810265) {
            g2dVar = i != 1648005024 ? null : new h2d();
        } else {
            j2d j2dVar = new j2d();
            j2dVar.match_codes = new ArrayList<>();
            g2dVar = j2dVar;
        }
        return (g2d) TLObject.TLdeserialize("UrlAuthResult", g2dVar, inputSerializedData, i, z);
    }
}
