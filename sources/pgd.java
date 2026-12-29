// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pgd extends ogd {
    public final /* synthetic */ byte a;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "messages.sentEncryptedFile";
            default:
                return "messages.sentEncryptedMessage";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.date = inputSerializedData.readInt32(z);
                this.file = d2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
            default:
                this.date = inputSerializedData.readInt32(z);
                break;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1802240206);
                outputSerializedData.writeInt32(this.date);
                this.file.serializeToStream(outputSerializedData);
                break;
            default:
                outputSerializedData.writeInt32(1443858741);
                outputSerializedData.writeInt32(this.date);
                break;
        }
    }
}
