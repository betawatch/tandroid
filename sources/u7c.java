// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u7c extends TLObject {
    public byte[] data;
    public byte[] hash;
    public byte[] secret;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureCredentialsEncrypted";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.data = inputSerializedData.readByteArray(z);
        this.hash = inputSerializedData.readByteArray(z);
        this.secret = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(871426631);
        outputSerializedData.writeByteArray(this.data);
        outputSerializedData.writeByteArray(this.hash);
        outputSerializedData.writeByteArray(this.secret);
    }
}
