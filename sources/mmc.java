// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class mmc extends TLObject {
    public int period;

    public static mmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (mmc) TLObject.TLdeserialize("messages.WidgetPublicData", i != -1189515689 ? i != 71908351 ? null : new nmc() : new omc(), inputSerializedData, i, z);
    }
}
