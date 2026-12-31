// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cyb extends TLObject {
    public byte[] hash;
    public int limit;
    public long offset;

    public static cyb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (cyb) TLObject.TLdeserialize("fileHash", -207944868 != i ? null : new cyb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "fileHash";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt64(z);
        this.limit = inputSerializedData.readInt32(z);
        this.hash = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-207944868);
        outputSerializedData.writeInt64(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeByteArray(this.hash);
    }
}
