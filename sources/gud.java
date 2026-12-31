// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gud extends TLObject {
    public NativeByteBuffer bytes;
    public xsd file_type;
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
        this.file_type = xsd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.mtime = inputSerializedData.readInt32(z);
        this.bytes = inputSerializedData.readByteBuffer(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(568808380);
        outputSerializedData.writeInt32(this.size);
        outputSerializedData.writeString(this.mime_type);
        this.file_type.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.mtime);
        outputSerializedData.writeByteBuffer(this.bytes);
    }
}
