// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ffd extends TLObject {
    public static ffd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ffd) TLObject.TLdeserialize("payments.PaymentResult", i != -666824391 ? i != 1314881805 ? null : new gfd() : new hfd(), inputSerializedData, i, z);
    }
}
