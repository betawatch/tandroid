// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class svc extends TLObject {
    public static svc a(InputSerializedData inputSerializedData, int i, boolean z) {
        svc svcVar;
        if (i != -1427448608) {
            svcVar = i != 2050977279 ? null : new uvc();
        } else {
            tvc tvcVar = new tvc();
            tvcVar.backdrops = new ArrayList<>();
            svcVar = tvcVar;
        }
        return (svc) TLObject.TLdeserialize("ShareThemeBackdrops", svcVar, inputSerializedData, i, z);
    }
}
