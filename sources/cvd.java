// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cvd extends bvd {
    @Override // bvd, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-29);
        this.flags = readInt32;
        this.halted = TLObject.hasFlag(readInt32, 1);
        this.deposits_closed = TLObject.hasFlag(this.flags, 2);
        this.apr = inputSerializedData.readDouble(z);
        this.staked = inputSerializedData.readInt64(z);
        this.available = inputSerializedData.readInt64(z);
        this.pending_ton = inputSerializedData.readInt64(z);
        this.round_closes_at = inputSerializedData.readInt32(z);
    }
}
