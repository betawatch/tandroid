// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class umc extends TLObject {
    public static umc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (umc) TLObject.TLdeserialize("PasswordKdfAlgo", i != -732254058 ? i != 982592842 ? null : new vmc() : new wmc(), inputSerializedData, i, z);
    }
}
