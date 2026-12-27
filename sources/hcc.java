// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hcc extends x9c {
    private int flags;
    public l2c params;
    public boolean presentation;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCallConnection";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.presentation = TLObject.hasFlag(readInt32, 1);
        this.params = l2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(192428418);
        int flag = TLObject.setFlag(this.flags, 1, this.presentation);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.params.serializeToStream(outputSerializedData);
    }
}
