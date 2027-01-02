// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class rsb extends dsb {
    public static final int constructor = -1881881384;
    public boolean keep_thumb_locations;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "document";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.file_reference = inputSerializedData.readByteArray(z);
        this.date = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.size = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.thumbs = Vector.deserialize(inputSerializedData, new fce((byte) 22), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.video_thumbs = Vector.deserialize(inputSerializedData, new ffb((byte) 10), z);
        }
        this.dc_id = inputSerializedData.readInt32(z);
        this.attributes = Vector.deserialize(inputSerializedData, new fce((byte) 18), z);
        gci.a(this);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeByteArray(this.file_reference);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeString(this.mime_type);
        outputSerializedData.writeInt64(this.size);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.thumbs);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.video_thumbs);
        }
        outputSerializedData.writeInt32(this.dc_id);
        Vector.serialize(outputSerializedData, this.attributes);
    }
}
