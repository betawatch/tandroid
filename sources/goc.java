// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class goc extends TLObject {
    public static goc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (goc) TLObject.TLdeserialize("payments.PaymentResult", i != -666824391 ? i != 1314881805 ? null : new hoc() : new ioc(), inputSerializedData, i, z);
    }
}
