// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ogc extends TLObject {
    public byte[] signature;
    public int timestamp;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletOwnershipProof";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.timestamp = inputSerializedData.readInt32(z);
        this.signature = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1622985485);
        outputSerializedData.writeInt32(this.timestamp);
        outputSerializedData.writeByteArray(this.signature);
    }
}
