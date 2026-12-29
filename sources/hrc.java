// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class hrc extends TLObject {
    public static hrc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject nrcVar;
        switch (i) {
            case -1783830449:
                nrcVar = new nrc();
                break;
            case -336796051:
                nrcVar = new prc();
                break;
            case 1069099867:
                nrcVar = new mrc();
                break;
            case 1689466081:
                nrcVar = new orc();
                break;
            default:
                nrcVar = null;
                break;
        }
        return (hrc) TLObject.TLdeserialize("ShareTheme", nrcVar, inputSerializedData, i, z);
    }
}
