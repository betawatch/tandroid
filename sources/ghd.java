// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ghd extends TLObject {
    public int period;

    public static ghd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ghd) TLObject.TLdeserialize("messages.WidgetPublicData", i != -1189515689 ? i != 71908351 ? null : new hhd() : new ihd(), inputSerializedData, i, z);
    }
}
