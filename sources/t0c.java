// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class t0c extends TLObject {
    public static t0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (t0c) TLObject.TLdeserialize("ChannelLocation", i != -1078612597 ? i != 547062491 ? null : new u0c() : new v0c(), inputSerializedData, i, z);
    }
}
