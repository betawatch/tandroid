// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pid extends oid {
    public NativeByteBuffer bytes;
    public int mtime;
    public khd type;

    @Override // org.telegram.tgnet.TLObject
    public final void freeResources() {
        NativeByteBuffer nativeByteBuffer;
        if (this.disableFree || (nativeByteBuffer = this.bytes) == null) {
            return;
        }
        nativeByteBuffer.reuse();
        this.bytes = null;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "upload.file";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = khd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.mtime = inputSerializedData.readInt32(z);
        this.bytes = inputSerializedData.readByteBuffer(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(157948117);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.mtime);
        outputSerializedData.writeByteBuffer(this.bytes);
    }
}
