// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h7c extends z6c {
    public byte[] file_hash;
    public String text;
    public TLRPC.SecureValueType type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureValueErrorTranslationFile";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = TLRPC.SecureValueType.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.file_hash = inputSerializedData.readByteArray(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1592506512);
        this.type.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.file_hash);
        outputSerializedData.writeString(this.text);
    }
}
