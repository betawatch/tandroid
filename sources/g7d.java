// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class g7d extends TLObject {
    public static g7d a(InputSerializedData inputSerializedData, int i, boolean z) {
        g7d g7dVar;
        if (i != -1707242387) {
            g7dVar = i != -199313886 ? null : new i7d();
        } else {
            h7d h7dVar = new h7d();
            h7dVar.themes = new ArrayList<>();
            g7dVar = h7dVar;
        }
        return (g7d) TLObject.TLdeserialize("account.Themes", g7dVar, inputSerializedData, i, z);
    }
}
