// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r8c extends m8c {
    private int flags;
    public boolean restore;
    public boolean upgrade;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStorePaymentPremiumSubscription";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.restore = TLObject.hasFlag(readInt32, 1);
        this.upgrade = TLObject.hasFlag(this.flags, 2);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1502273946);
        int flag = TLObject.setFlag(this.flags, 1, this.restore);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.upgrade);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }
}
