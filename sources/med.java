// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class med extends TLObject {
    public int period;

    public static med a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (med) TLObject.TLdeserialize("messages.WidgetPublicData", i != -1189515689 ? i != 71908351 ? null : new ned() : new oed(), inputSerializedData, i, z);
    }
}
