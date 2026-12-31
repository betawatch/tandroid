// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class fnb extends TLObject {
    public static fnb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (fnb) TLObject.TLdeserialize("BusinessAwayMessageSchedule", i != -1007487743 ? i != -910564679 ? i != -867328308 ? null : new hnb() : new gnb() : new inb(), inputSerializedData, i, z);
    }
}
