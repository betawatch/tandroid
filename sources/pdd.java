// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class pdd extends TLObject {
    public static pdd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (pdd) TLObject.TLdeserialize("WidgetQueryType", i != -12897356 ? i != 383307531 ? i != 421545948 ? null : new sdd() : new qdd() : new rdd(), inputSerializedData, i, z);
    }
}
