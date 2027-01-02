// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class r5c extends TLObject {
    public static r5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject w5cVar;
        switch (i) {
            case -1502273946:
                w5cVar = new w5c();
                break;
            case -572715178:
                w5cVar = new a6c();
                break;
            case -106780981:
                w5cVar = new z5c();
                break;
            case -75955309:
                w5cVar = new u5c();
                break;
            case 369444042:
                w5cVar = new v5c();
                break;
            case 494149367:
                w5cVar = new x5c();
                break;
            case 1069645911:
                w5cVar = new s5c();
                break;
            case 1634697192:
                w5cVar = new t5c();
                break;
            case 1964968186:
                w5cVar = new y5c();
                break;
            default:
                w5cVar = null;
                break;
        }
        return (r5c) TLObject.TLdeserialize("InputStorePaymentPurpose", w5cVar, inputSerializedData, i, z);
    }
}
