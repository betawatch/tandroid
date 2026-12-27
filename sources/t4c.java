// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class t4c extends TLObject {
    public static t4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (t4c) TLObject.TLdeserialize("InputSavedStarGift", i != -251549057 ? i != 545636920 ? i != 1764202389 ? null : new w4c() : new v4c() : new u4c(), inputSerializedData, i, z);
    }
}
