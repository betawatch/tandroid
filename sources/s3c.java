// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s3c extends q3c {
    public final /* synthetic */ byte a;

    public /* synthetic */ s3c(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputEncryptedFileLocation";
            default:
                return "inputSecureFileLocation";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                break;
            default:
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                break;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-182231723);
                outputSerializedData.writeInt64(this.id);
                outputSerializedData.writeInt64(this.access_hash);
                break;
            default:
                outputSerializedData.writeInt32(-876089816);
                outputSerializedData.writeInt64(this.id);
                outputSerializedData.writeInt64(this.access_hash);
                break;
        }
    }
}
