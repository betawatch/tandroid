// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class i4c extends TLObject {
    public static i4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject k4cVar;
        switch (i) {
            case 125026432:
                k4cVar = new k4c();
                break;
            case 235681199:
                k4cVar = new l4c();
                break;
            case 530584407:
                k4cVar = new m4c();
                break;
            case 535407039:
                k4cVar = new j4c();
                break;
            default:
                k4cVar = null;
                break;
        }
        return (i4c) TLObject.TLdeserialize("InputAiComposeTone", k4cVar, inputSerializedData, i, z);
    }
}
