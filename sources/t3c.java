// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t3c extends q3c {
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
