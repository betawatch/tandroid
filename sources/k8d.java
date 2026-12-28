// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class k8d extends TLObject {
    public static k8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (k8d) TLObject.TLdeserialize("help.AppConfig", i != -585598930 ? i != 2094949405 ? null : new m8d() : new l8d(), inputSerializedData, i, z);
    }
}
