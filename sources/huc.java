// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class huc extends ztc {
    public byte[] file_hash;
    public String text;
    public kuc type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureValueErrorTranslationFile";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = kuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.file_hash = inputSerializedData.readByteArray(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1592506512);
        outputSerializedData.writeInt32(this.type.constructor);
        outputSerializedData.writeByteArray(this.file_hash);
        outputSerializedData.writeString(this.text);
    }
}
