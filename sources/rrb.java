// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class rrb extends TLObject {
    public static rrb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rrb) TLObject.TLdeserialize("BusinessAwayMessageSchedule", i != -1007487743 ? i != -910564679 ? i != -867328308 ? null : new trb() : new srb() : new urb(), inputSerializedData, i, z);
    }
}
