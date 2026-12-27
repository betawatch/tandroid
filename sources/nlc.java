// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nlc extends mlc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.dhConfig";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.g = inputSerializedData.readInt32(z);
        this.p = inputSerializedData.readByteArray(z);
        this.version = inputSerializedData.readInt32(z);
        this.random = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(740433629);
        outputSerializedData.writeInt32(this.g);
        outputSerializedData.writeByteArray(this.p);
        outputSerializedData.writeInt32(this.version);
        outputSerializedData.writeByteArray(this.random);
    }
}
