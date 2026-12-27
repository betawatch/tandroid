// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class r7c extends TLObject {
    public static r7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject u7cVar;
        switch (i) {
            case -822614104:
                u7cVar = new u7c();
                break;
            case -607231095:
                u7cVar = new w7c();
                break;
            case -259174037:
                u7cVar = new v7c();
                break;
            case 910391095:
                u7cVar = new s7c();
                break;
            case 2029777832:
                u7cVar = new t7c();
                break;
            default:
                u7cVar = null;
                break;
        }
        return (r7c) TLObject.TLdeserialize("StarGiftAttributeRarity", u7cVar, inputSerializedData, i, z);
    }
}
