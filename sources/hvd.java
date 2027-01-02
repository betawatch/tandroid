// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hvd extends gvd {
    @Override // gvd, org.telegram.tgnet.TLObject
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
