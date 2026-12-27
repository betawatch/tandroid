// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class qgc extends TLObject {
    public static qgc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qgc) TLObject.TLdeserialize("WidgetQueryType", i != -12897356 ? i != 383307531 ? i != 421545948 ? null : new tgc() : new rgc() : new sgc(), inputSerializedData, i, z);
    }
}
