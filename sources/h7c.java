// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class h7c extends TLObject {
    public static h7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject m7cVar;
        switch (i) {
            case -1502273946:
                m7cVar = new m7c();
                break;
            case -572715178:
                m7cVar = new q7c();
                break;
            case -106780981:
                m7cVar = new p7c();
                break;
            case -75955309:
                m7cVar = new k7c();
                break;
            case 369444042:
                m7cVar = new l7c();
                break;
            case 494149367:
                m7cVar = new n7c();
                break;
            case 1069645911:
                m7cVar = new i7c();
                break;
            case 1634697192:
                m7cVar = new j7c();
                break;
            case 1964968186:
                m7cVar = new o7c();
                break;
            default:
                m7cVar = null;
                break;
        }
        return (h7c) TLObject.TLdeserialize("InputStorePaymentPurpose", m7cVar, inputSerializedData, i, z);
    }
}
