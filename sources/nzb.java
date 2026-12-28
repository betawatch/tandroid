// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class nzb extends mzb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "encryptedFile";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.size = inputSerializedData.readInt64(z);
        this.dc_id = inputSerializedData.readInt32(z);
        this.key_fingerprint = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1476358952);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeInt64(this.size);
        outputSerializedData.writeInt32(this.dc_id);
        outputSerializedData.writeInt32(this.key_fingerprint);
    }
}
