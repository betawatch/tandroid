// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class oqd extends TLObject {
    public static oqd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (oqd) TLObject.TLdeserialize("payments.PaymentResult", i != -666824391 ? i != 1314881805 ? null : new pqd() : new qqd(), inputSerializedData, i, z);
    }
}
