// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class iub extends TLObject {
    public static iub a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (iub) TLObject.TLdeserialize("ChannelLocation", i != -1078612597 ? i != 547062491 ? null : new jub() : new kub(), inputSerializedData, i, z);
    }
}
