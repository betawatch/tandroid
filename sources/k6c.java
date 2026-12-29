// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k6c extends h6c {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputFileLocation";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.volume_id = inputSerializedData.readInt64(z);
        this.local_id = inputSerializedData.readInt32(z);
        this.secret = inputSerializedData.readInt64(z);
        this.file_reference = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-539317279);
        outputSerializedData.writeInt64(this.volume_id);
        outputSerializedData.writeInt32(this.local_id);
        outputSerializedData.writeInt64(this.secret);
        outputSerializedData.writeByteArray(this.file_reference);
    }
}
