// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class uwb extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static uwb a(InputSerializedData inputSerializedData, int i, boolean z) {
        vwb vwbVar;
        if (i == -1008731132) {
            vwbVar = new vwb();
        } else if (i != 878246344) {
            vwbVar = null;
        } else {
            wwb wwbVar = new wwb();
            wwbVar.theme_settings = new ArrayList<>();
            vwbVar = wwbVar;
        }
        return (uwb) TLObject.TLdeserialize("ChatTheme", vwbVar, inputSerializedData, i, z);
    }
}
