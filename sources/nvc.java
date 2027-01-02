// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class nvc extends TLObject {
    public static nvc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tvcVar;
        switch (i) {
            case -1783830449:
                tvcVar = new tvc();
                break;
            case -336796051:
                tvcVar = new vvc();
                break;
            case 1069099867:
                tvcVar = new svc();
                break;
            case 1689466081:
                tvcVar = new uvc();
                break;
            default:
                tvcVar = null;
                break;
        }
        return (nvc) TLObject.TLdeserialize("ShareTheme", tvcVar, inputSerializedData, i, z);
    }
}
