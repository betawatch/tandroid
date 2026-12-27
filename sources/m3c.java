// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class m3c extends TLObject {
    public static m3c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (m3c) TLObject.TLdeserialize("InputSavedStarGift", i != -251549057 ? i != 545636920 ? i != 1764202389 ? null : new p3c() : new o3c() : new n3c(), inputSerializedData, i, z);
    }
}
