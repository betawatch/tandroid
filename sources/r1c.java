// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class r1c extends TLObject {
    public static r1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject t1cVar;
        switch (i) {
            case 125026432:
                t1cVar = new t1c();
                break;
            case 235681199:
                t1cVar = new u1c();
                break;
            case 530584407:
                t1cVar = new v1c();
                break;
            case 535407039:
                t1cVar = new s1c();
                break;
            default:
                t1cVar = null;
                break;
        }
        return (r1c) TLObject.TLdeserialize("InputAiComposeTone", t1cVar, inputSerializedData, i, z);
    }
}
