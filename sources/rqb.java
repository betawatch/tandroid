// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class rqb extends nqb {
    public byte[] thumb;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "decryptedMessageMediaDocument";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.thumb = inputSerializedData.readByteArray(z);
        this.thumb_w = inputSerializedData.readInt32(z);
        this.thumb_h = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.size = inputSerializedData.readInt64(z);
        this.key = inputSerializedData.readByteArray(z);
        this.iv = inputSerializedData.readByteArray(z);
        this.attributes = Vector.deserialize(inputSerializedData, new fce((byte) 18), z);
        this.caption = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1790809986);
        outputSerializedData.writeByteArray(this.thumb);
        outputSerializedData.writeInt32(this.thumb_w);
        outputSerializedData.writeInt32(this.thumb_h);
        outputSerializedData.writeString(this.mime_type);
        outputSerializedData.writeInt64(this.size);
        outputSerializedData.writeByteArray(this.key);
        outputSerializedData.writeByteArray(this.iv);
        Vector.serialize(outputSerializedData, this.attributes);
        outputSerializedData.writeString(this.caption);
    }
}
