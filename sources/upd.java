// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class upd extends TLObject {
    public int period;

    public static upd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (upd) TLObject.TLdeserialize("messages.WidgetPublicData", i != -1189515689 ? i != 71908351 ? null : new vpd() : new wpd(), inputSerializedData, i, z);
    }
}
