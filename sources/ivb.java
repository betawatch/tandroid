// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ivb extends TLObject {
    public boolean disallow_limited_stargifts;
    public boolean disallow_premium_gifts;
    public boolean disallow_stargifts_from_channels;
    public boolean disallow_unique_stargifts;
    public boolean disallow_unlimited_stargifts;
    private int flags;

    public static ivb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ivb) TLObject.TLdeserialize("disallowedGiftsSettings", 1911715524 != i ? null : new ivb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "disallowedGiftsSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.disallow_unlimited_stargifts = TLObject.hasFlag(readInt32, 1);
        this.disallow_limited_stargifts = TLObject.hasFlag(this.flags, 2);
        this.disallow_unique_stargifts = TLObject.hasFlag(this.flags, 4);
        this.disallow_premium_gifts = TLObject.hasFlag(this.flags, 8);
        this.disallow_stargifts_from_channels = TLObject.hasFlag(this.flags, 16);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1911715524);
        int flag = TLObject.setFlag(this.flags, 1, this.disallow_unlimited_stargifts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.disallow_limited_stargifts);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.disallow_unique_stargifts);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.disallow_premium_gifts);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.disallow_stargifts_from_channels);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
    }
}
