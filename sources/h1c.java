// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h1c extends f1c {
    public final /* synthetic */ byte a;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputEncryptedFileBigUploaded";
            default:
                return "inputEncryptedFileUploaded";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.id = inputSerializedData.readInt64(z);
                this.parts = inputSerializedData.readInt32(z);
                this.key_fingerprint = inputSerializedData.readInt32(z);
                break;
            default:
                this.id = inputSerializedData.readInt64(z);
                this.parts = inputSerializedData.readInt32(z);
                this.md5_checksum = inputSerializedData.readString(z);
                this.key_fingerprint = inputSerializedData.readInt32(z);
                break;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(767652808);
                outputSerializedData.writeInt64(this.id);
                outputSerializedData.writeInt32(this.parts);
                outputSerializedData.writeInt32(this.key_fingerprint);
                break;
            default:
                outputSerializedData.writeInt32(1690108678);
                outputSerializedData.writeInt64(this.id);
                outputSerializedData.writeInt32(this.parts);
                outputSerializedData.writeString(this.md5_checksum);
                outputSerializedData.writeInt32(this.key_fingerprint);
                break;
        }
    }
}
