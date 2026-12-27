// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o6c extends n6c {
    public int g;
    public byte[] p;
    public byte[] salt1;
    public byte[] salt2;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.salt1 = inputSerializedData.readByteArray(z);
        this.salt2 = inputSerializedData.readByteArray(z);
        this.g = inputSerializedData.readInt32(z);
        this.p = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(982592842);
        outputSerializedData.writeByteArray(this.salt1);
        outputSerializedData.writeByteArray(this.salt2);
        outputSerializedData.writeInt32(this.g);
        outputSerializedData.writeByteArray(this.p);
    }
}
