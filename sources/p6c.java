// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p6c extends o6c {
    public byte[] salt;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "securePasswordKdfAlgoPBKDF2HMACSHA512iter100000";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.salt = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1141711456);
        outputSerializedData.writeByteArray(this.salt);
    }
}
