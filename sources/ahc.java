// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ahc extends TLObject {
    private int flags;
    public boolean sensitive_can_change;
    public boolean sensitive_enabled;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.contentSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.sensitive_enabled = TLObject.hasFlag(readInt32, 1);
        this.sensitive_can_change = TLObject.hasFlag(this.flags, 2);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1474462241);
        int flag = TLObject.setFlag(this.flags, 1, this.sensitive_enabled);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.sensitive_can_change);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }
}
