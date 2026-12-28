// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class f7c extends TLObject {
    public static f7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (f7c) TLObject.TLdeserialize("InputSavedStarGift", i != -251549057 ? i != 545636920 ? i != 1764202389 ? null : new i7c() : new h7c() : new g7c(), inputSerializedData, i, z);
    }
}
