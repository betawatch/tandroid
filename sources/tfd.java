// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class tfd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static tfd a(InputSerializedData inputSerializedData, int i, boolean z) {
        vfd vfdVar;
        if (i == -1021538482) {
            vfdVar = new vfd();
        } else if (i != 2045480115) {
            vfdVar = null;
        } else {
            ufd ufdVar = new ufd();
            ufdVar.external_exceptions = new ArrayList<>();
            ufdVar.inapp_exceptions = new ArrayList<>();
            vfdVar = ufdVar;
        }
        return (tfd) TLObject.TLdeserialize("account.WebBrowserSettings", vfdVar, inputSerializedData, i, z);
    }
}
