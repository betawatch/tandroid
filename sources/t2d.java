// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class t2d extends TLObject {
    public static t2d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (t2d) TLObject.TLdeserialize("WidgetQueryType", i != -12897356 ? i != 383307531 ? i != 421545948 ? null : new w2d() : new u2d() : new v2d(), inputSerializedData, i, z);
    }
}
