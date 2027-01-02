// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class usb extends rsb {
    @Override // rsb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.file_reference = inputSerializedData.readByteArray(z);
        this.date = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.size = inputSerializedData.readInt32(z);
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
}
