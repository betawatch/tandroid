// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qvc extends TLObject {
    public int offset;
    public int time_ms;

    public static qvc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qvc) TLObject.TLdeserialize("transcriptionTimestamp", 202388210 != i ? null : new qvc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "transcriptionTimestamp";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt32(z);
        this.time_ms = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(202388210);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.time_ms);
    }
}
