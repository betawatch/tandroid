// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class n1c extends l1c {
    public final /* synthetic */ byte a;

    public /* synthetic */ n1c(byte b) {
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
