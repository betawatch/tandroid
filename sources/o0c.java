// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o0c extends TLObject {
    public byte[] hash;
    public int limit;
    public long offset;

    public static o0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (o0c) TLObject.TLdeserialize("fileHash", -207944868 != i ? null : new o0c(), inputSerializedData, i, z);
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
