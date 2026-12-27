// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class e2c extends TLObject {
    public static e2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (e2c) TLObject.TLdeserialize("ChatReactions", i != -352570692 ? i != 1385335754 ? i != 1713193015 ? null : new h2c() : new f2c() : new g2c(), inputSerializedData, i, z);
    }
}
