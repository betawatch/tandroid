// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cyc extends rvc {
    private int flags;
    public d0c params;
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
        this.params = d0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
