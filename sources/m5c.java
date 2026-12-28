// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m5c extends l5c {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPaymentCredentials";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.save = TLObject.hasFlag(readInt32, 1);
        this.data = vxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(873977640);
        int flag = TLObject.setFlag(this.flags, 1, this.save);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.data.serializeToStream(outputSerializedData);
    }
}
