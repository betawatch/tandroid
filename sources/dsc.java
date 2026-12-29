// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class dsc extends TLObject {
    public static dsc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject gscVar;
        switch (i) {
            case -822614104:
                gscVar = new gsc();
                break;
            case -607231095:
                gscVar = new isc();
                break;
            case -259174037:
                gscVar = new hsc();
                break;
            case 910391095:
                gscVar = new esc();
                break;
            case 2029777832:
                gscVar = new fsc();
                break;
            default:
                gscVar = null;
                break;
        }
        return (dsc) TLObject.TLdeserialize("StarGiftAttributeRarity", gscVar, inputSerializedData, i, z);
    }
}
