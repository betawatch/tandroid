// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class unc extends TLObject {
    public int period;

    public static unc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (unc) TLObject.TLdeserialize("messages.WidgetPublicData", i != -1189515689 ? i != 71908351 ? null : new vnc() : new wnc(), inputSerializedData, i, z);
    }
}
