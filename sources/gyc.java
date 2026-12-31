// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gyc extends TLObject {
    public long amount;
    public int period;

    public static gyc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (gyc) TLObject.TLdeserialize("starsSubscriptionPricing", 88173912 != i ? null : new gyc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starsSubscriptionPricing";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.period = inputSerializedData.readInt32(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(88173912);
        outputSerializedData.writeInt32(this.period);
        outputSerializedData.writeInt64(this.amount);
    }
}
