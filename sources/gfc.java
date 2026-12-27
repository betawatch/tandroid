// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gfc extends TLObject {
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
