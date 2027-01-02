// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.VectorLegacy;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c0d extends b0d {
    public final /* synthetic */ byte a;

    public c0d(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.count = 0;
                this.hash = 0;
                break;
            case 2:
                break;
            case 3:
                this.thumb_dc_id = 0;
                this.thumb_version = 0;
                break;
            default:
                this.thumb_version = 0;
                break;
        }
    }

    @Override // b0d, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-4001);
                this.flags = readInt32;
                this.archived = TLObject.hasFlag(readInt32, 2);
                this.official = TLObject.hasFlag(this.flags, 4);
                this.masks = TLObject.hasFlag(this.flags, 8);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.installed_date = inputSerializedData.readInt32(z);
                }
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.title = inputSerializedData.readString(z);
                this.short_name = inputSerializedData.readString(z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.thumbs = VectorLegacy.ofSingle(qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
                    this.thumb_dc_id = inputSerializedData.readInt32(z);
                }
                this.count = inputSerializedData.readInt32(z);
                this.hash = inputSerializedData.readInt32(z);
                yoe.a(this);
                break;
            case 1:
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.title = inputSerializedData.readString(z);
                this.short_name = inputSerializedData.readString(z);
                yoe.a(this);
                break;
            case 2:
                int readInt322 = inputSerializedData.readInt32(z) & (-3985);
                this.flags = readInt322;
                this.archived = TLObject.hasFlag(readInt322, 2);
                this.official = TLObject.hasFlag(this.flags, 4);
                this.masks = TLObject.hasFlag(this.flags, 8);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.installed_date = inputSerializedData.readInt32(z);
                }
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.title = inputSerializedData.readString(z);
                this.short_name = inputSerializedData.readString(z);
                this.count = inputSerializedData.readInt32(z);
                this.hash = inputSerializedData.readInt32(z);
                yoe.a(this);
                break;
            default:
                int readInt323 = inputSerializedData.readInt32(z) & (-3969);
                this.flags = readInt323;
                this.archived = TLObject.hasFlag(readInt323, 2);
                this.official = TLObject.hasFlag(this.flags, 4);
                this.masks = TLObject.hasFlag(this.flags, 8);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.installed_date = inputSerializedData.readInt32(z);
                }
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.title = inputSerializedData.readString(z);
                this.short_name = inputSerializedData.readString(z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.thumbs = VectorLegacy.ofSingle(qnc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
                }
                this.count = inputSerializedData.readInt32(z);
                this.hash = inputSerializedData.readInt32(z);
                yoe.a(this);
                break;
        }
    }
}
