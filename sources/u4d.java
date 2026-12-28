// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class u4d extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static u4d a(InputSerializedData inputSerializedData, int i, boolean z) {
        w4d w4dVar;
        if (i == -1021538482) {
            w4dVar = new w4d();
        } else if (i != 2045480115) {
            w4dVar = null;
        } else {
            v4d v4dVar = new v4d();
            v4dVar.external_exceptions = new ArrayList<>();
            v4dVar.inapp_exceptions = new ArrayList<>();
            w4dVar = v4dVar;
        }
        return (u4d) TLObject.TLdeserialize("account.WebBrowserSettings", w4dVar, inputSerializedData, i, z);
    }
}
