// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class tqd extends TLObject {
    public static tqd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (tqd) TLObject.TLdeserialize("payments.PaymentResult", i != -666824391 ? i != 1314881805 ? null : new uqd() : new vqd(), inputSerializedData, i, z);
    }
}
