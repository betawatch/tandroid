// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jud extends iud {
    public NativeByteBuffer bytes;
    public int mtime;
    public dtd type;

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
        this.type = dtd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.mtime = inputSerializedData.readInt32(z);
        this.bytes = inputSerializedData.readByteBuffer(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(157948117);
        outputSerializedData.writeInt32(this.type.constructor);
        outputSerializedData.writeInt32(this.mtime);
        outputSerializedData.writeByteBuffer(this.bytes);
    }
}
