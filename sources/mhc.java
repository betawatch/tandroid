// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mhc extends aec {
    public boolean payer_initiated;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionSuggestedPostRefund";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.payer_initiated = TLObject.hasFlag(readInt32, 1);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1777932024);
        int flag = TLObject.setFlag(this.flags, 1, this.payer_initiated);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
