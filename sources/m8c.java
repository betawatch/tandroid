// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class m8c extends TLObject {
    public static m8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject r8cVar;
        switch (i) {
            case -1502273946:
                r8cVar = new r8c();
                break;
            case -572715178:
                r8cVar = new v8c();
                break;
            case -106780981:
                r8cVar = new u8c();
                break;
            case -75955309:
                r8cVar = new p8c();
                break;
            case 369444042:
                r8cVar = new q8c();
                break;
            case 494149367:
                r8cVar = new s8c();
                break;
            case 1069645911:
                r8cVar = new n8c();
                break;
            case 1634697192:
                r8cVar = new o8c();
                break;
            case 1964968186:
                r8cVar = new t8c();
                break;
            default:
                r8cVar = null;
                break;
        }
        return (m8c) TLObject.TLdeserialize("InputStorePaymentPurpose", r8cVar, inputSerializedData, i, z);
    }
}
