// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lud extends TLObject {
    public NativeByteBuffer bytes;
    public dtd file_type;
    public String mime_type;
    public int mtime;
    public int size;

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
        return "upload.webFile";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.size = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.file_type = dtd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.mtime = inputSerializedData.readInt32(z);
        this.bytes = inputSerializedData.readByteBuffer(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(568808380);
        outputSerializedData.writeInt32(this.size);
        outputSerializedData.writeString(this.mime_type);
        outputSerializedData.writeInt32(this.file_type.constructor);
        outputSerializedData.writeInt32(this.mtime);
        outputSerializedData.writeByteBuffer(this.bytes);
    }
}
