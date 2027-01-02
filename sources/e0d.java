// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e0d extends b0d {
    @Override // b0d, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-3937);
        this.flags = readInt32;
        this.archived = TLObject.hasFlag(readInt32, 2);
        this.official = TLObject.hasFlag(this.flags, 4);
        this.masks = TLObject.hasFlag(this.flags, 8);
        this.emojis = TLObject.hasFlag(this.flags, 128);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.installed_date = inputSerializedData.readInt32(z);
        }
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.short_name = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.thumbs = Vector.deserialize(inputSerializedData, new fce((byte) 22), z);
            this.thumb_dc_id = inputSerializedData.readInt32(z);
            this.thumb_version = inputSerializedData.readInt32(z);
        }
        this.count = inputSerializedData.readInt32(z);
        this.hash = inputSerializedData.readInt32(z);
        yoe.a(this);
    }
}
