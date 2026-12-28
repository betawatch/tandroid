// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class umc extends TLObject {
    public static umc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (umc) TLObject.TLdeserialize("SecurePasswordKdfAlgo", i != -2042159726 ? i != -1141711456 ? i != 4883767 ? null : new xmc() : new vmc() : new wmc(), inputSerializedData, i, z);
    }
}
