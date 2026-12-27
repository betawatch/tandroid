// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cgc extends TLObject {
    public boolean active;
    public boolean deletable;
    public boolean editable;
    public boolean expired;
    private int flags;
    public String username;

    public static cgc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (cgc) TLObject.TLdeserialize("username", -1274595769 != i ? null : new cgc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "username";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.editable = TLObject.hasFlag(readInt32, 1);
        this.active = TLObject.hasFlag(this.flags, 2);
        this.deletable = TLObject.hasFlag(this.flags, 4);
        this.expired = TLObject.hasFlag(this.flags, 8);
        this.username = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1274595769);
        int flag = TLObject.setFlag(this.flags, 1, this.editable);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.active);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.deletable);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.expired);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeString(this.username);
    }
}
