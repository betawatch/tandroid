// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class qfd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static qfd a(InputSerializedData inputSerializedData, int i, boolean z) {
        sfd sfdVar;
        if (i == -1021538482) {
            sfdVar = new sfd();
        } else if (i != 2045480115) {
            sfdVar = null;
        } else {
            rfd rfdVar = new rfd();
            rfdVar.external_exceptions = new ArrayList<>();
            rfdVar.inapp_exceptions = new ArrayList<>();
            sfdVar = rfdVar;
        }
        return (qfd) TLObject.TLdeserialize("account.WebBrowserSettings", sfdVar, inputSerializedData, i, z);
    }
}
