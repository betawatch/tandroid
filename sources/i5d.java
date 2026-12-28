// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class i5d extends TLObject {
    public static i5d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (i5d) TLObject.TLdeserialize("auth.Authorization", i != 782418132 ? i != 872119224 ? i != 1148485274 ? null : new k5d() : new l5d() : new j5d(), inputSerializedData, i, z);
    }
}
