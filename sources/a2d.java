// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class a2d extends TLObject {
    public static a2d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (a2d) TLObject.TLdeserialize("WalletState", i != -1782238101 ? i != -1665551636 ? null : new c2d() : new b2d(), inputSerializedData, i, z);
    }
}
