// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class arb extends nqb {
    public byte[] thumb;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "decryptedMessageMediaVideo";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.thumb = inputSerializedData.readByteArray(z);
        this.thumb_w = inputSerializedData.readInt32(z);
        this.thumb_h = inputSerializedData.readInt32(z);
        this.duration = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
        this.size = inputSerializedData.readInt32(z);
        this.key = inputSerializedData.readByteArray(z);
        this.iv = inputSerializedData.readByteArray(z);
        this.caption = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1760785394);
        outputSerializedData.writeByteArray(this.thumb);
        outputSerializedData.writeInt32(this.thumb_w);
        outputSerializedData.writeInt32(this.thumb_h);
        outputSerializedData.writeInt32(this.duration);
        outputSerializedData.writeString(this.mime_type);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
        outputSerializedData.writeInt32((int) this.size);
        outputSerializedData.writeByteArray(this.key);
        outputSerializedData.writeByteArray(this.iv);
        outputSerializedData.writeString(this.caption);
    }
}
