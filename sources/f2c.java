// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f2c extends e2c {
    public boolean allow_custom;
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatReactionsAll";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.allow_custom = TLObject.hasFlag(readInt32, 1);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1385335754);
        int flag = TLObject.setFlag(this.flags, 1, this.allow_custom);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
