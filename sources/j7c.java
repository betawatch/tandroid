// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class j7c extends TLObject {
    public static j7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (j7c) TLObject.TLdeserialize("InputSecureFile", i != 859091184 ? i != 1399317950 ? null : new k7c() : new l7c(), inputSerializedData, i, z);
    }
}
