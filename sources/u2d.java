// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class u2d extends t2d {
    private int flags;
    public boolean with_wallet;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "widgetQueryTypeData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.with_wallet = TLObject.hasFlag(readInt32, 1);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(383307531);
        int flag = TLObject.setFlag(this.flags, 1, this.with_wallet);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
