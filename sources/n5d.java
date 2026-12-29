// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class n5d extends TLObject {
    public static n5d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (n5d) TLObject.TLdeserialize("WidgetQueryType", i != -12897356 ? i != 383307531 ? i != 421545948 ? null : new q5d() : new o5d() : new p5d(), inputSerializedData, i, z);
    }
}
