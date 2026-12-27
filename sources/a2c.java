// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class a2c extends TLObject {
    public static a2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (a2c) TLObject.TLdeserialize("ChannelLocation", i != -1078612597 ? i != 547062491 ? null : new b2c() : new c2c(), inputSerializedData, i, z);
    }
}
